package com.example.mhikeapp.ui.search;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.HikeEntity;
import com.example.mhikeapp.repo.HikeRepository;
import com.example.mhikeapp.ui.home.HikeAdapter;
import com.google.android.material.textfield.TextInputEditText;
import java.util.List;
import java.util.concurrent.Executors;

public class SearchFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_search, container, false);
    }
    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        TextInputEditText etName = v.findViewById(R.id.etSName);
        TextInputEditText etLoc = v.findViewById(R.id.etSLocation);
        TextInputEditText etMin = v.findViewById(R.id.etSMin);
        TextInputEditText etDate = v.findViewById(R.id.etSDate);
        Button btn = v.findViewById(R.id.btnDoSearch);
        RecyclerView rv = v.findViewById(R.id.rvResults);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        HikeAdapter adapter = new HikeAdapter(e -> {});
        rv.setAdapter(adapter);
        HikeRepository repo = new HikeRepository(requireContext());
        btn.setOnClickListener(v1 -> Executors.newSingleThreadExecutor().execute(() -> {
            String name = TextUtils.isEmpty(etName.getText()) ? null : String.valueOf(etName.getText()).trim();
            String loc = TextUtils.isEmpty(etLoc.getText()) ? null : String.valueOf(etLoc.getText()).trim();
            Double min = null; try { min = Double.parseDouble(String.valueOf(etMin.getText())); } catch (Exception ignore) {}
            String date = TextUtils.isEmpty(etDate.getText()) ? null : String.valueOf(etDate.getText()).trim();
            List<HikeEntity> list = repo.search(name, loc, min, date);
            requireActivity().runOnUiThread(() -> adapter.setData(list));
        }));
    }
}