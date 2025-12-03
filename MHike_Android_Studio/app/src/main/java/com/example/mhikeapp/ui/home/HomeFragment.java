package com.example.mhikeapp.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.navigation.Navigation;
import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.HikeEntity;
import com.example.mhikeapp.repo.HikeRepository;
import com.google.android.material.button.MaterialButton;
import java.util.List;

public class HomeFragment extends Fragment {
    HikeRepository repo;
    HikeAdapter adapter;
    TextView tvEmpty;
    @Nullable @Override public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        return inflater.inflate(R.layout.fragment_home, container, false);
    }
    @Override public void onViewCreated(@NonNull View v, @Nullable Bundle b) {
        repo = new HikeRepository(requireContext());
        RecyclerView rv = v.findViewById(R.id.rvHikes);
        tvEmpty = v.findViewById(R.id.tvEmpty);
        MaterialButton btnAdd = v.findViewById(R.id.btnAddHike);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));
        adapter = new HikeAdapter(e -> {
            Bundle args = new Bundle();
            args.putLong("hikeId", e.id);
            Navigation.findNavController(v).navigate(R.id.hikeDetailFragment, args);
        });
        rv.setAdapter(adapter);
        btnAdd.setOnClickListener(v1 -> Navigation.findNavController(v1).navigate(R.id.hikeFormFragment));
        repo.list().observe(getViewLifecycleOwner(), new Observer<List<HikeEntity>>() {
            @Override public void onChanged(List<HikeEntity> hikeEntities) {
                adapter.setData(hikeEntities);
                boolean empty = (hikeEntities == null || hikeEntities.isEmpty());
                tvEmpty.setVisibility(empty ? View.VISIBLE : View.GONE);
            }
        });
    }
}