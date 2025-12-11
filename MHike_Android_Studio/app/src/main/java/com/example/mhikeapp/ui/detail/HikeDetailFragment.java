package com.example.mhikeapp.ui.detail;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.navigation.Navigation;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.HikeEntity;
import com.example.mhikeapp.data.entities.ObservationEntity;
import com.example.mhikeapp.repo.HikeRepository;
import com.example.mhikeapp.repo.ObservationRepository;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;

import java.util.List;
import java.util.concurrent.Executors;

public class HikeDetailFragment extends Fragment {
    long hikeId;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_detail, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        Bundle args = getArguments();
        if (args != null) hikeId = args.getLong("hikeId", 0);
        TextView tvTitle = v.findViewById(R.id.tvTitle);
        TextView tvMeta = v.findViewById(R.id.tvMeta);
        Button btnEdit = v.findViewById(R.id.btnEdit);
        Button btnAddObs = v.findViewById(R.id.btnAddObs);
        MaterialButton btnDelete = v.findViewById(R.id.btnDeleteHike);
        RecyclerView rvObs = v.findViewById(R.id.rvObs);
        rvObs.setLayoutManager(new LinearLayoutManager(getContext()));
        ObservationRepository or = new ObservationRepository(requireContext());
        ObsAdapter adapter = new ObsAdapter(
                e -> {
                    Bundle a = new Bundle();
                    a.putLong("hikeId", hikeId);
                    a.putLong("obsId", e.id);
                    Navigation.findNavController(v).navigate(R.id.observationFormFragment, a);
                },
                e -> new MaterialAlertDialogBuilder(requireContext())
                        .setTitle("Delete observation?").setNegativeButton("Cancel", null)
                        .setPositiveButton("Delete", (d, w) -> Executors.newSingleThreadExecutor().execute(() -> or.delete(e))).show()
        );
        rvObs.setAdapter(adapter);
        HikeRepository hr = new HikeRepository(requireContext());
        Executors.newSingleThreadExecutor().execute(() -> {
            HikeEntity h = hr.byId(hikeId);
            requireActivity().runOnUiThread(() -> {
                if (h != null) tvTitle.setText(h.name);
                if (h != null)
                    tvMeta.setText(h.location + " • " + h.date + " • " + h.lengthKm + " km • " + h.difficulty);
            });
        });
        or.forHike(hikeId).observe(getViewLifecycleOwner(), new Observer<List<ObservationEntity>>() {
            @Override
            public void onChanged(List<ObservationEntity> observationEntities) {
                adapter.setData(observationEntities);
            }
        });
        btnEdit.setOnClickListener(v1 -> {
            Bundle a = new Bundle();
            a.putLong("hikeId", hikeId);
            Navigation.findNavController(v1).navigate(R.id.hikeFormFragment, a);
        });
        btnAddObs.setOnClickListener(v12 -> {
            Bundle a = new Bundle();
            a.putLong("hikeId", hikeId);
            Navigation.findNavController(v12).navigate(R.id.observationFormFragment, a);
        });
        btnDelete.setOnClickListener(v13 -> {
            new MaterialAlertDialogBuilder(requireContext()).setTitle("Delete hike?")
                    .setMessage("This will remove the hike and all its observations.")
                    .setNegativeButton("Cancel", null)
                    .setPositiveButton("Delete", (d, which) -> {
                        Executors.newSingleThreadExecutor().execute(() -> {
                            or.deleteForHike(hikeId);
                            HikeEntity h = hr.byId(hikeId);
                            if (h != null) hr.delete(h);
                            requireActivity().runOnUiThread(() -> Navigation.findNavController(v13).popBackStack());
                        });
                    }).show();
        });
    }
}