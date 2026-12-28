package com.example.kelompok6;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;

import java.util.ArrayList;
import java.util.List;

public class LeaderboardManager {

    public interface OnLeaderboardChangeListener {
        void onLeaderboardChanged(List<LeaderboardItem> items);
    }

    private static LeaderboardManager instance;
    private final List<OnLeaderboardChangeListener> listeners = new ArrayList<>();
    private final Handler mainHandler = new Handler(Looper.getMainLooper());
    private Runnable realtimeRunnable;
    private boolean isRealtimeRunning = false;

    private LeaderboardManager() {
    }

    public static synchronized LeaderboardManager getInstance() {
        if (instance == null) {
            instance = new LeaderboardManager();
        }
        return instance;
    }

    public void addListener(OnLeaderboardChangeListener listener) {
        if (listener != null && !listeners.contains(listener)) {
            listeners.add(listener);
        }
    }

    public void removeListener(OnLeaderboardChangeListener listener) {
        if (listener != null) {
            listeners.remove(listener);
        }
    }

    public void startRealtimeUpdates(Context context) {
        if (isRealtimeRunning || context == null) return;
        isRealtimeRunning = true;

        realtimeRunnable = new Runnable() {
            @Override
            public void run() {
                if (!isRealtimeRunning) return;

                Context appContext = context.getApplicationContext();

                // Refresh active user score in database if logged in
                if (UserManager.isLoggedIn(appContext)) {
                    String currentUser = UserManager.getCurrentUsername(appContext);
                    int userScore = UserManager.getCurrentScore(appContext);
                    DatabaseHelper.getInstance(appContext).saveOrUpdateLeaderboard(currentUser, userScore);
                }

                // Notify UI listeners
                notifyListeners(appContext);

                // Schedule next sync after 2.5 seconds
                mainHandler.postDelayed(this, 2500);
            }
        };

        mainHandler.post(realtimeRunnable);
    }

    public void stopRealtimeUpdates() {
        isRealtimeRunning = false;
        if (realtimeRunnable != null) {
            mainHandler.removeCallbacks(realtimeRunnable);
            realtimeRunnable = null;
        }
    }

    public void updateUserScore(Context context, String username, long newScore) {
        if (username == null || username.trim().isEmpty() || context == null) return;
        DatabaseHelper.getInstance(context).saveOrUpdateLeaderboard(username, (int) newScore);
        notifyListeners(context);
    }

    public void notifyListeners(Context context) {
        if (context == null) return;
        Context appContext = context.getApplicationContext();
        List<LeaderboardItem> currentList = getLeaderboardList(appContext);
        mainHandler.post(() -> {
            for (OnLeaderboardChangeListener listener : new ArrayList<>(listeners)) {
                listener.onLeaderboardChanged(currentList);
            }
        });
    }

    public List<LeaderboardItem> getLeaderboardList(Context context) {
        if (context == null) return new ArrayList<>();
        String currentActiveUser = UserManager.getCurrentUsername(context);
        return DatabaseHelper.getInstance(context).getLeaderboardFromDatabase(currentActiveUser);
    }
}

