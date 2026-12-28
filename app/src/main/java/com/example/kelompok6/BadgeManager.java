package com.example.kelompok6;

import android.content.Context;
import android.content.SharedPreferences;

public class BadgeManager {

    private static final String PREF_NAME = "BADGE_PREF";

    public static void unlockPenjelajah(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean("badge_penjelajah", true).apply();
    }

    public static void unlockAhli(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean("badge_ahli", true).apply();
    }

    public static void unlockMaster(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        prefs.edit().putBoolean("badge_master", true).apply();
    }

    public static boolean isPenjelajahUnlocked(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean("badge_penjelajah", false);
    }

    public static boolean isAhliUnlocked(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean("badge_ahli", false);
    }

    public static boolean isMasterUnlocked(Context context){
        SharedPreferences prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        return prefs.getBoolean("badge_master", false);
    }

    public static int getUnlockedBadgeCount(Context context) {
        int count = 0;
        if (isPenjelajahUnlocked(context)) count++;
        if (isAhliUnlocked(context)) count++;
        if (isMasterUnlocked(context)) count++;
        return count;
    }
}
