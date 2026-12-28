package com.example.kelompok6;

import android.content.Context;
import android.content.SharedPreferences;

import java.util.Map;

public class UserManager {

    private static final String PREF_NAME = "USER_SESSION_PREF";
    private static final String KEY_CURRENT_USER = "current_username";
    private static final String KEY_IS_LOGGED_IN = "is_logged_in";

    public static final String ROLE_USER = "USER";

    public static boolean isUsernameTaken(Context context, String username) {
        return DatabaseHelper.getInstance(context).isUsernameExists(username);
    }

    public static boolean registerUser(Context context, String username, String password, String fullName) {
        boolean success = DatabaseHelper.getInstance(context).insertUser(username, password, fullName, ROLE_USER);
        if (success) {
            login(context, username.trim());
        }
        return success;
    }

    public static boolean verifyLogin(Context context, String username, String password) {
        boolean valid = DatabaseHelper.getInstance(context).checkLoginCredentials(username, password);
        if (valid) {
            login(context, username.trim());
        }
        return valid;
    }

    public static void login(Context context, String username) {
        if (username == null || username.trim().isEmpty()) return;
        String cleanedName = username.trim();

        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit()
                .putString(KEY_CURRENT_USER, cleanedName)
                .putBoolean(KEY_IS_LOGGED_IN, true)
                .apply();

        LeaderboardManager.getInstance().updateUserScore(context, cleanedName, getScore(context, cleanedName));
    }

    public static void logout(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit()
                .putBoolean(KEY_IS_LOGGED_IN, false)
                .apply();
    }

    public static boolean isLoggedIn(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean(KEY_IS_LOGGED_IN, false);
    }

    public static String getCurrentUsername(Context context) {
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        if (!isLoggedIn(context)) {
            return "Pemain 1";
        }
        return prefs.getString(KEY_CURRENT_USER, "Pemain 1");
    }

    public static String getUserRole(Context context, String username) {
        return "User";
    }

    public static String getCurrentUserRole(Context context) {
        return "User";
    }

    public static boolean isAdmin(Context context) {
        return false;
    }

    public static String getFullName(Context context, String username) {
        return DatabaseHelper.getInstance(context).getFullName(username);
    }

    public static boolean updateFullName(Context context, String newFullName) {
        String username = getCurrentUsername(context);
        if (username == null || username.trim().isEmpty()) return false;

        boolean success = DatabaseHelper.getInstance(context).updateUserFullName(username, newFullName);
        if (success) {
            LeaderboardManager.getInstance().updateUserScore(context, username, getCurrentScore(context));
        }
        return success;
    }

    public static boolean resetPassword(Context context, String username, String newPassword) {
        if (username == null || username.trim().isEmpty()) return false;
        if (!isUsernameTaken(context, username)) {
            return false;
        }
        return DatabaseHelper.getInstance(context).updateUserPassword(username, newPassword);
    }

    public static boolean updateUsernameTag(Context context, String newUsername) {
        String currentUsername = getCurrentUsername(context);
        if (currentUsername == null || currentUsername.trim().isEmpty()) return false;
        String cleanedNew = newUsername != null ? newUsername.trim() : "";
        if (cleanedNew.isEmpty()) return false;

        if (cleanedNew.startsWith("@")) {
            cleanedNew = cleanedNew.substring(1).trim();
        }

        if (cleanedNew.equalsIgnoreCase(currentUsername)) {
            return true;
        }

        if (isUsernameTaken(context, cleanedNew)) {
            return false;
        }

        boolean success = DatabaseHelper.getInstance(context).updateUsername(currentUsername, cleanedNew);
        if (success) {
            SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
            int oldScore = prefs.getInt("saved_score_" + currentUsername.toLowerCase(), 0);
            int oldAvatar = prefs.getInt("saved_avatar_" + currentUsername.toLowerCase(), 0);

            prefs.edit()
                    .putString(KEY_CURRENT_USER, cleanedNew)
                    .putInt("saved_score_" + cleanedNew.toLowerCase(), oldScore)
                    .putInt("saved_avatar_" + cleanedNew.toLowerCase(), oldAvatar)
                    .apply();

            LeaderboardManager.getInstance().updateUserScore(context, cleanedNew, getScore(context, cleanedNew));
        }
        return success;
    }

    public static int getUserId(Context context, String username) {
        return DatabaseHelper.getInstance(context).getUserId(username);
    }

    public static int getCurrentUserId(Context context) {
        return getUserId(context, getCurrentUsername(context));
    }

    public static int getScore(Context context, String username) {
        if (username == null || username.trim().isEmpty()) return 0;
        int dbScore = DatabaseHelper.getInstance(context).getUserScore(username);
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        int spScore = prefs.getInt("saved_score_" + username.trim().toLowerCase(), 0);
        return Math.max(dbScore, spScore);
    }

    public static int getCurrentScore(Context context) {
        return getScore(context, getCurrentUsername(context));
    }

    public static void addScore(Context context, int points) {
        String username = getCurrentUsername(context);
        int currentScore = getScore(context, username);
        int newScore = currentScore + points;

        // Save in SharedPreferences as fallback protection
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putInt("saved_score_" + username.trim().toLowerCase(), newScore).apply();

        DatabaseHelper.getInstance(context).updateUserScore(username, newScore);
        LeaderboardManager.getInstance().updateUserScore(context, username, newScore);
    }

    public static Map<String, Integer> getAllUserScores(Context context) {
        return DatabaseHelper.getInstance(context).getAllUserScores();
    }

    public static int getTotalUsersCount(Context context) {
        return DatabaseHelper.getInstance(context).getTotalUsersCount();
    }

    public static int getUserAvatar(Context context, String username) {
        if (username == null || username.trim().isEmpty()) return R.drawable.game_avatar_01;
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        int spAvatar = prefs.getInt("saved_avatar_" + username.trim().toLowerCase(), 0);
        if (spAvatar != 0) {
            return spAvatar;
        }
        return DatabaseHelper.getInstance(context).getUserAvatar(username);
    }

    public static int getCurrentUserAvatar(Context context) {
        return getUserAvatar(context, getCurrentUsername(context));
    }

    public static void setCurrentUserAvatar(Context context, int avatarResId) {
        String username = getCurrentUsername(context);
        if (username == null || username.trim().isEmpty()) return;

        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putInt("saved_avatar_" + username.trim().toLowerCase(), avatarResId).apply();

        DatabaseHelper.getInstance(context).updateUserAvatar(username, avatarResId);
        LeaderboardManager.getInstance().updateUserScore(context, username, getCurrentScore(context));
    }
}
