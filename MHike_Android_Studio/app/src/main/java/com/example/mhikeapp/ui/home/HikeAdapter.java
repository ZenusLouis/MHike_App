package com.example.mhikeapp.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.HikeEntity;
import java.util.ArrayList;
import java.util.List;

public class HikeAdapter extends RecyclerView.Adapter<HikeAdapter.VH> {
    public interface OnClick { void onClick(HikeEntity e); }
    private final List<HikeEntity> data = new ArrayList<>();
    private final OnClick onClick;
    public HikeAdapter(OnClick onClick){ this.onClick = onClick; }
    public void setData(List<HikeEntity> list){ data.clear(); if(list!=null) data.addAll(list); notifyDataSetChanged(); }
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_hike, parent, false);
        return new VH(v);
    }
    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        HikeEntity e = data.get(pos);
        h.tvName.setText(e.name);
        h.tvMeta.setText(e.location + " • " + e.date);
        h.itemView.setOnClickListener(v -> onClick.onClick(e));
    }
    @Override public int getItemCount(){ return data.size(); }
    static class VH extends RecyclerView.ViewHolder {
        TextView tvName, tvMeta;
        VH(@NonNull View itemView){ super(itemView); tvName = itemView.findViewById(R.id.tvName); tvMeta = itemView.findViewById(R.id.tvMeta); }
        }
}