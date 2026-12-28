package com.example.kelompok6;

import android.content.res.ColorStateList;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.RecyclerView;

import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class LeaderboardAdapter extends RecyclerView.Adapter<LeaderboardAdapter.ViewHolder> {

    private final List<LeaderboardItem> itemList = new ArrayList<>();
    private final NumberFormat formatter = NumberFormat.getInstance(new Locale("id", "ID"));

    public void setItems(List<LeaderboardItem> newItems) {
        if (newItems == null) {
            itemList.clear();
            notifyDataSetChanged();
            return;
        }

        DiffUtil.DiffResult diffResult = DiffUtil.calculateDiff(new DiffUtil.Callback() {
            @Override
            public int getOldListSize() {
                return itemList.size();
            }

            @Override
            public int getNewListSize() {
                return newItems.size();
            }

            @Override
            public boolean areItemsTheSame(int oldItemPosition, int newItemPosition) {
                return itemList.get(oldItemPosition).getUsername()
                        .equalsIgnoreCase(newItems.get(newItemPosition).getUsername());
            }

            @Override
            public boolean areContentsTheSame(int oldItemPosition, int newItemPosition) {
                LeaderboardItem oldItem = itemList.get(oldItemPosition);
                LeaderboardItem newItem = newItems.get(newItemPosition);
                return oldItem.getRank() == newItem.getRank() &&
                        oldItem.getScore() == newItem.getScore() &&
                        oldItem.isCurrentUser() == newItem.isCurrentUser();
            }
        });

        itemList.clear();
        itemList.addAll(newItems);
        diffResult.dispatchUpdatesTo(this);
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_leaderboard, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        LeaderboardItem item = itemList.get(position);

        holder.tvRank.setText(String.valueOf(item.getRank()));
        holder.tvUsername.setText(item.getUsername());
        holder.tvScore.setText(formatter.format(item.getScore()));

        int avatarRes = item.getAvatarResId();
        if (avatarRes != 0 && avatarRes != R.drawable.ic_person) {
            holder.ivAvatar.setImageResource(avatarRes);
            holder.ivAvatar.setImageTintList(null);
            holder.ivAvatar.setPadding(0, 0, 0, 0);
            ViewGroup.LayoutParams params = holder.ivAvatar.getLayoutParams();
            params.width = ViewGroup.LayoutParams.MATCH_PARENT;
            params.height = ViewGroup.LayoutParams.MATCH_PARENT;
            holder.ivAvatar.setLayoutParams(params);
        } else {
            holder.ivAvatar.setImageResource(R.drawable.ic_person);
            holder.ivAvatar.setImageTintList(ColorStateList.valueOf(Color.WHITE));
            int paddingPx = (int) (4 * holder.itemView.getContext().getResources().getDisplayMetrics().density);
            holder.ivAvatar.setPadding(paddingPx, paddingPx, paddingPx, paddingPx);
        }

        if (item.isCurrentUser()) {
            holder.flAvatarContainer.setBackgroundResource(R.drawable.bg_leaderboard_pill_user);
            holder.flUsernameContainer.setBackgroundResource(R.drawable.bg_leaderboard_pill_user);
            holder.flScoreContainer.setBackgroundResource(R.drawable.bg_leaderboard_pill_user);
        } else {
            holder.flAvatarContainer.setBackgroundResource(R.drawable.bg_leaderboard_pill);
            holder.flUsernameContainer.setBackgroundResource(R.drawable.bg_leaderboard_pill);
            holder.flScoreContainer.setBackgroundResource(R.drawable.bg_leaderboard_pill);
        }
    }

    @Override
    public int getItemCount() {
        return itemList.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvRank, tvUsername, tvScore;
        ImageView ivAvatar;
        FrameLayout flAvatarContainer, flUsernameContainer, flScoreContainer;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRank = itemView.findViewById(R.id.tvRank);
            tvUsername = itemView.findViewById(R.id.tvUsername);
            tvScore = itemView.findViewById(R.id.tvScore);
            ivAvatar = itemView.findViewById(R.id.ivAvatar);
            flAvatarContainer = itemView.findViewById(R.id.flAvatarContainer);
            flUsernameContainer = itemView.findViewById(R.id.flUsernameContainer);
            flScoreContainer = itemView.findViewById(R.id.flScoreContainer);
        }
    }
}
