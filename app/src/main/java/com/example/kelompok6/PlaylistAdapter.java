package com.example.kelompok6;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class PlaylistAdapter extends RecyclerView.Adapter<PlaylistAdapter.ViewHolder> {

    private final String[] namaLagu;
    private final OnItemClickListener listener;
    private int currentPlayingIndex = -1;

    public interface OnItemClickListener {
        void onItemClick(int position);
    }

    public PlaylistAdapter(String[] namaLagu, OnItemClickListener listener) {
        this.namaLagu = namaLagu;
        this.listener = listener;
    }

    public void setCurrentPlayingIndex(int index) {
        this.currentPlayingIndex = index;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_playlist, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.tvSongTitle.setText(namaLagu[position]);
        
        if (position == currentPlayingIndex) {
            holder.ivPlaying.setVisibility(View.VISIBLE);
            holder.tvSongTitle.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.holo_red_dark));
        } else {
            holder.ivPlaying.setVisibility(View.GONE);
            holder.tvSongTitle.setTextColor(holder.itemView.getContext().getResources().getColor(android.R.color.black));
        }

        holder.itemView.setOnClickListener(v -> listener.onItemClick(position));
    }

    @Override
    public int getItemCount() {
        return namaLagu.length;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvSongTitle;
        ImageView ivPlaying;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSongTitle = itemView.findViewById(R.id.tvSongTitle);
            ivPlaying = itemView.findViewById(R.id.ivPlaying);
        }
    }
}
