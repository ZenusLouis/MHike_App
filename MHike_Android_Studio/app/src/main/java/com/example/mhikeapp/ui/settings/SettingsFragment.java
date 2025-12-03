package com.example.mhikeapp.ui.settings;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import com.example.mhikeapp.R;
import com.example.mhikeapp.repo.HikeRepository;
import com.google.android.material.button.MaterialButton;
import java.util.concurrent.Executors;

public class SettingsFragment extends Fragment {
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_settings, container, false);
    }
    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        MaterialButton btnReset = v.findViewById(R.id.btnResetDb);
        TextView tv = v.findViewById(R.id.tvStatus);
        HikeRepository repo = new HikeRepository(requireContext());
        btnReset.setOnClickListener(v1 -> Executors.newSingleThreadExecutor().execute(() -> {
            repo.deleteAll();
            requireActivity().runOnUiThread(() -> tv.setText("Database cleared."));
        }));
    }
}