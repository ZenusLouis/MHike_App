package com.example.mhikeapp.ui.detail;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;
import com.example.mhikeapp.R;
import com.example.mhikeapp.data.entities.ObservationEntity;
import java.util.ArrayList;
import java.util.List;

public class ObsAdapter extends RecyclerView.Adapter<ObsAdapter.VH> {
    public interface OnClick { void onEdit(ObservationEntity e); }
    public interface OnLong { void onDelete(ObservationEntity e); }
    private final List<ObservationEntity> data = new ArrayList<>();
    private final OnClick onClick;
    private final OnLong onLong;
    public ObsAdapter(OnClick onClick, OnLong onLong){ this.onClick = onClick; this.onLong = onLong; }
    public void setData(List<ObservationEntity> list){ data.clear(); if(list!=null) data.addAll(list); notifyDataSetChanged(); }
    @NonNull @Override public VH onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new VH(LayoutInflater.from(parent.getContext()).inflate(R.layout.item_observation, parent, false));
    }
    @Override public void onBindViewHolder(@NonNull VH h, int pos) {
        ObservationEntity e = data.get(pos);
        h.tvText.setText(e.text);
        h.tvTime.setText(e.time);
        if (e.photoUri != null && !e.photoUri.isEmpty()) {
            h.img.setVisibility(View.VISIBLE);
            Glide.with(h.img.getContext()).load(e.photoUri).into(h.img);
        } else { h.img.setVisibility(View.GONE); }
        h.itemView.setOnClickListener(v -> onClick.onEdit(e));
        h.itemView.setOnLongClickListener(v -> { onLong.onDelete(e); return true; });
    }
    @Override public int getItemCount(){ return data.size(); }
    static class VH extends RecyclerView.ViewHolder{
        TextView tvText, tvTime; ImageView img;
        VH(@NonNull View item){ super(item); tvText=item.findViewById(R.id.tvObsText); tvTime=item.findViewById(R.id.tvObsTime); img=item.findViewById(R.id.imgPhoto); }
    }
}