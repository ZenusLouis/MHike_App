package com.example.mhikeapp.ui.obs;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.content.FileProvider;
import androidx.fragment.app.Fragment;
import androidx.navigation.Navigation;

import com.bumptech.glide.Glide;
import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.ObservationEntity;
import com.example.mhikeapp.repo.ObservationRepository;
import com.google.android.material.datepicker.MaterialDatePicker;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import com.google.android.material.timepicker.MaterialTimePicker;
import com.google.android.material.timepicker.TimeFormat;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.Executors;

public class ObservationFormFragment extends Fragment {
    long hikeId;
    Long obsId;
    Uri photoUri = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_obs_form, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        Bundle args = getArguments();
        if (args != null) {
            hikeId = args.getLong("hikeId", 0);
            if (args.containsKey("obsId")) obsId = args.getLong("obsId");
        }
        TextInputEditText etObs = v.findViewById(R.id.etObs);
        TextInputEditText etTime = v.findViewById(R.id.etTime);
        TextInputEditText etComments = v.findViewById(R.id.etComments);
        TextInputLayout tilTime = (TextInputLayout) etTime.getParent().getParent();
        ImageView img = v.findViewById(R.id.imgPhoto);
        Button btnCapture = v.findViewById(R.id.btnCapture);
        Button btnSave = v.findViewById(R.id.btnSaveObs);
        etTime.setText(new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(new Date()));
        ObservationRepository repo = new ObservationRepository(requireContext());
        View.OnClickListener openDateTime = vv -> {
            MaterialDatePicker<Long> dp = MaterialDatePicker.Builder.datePicker().setTitleText("Select date").setSelection(MaterialDatePicker.todayInUtcMilliseconds()).build();
            dp.addOnPositiveButtonClickListener(sel -> {
                Calendar base = Calendar.getInstance(TimeZone.getTimeZone("UTC"));
                base.setTimeInMillis(sel);
                Calendar now = Calendar.getInstance();
                MaterialTimePicker tp = new MaterialTimePicker.Builder().setTimeFormat(TimeFormat.CLOCK_24H)
                        .setHour(now.get(Calendar.HOUR_OF_DAY)).setMinute(now.get(Calendar.MINUTE)).setTitleText("Select time").build();
                tp.addOnPositiveButtonClickListener(v2 -> {
                    Calendar local = Calendar.getInstance();
                    local.set(base.get(Calendar.YEAR), base.get(Calendar.MONTH), base.get(Calendar.DAY_OF_MONTH), tp.getHour(), tp.getMinute(), 0);
                    String val = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.US).format(local.getTime());
                    etTime.setText(val);
                });
                tp.show(getParentFragmentManager(), "tp_obs");
            });
            dp.show(getParentFragmentManager(), "dp_obs");
        };
        etTime.setOnClickListener(openDateTime);
        tilTime.setEndIconOnClickListener(openDateTime);
        btnCapture.setOnClickListener(v1 -> {
            try {
                File imagesDir = new File(requireContext().getCacheDir(), "images");
                imagesDir.mkdirs();
                File photo = File.createTempFile("obs_", ".jpg", imagesDir);
                photoUri = FileProvider.getUriForFile(requireContext(), requireContext().getPackageName() + ".provider", photo);
                Intent cam = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
                cam.putExtra(MediaStore.EXTRA_OUTPUT, photoUri);
                startActivityForResult(cam, 9001);
            } catch (Exception ex) {
                Toast.makeText(getContext(), "Camera error: " + ex.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
        btnSave.setOnClickListener(view -> {
            if (TextUtils.isEmpty(etObs.getText())) {
                Toast.makeText(getContext(), "Observation required", Toast.LENGTH_SHORT).show();
                return;
            }
            ObservationEntity o = new ObservationEntity();
            if (obsId != null) o.id = obsId;
            o.hikeId = hikeId;
            o.text = String.valueOf(etObs.getText()).trim();
            o.time = String.valueOf(etTime.getText()).trim();
            o.comments = String.valueOf(etComments.getText()).trim();
            o.photoUri = (photoUri != null) ? photoUri.toString() : null;
            Executors.newSingleThreadExecutor().execute(() -> {
                if (o.id == 0) repo.insert(o);
                else repo.update(o);
                requireActivity().runOnUiThread(() -> {
                    Toast.makeText(getContext(), "Saved", Toast.LENGTH_SHORT).show();
                    Navigation.findNavController(view).popBackStack();
                });
            });
        });
    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 9001 && photoUri != null) {
            ImageView img = getView().findViewById(R.id.imgPhoto);
            Glide.with(this).load(photoUri).into(img);
        }
    }
}