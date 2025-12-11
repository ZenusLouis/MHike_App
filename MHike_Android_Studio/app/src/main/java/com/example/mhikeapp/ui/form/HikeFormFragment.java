package com.example.mhikeapp.ui.form;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.HikeEntity;
import com.example.mhikeapp.repo.HikeRepository;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Executors;

public class HikeFormFragment extends Fragment {
    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_hike_form, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        TextInputEditText etName = v.findViewById(R.id.etName);
        TextInputEditText etLocation = v.findViewById(R.id.etLocation);
        TextInputEditText etDate = v.findViewById(R.id.etDate);
        CheckBox cbParking = v.findViewById(R.id.cbParking);
        TextInputEditText etLength = v.findViewById(R.id.etLength);
        AutoCompleteTextView etDifficulty = v.findViewById(R.id.etDifficulty);
        TextInputEditText etDesc = v.findViewById(R.id.etDescription);
        TextInputEditText etAlt = v.findViewById(R.id.etAltitude);
        TextInputEditText etGroup = v.findViewById(R.id.etGroup);
        Button btnSave = v.findViewById(R.id.btnSave);
        Button btnCancel = v.findViewById(R.id.btnCancel);
        HikeRepository repo = new HikeRepository(requireContext());

        ArrayAdapter<CharSequence> difAdapter = ArrayAdapter.createFromResource(
                requireContext(), R.array.difficulties, android.R.layout.simple_list_item_1);
        etDifficulty.setAdapter(difAdapter);

        View.OnClickListener openDate = vv -> {
            MaterialDatePicker<Long> dp = MaterialDatePicker.Builder.datePicker()
                    .setTitleText("Select date")
                    .setSelection(MaterialDatePicker.todayInUtcMilliseconds())
                    .build();
            dp.addOnPositiveButtonClickListener(sel -> {
                Calendar c = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                c.setTimeInMillis(sel);
                String s = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(c.getTime());
                etDate.setText(s);
            });
            dp.show(getParentFragmentManager(), "dp_hike");
        };
        etDate.setOnClickListener(openDate);
        TextInputLayout tilDate = (TextInputLayout) etDate.getParent().getParent();
        tilDate.setEndIconOnClickListener(openDate);

        long editId = getArguments() != null ? getArguments().getLong("hikeId", 0L) : 0L;
        if (editId > 0) {
            btnSave.setText("Update");
            Executors.newSingleThreadExecutor().execute(() -> {
                HikeEntity cur = repo.byId(editId);
                if (cur != null) {
                    requireActivity().runOnUiThread(() -> {
                        etName.setText(cur.name);
                        etLocation.setText(cur.location);
                        etDate.setText(cur.date);
                        cbParking.setChecked(cur.parking);
                        etLength.setText(String.valueOf(cur.lengthKm));
                        etDifficulty.setText(cur.difficulty, false);
                        etDesc.setText(cur.description);
                        if (cur.altitudeGainM != null)
                            etAlt.setText(String.valueOf(cur.altitudeGainM));
                        if (cur.groupSize != null) etGroup.setText(String.valueOf(cur.groupSize));
                    });
                }
            });
        }

        btnSave.setOnClickListener(view -> {
            if (TextUtils.isEmpty(etName.getText()) || TextUtils.isEmpty(etLocation.getText())
                    || TextUtils.isEmpty(etDate.getText()) || TextUtils.isEmpty(etLength.getText())
                    || TextUtils.isEmpty(etDifficulty.getText())) {
                Toast.makeText(getContext(), "Fill required fields", Toast.LENGTH_SHORT).show();
                return;
            }
            HikeEntity h = new HikeEntity();
            h.id = editId;
            h.name = String.valueOf(etName.getText()).trim();
            h.location = String.valueOf(etLocation.getText()).trim();
            h.date = String.valueOf(etDate.getText()).trim();
            h.parking = cbParking.isChecked();
            try {
                h.lengthKm = Double.parseDouble(String.valueOf(etLength.getText()));
            } catch (Exception ex) {
                h.lengthKm = 0;
            }
            h.difficulty = String.valueOf(etDifficulty.getText()).trim();
            h.description = String.valueOf(etDesc.getText()).trim();
            try {
                h.altitudeGainM = Integer.parseInt(String.valueOf(etAlt.getText()));
            } catch (Exception ignore) {
            }
            try {
                h.groupSize = Integer.parseInt(String.valueOf(etGroup.getText()));
            } catch (Exception ignore) {
            }

            Executors.newSingleThreadExecutor().execute(() -> {
                if (h.id == 0) repo.insert(h);
                else repo.update(h);
                requireActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Saved", Toast.LENGTH_SHORT).show();
                    Navigation.findNavController(view).popBackStack();
                });
            });
        });

        btnCancel.setOnClickListener(view -> Navigation.findNavController(view).popBackStack());
    }
}