package com.recensepro.mobile.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.recensepro.mobile.R;
import com.recensepro.mobile.model.RegionCountResponse;

import java.util.ArrayList;
import java.util.List;

public class StatistiqueRegionAdapter extends RecyclerView.Adapter<StatistiqueRegionAdapter.ViewHolder> {

    private final List<RegionCountResponse> stats = new ArrayList<>();

    public void setStatistiques(List<RegionCountResponse> data) {
        stats.clear();
        stats.addAll(data);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_statistique_region, parent, false);
        return new ViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder h, int position) {
        RegionCountResponse item = stats.get(position);
        h.tvRegionNom.setText(item.getRegion());
        h.tvRegionCount.setText(h.itemView.getContext()
                .getString(R.string.format_nombre_recenses, item.getNombrePersonnes()));
    }

    @Override
    public int getItemCount() {
        return stats.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        final TextView tvRegionNom, tvRegionCount;

        ViewHolder(View v) {
            super(v);
            tvRegionNom = v.findViewById(R.id.tvRegionNom);
            tvRegionCount = v.findViewById(R.id.tvRegionCount);
        }
    }
}
