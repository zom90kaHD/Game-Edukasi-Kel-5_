package com.example.kelompok6;

import android.app.Application;
import android.app.Activity;
import android.os.Bundle;
import android.view.Window;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

public class MyApplication extends Application {
    private int activityCount = 0;
    private static boolean isAppInForeground = false;

    public static boolean isAppInForeground() {
        return isAppInForeground;
    }

    @Override
    public void onCreate() {
        super.onCreate();

        DatabaseHelper.getInstance(this).getWritableDatabase();
        
        registerActivityLifecycleCallbacks(new ActivityLifecycleCallbacks() {
            @Override
            public void onActivityCreated(Activity activity, Bundle savedInstanceState) {
                hideSystemUI(activity);
            }

            @Override
            public void onActivityStarted(Activity activity) {
                activityCount++;
                isAppInForeground = true;
                
                if (!(activity instanceof SplashActivity) && 
                    !(activity instanceof QuizActivity) && 
                    !(activity instanceof HasilQuizActivity) && 
                    !(activity instanceof PembahasanActivity)) {
                    MusicManager.startMusic(activity);
                }
            }

            @Override
            public void onActivityResumed(Activity activity) {
                hideSystemUI(activity);
            }

            @Override
            public void onActivityStopped(Activity activity) {
                activityCount--;
                if (activityCount <= 0) {
                    isAppInForeground = false;
                    MusicManager.pauseMusic();
                }
            }

            @Override public void onActivityPaused(Activity activity) {}
            @Override public void onActivitySaveInstanceState(Activity activity, Bundle outState) {}
            @Override public void onActivityDestroyed(Activity activity) {
                if (activity instanceof HomeActivity && activity.isFinishing()) {
                    MusicManager.stopMusic();
                }
            }
        });
    }

    private void hideSystemUI(Activity activity) {
        Window window = activity.getWindow();
        if (window != null) {
            WindowInsetsControllerCompat controller = WindowCompat.getInsetsController(window, window.getDecorView());
            if (controller != null) {
                controller.hide(WindowInsetsCompat.Type.systemBars());
                controller.setSystemBarsBehavior(WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);
            }
        }
    }
}
