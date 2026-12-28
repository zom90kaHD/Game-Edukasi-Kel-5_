package com.example.kelompok6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CeritaAdapter extends RecyclerView.Adapter<CeritaAdapter.CeritaViewHolder> {

    private List<String> listHalaman;

    public CeritaAdapter(List<String> listHalaman) {
        this.listHalaman = listHalaman;
    }

    @NonNull
    @Override
    public CeritaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_page_cerita, parent, false);
        return new CeritaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CeritaViewHolder holder, int position) {
        holder.tvIsiHalaman.setText(listHalaman.get(position));
    }

    @Override
    public int getItemCount() {
        return listHalaman.size();
    }

    static class CeritaViewHolder extends RecyclerView.ViewHolder {
        TextView tvIsiHalaman;

        public CeritaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvIsiHalaman = itemView.findViewById(R.id.tvIsiHalaman);
        }
    }
}