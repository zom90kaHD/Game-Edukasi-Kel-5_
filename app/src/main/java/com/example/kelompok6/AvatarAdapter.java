package com.example.kelompok6;

import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.card.MaterialCardView;

import java.util.List;

public class AvatarAdapter extends RecyclerView.Adapter<AvatarAdapter.ViewHolder> {

    public interface OnAvatarClickListener {
        void onAvatarClick(int avatarResId);
    }

    private final List<Integer> avatarList;
    private int selectedAvatarResId;
    private final OnAvatarClickListener listener;

    public AvatarAdapter(List<Integer> avatarList, int selectedAvatarResId, OnAvatarClickListener listener) {
        this.avatarList = avatarList;
        this.selectedAvatarResId = selectedAvatarResId;
        this.listener = listener;
    }

    public void setSelectedAvatarResId(int selectedAvatarResId) {
        this.selectedAvatarResId = selectedAvatarResId;
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_avatar_option, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        int avatarResId = avatarList.get(position);
        holder.ivAvatarOption.setImageResource(avatarResId);
        holder.ivAvatarOption.setImageTintList(null);

        boolean isSelected = (avatarResId == selectedAvatarResId);
        if (isSelected) {
            holder.cvAvatarItem.setStrokeColor(Color.parseColor("#FFD700"));
            holder.cvAvatarItem.setStrokeWidth(8);
            holder.ivSelectedCheck.setVisibility(View.VISIBLE);
        } else {
            holder.cvAvatarItem.setStrokeColor(Color.parseColor("#E0E0E0"));
            holder.cvAvatarItem.setStrokeWidth(2);
            holder.ivSelectedCheck.setVisibility(View.GONE);
        }

        holder.cvAvatarItem.setOnClickListener(v -> {
            if (listener != null) {
                listener.onAvatarClick(avatarResId);
            }
        });
    }

    @Override
    public int getItemCount() {
        return avatarList != null ? avatarList.size() : 0;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        MaterialCardView cvAvatarItem;
        ImageView ivAvatarOption, ivSelectedCheck;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            cvAvatarItem = itemView.findViewById(R.id.cvAvatarItem);
            ivAvatarOption = itemView.findViewById(R.id.ivAvatarOption);
            ivSelectedCheck = itemView.findViewById(R.id.ivSelectedCheck);
        }
    }
}
