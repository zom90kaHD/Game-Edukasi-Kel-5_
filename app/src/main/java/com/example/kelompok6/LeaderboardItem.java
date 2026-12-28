package com.example.kelompok6;

public class LeaderboardItem {
    private int rank;
    private String username;
    private long score;
    private boolean isCurrentUser;
    private int avatarResId;

    public LeaderboardItem(int rank, String username, long score, boolean isCurrentUser, int avatarResId) {
        this.rank = rank;
        this.username = username;
        this.score = score;
        this.isCurrentUser = isCurrentUser;
        this.avatarResId = avatarResId;
    }

    public int getRank() {
        return rank;
    }

    public void setRank(int rank) {
        this.rank = rank;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public long getScore() {
        return score;
    }

    public void setScore(long score) {
        this.score = score;
    }

    public boolean isCurrentUser() {
        return isCurrentUser;
    }

    public void setCurrentUser(boolean currentUser) {
        isCurrentUser = currentUser;
    }

    public int getAvatarResId() {
        return avatarResId;
    }

    public void setAvatarResId(int avatarResId) {
        this.avatarResId = avatarResId;
    }
}
