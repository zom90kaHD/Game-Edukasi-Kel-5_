package com.example.kelompok6;

import android.content.Context;
import android.media.MediaPlayer;
import java.util.Random;

public class MusicManager {
    private static MediaPlayer musicPlayer;
    private static boolean isMuted = false;
    private static int currentResId = R.raw.anak_daro; 
    private static float currentVolume = 0.5f; 

    public interface MusicChangeListener {
        void onSongChanged(int resId);
    }

    private static MusicChangeListener musicChangeListener;

    private static final int[] PLAYLIST = {
            R.raw.anak_daro,
            R.raw.malam_bainai,
            R.raw.tak_tong_tong,
            R.raw.ayam_den_lapeh,
            R.raw.sepatu_gelang,
            R.raw.kambanglah_bungo,
            R.raw.andam_andam,
            R.raw.din_din_badindin,
            R.raw.malereang_ai,
            R.raw.malereng_tabing_malereng_mak_oi
    };

    public static void setMusicChangeListener(MusicChangeListener listener) {
        musicChangeListener = listener;
    }

    public static void startMusic(Context context) {
        if (isMuted || !MyApplication.isAppInForeground()) return;
        
        if (musicPlayer == null) {
            playSong(context, currentResId);
        } else if (!musicPlayer.isPlaying()) {
            musicPlayer.start();
        }
    }

    public static void playSong(Context context, int resId) {
        currentResId = resId;
        if (musicPlayer != null) {
            musicPlayer.stop();
            musicPlayer.release();
        }
        
        musicPlayer = MediaPlayer.create(context.getApplicationContext(), resId);
        if (musicPlayer != null) {
            musicPlayer.setLooping(false);
            musicPlayer.setVolume(currentVolume, currentVolume);
            
            if (!isMuted && MyApplication.isAppInForeground()) {
                musicPlayer.start();
            }
            
            if (musicChangeListener != null) {
                musicChangeListener.onSongChanged(resId);
            }

            musicPlayer.setOnCompletionListener(mp -> playRandomSong(context));
        }
    }

    public static void setVolume(float volume) {
        currentVolume = volume;
        if (musicPlayer != null) {
            musicPlayer.setVolume(currentVolume, currentVolume);
        }
    }

    public static float getVolume() {
        return currentVolume;
    }

    public static void playRandomSong(Context context) {
        int randomResId = PLAYLIST[new Random().nextInt(PLAYLIST.length)];
        playSong(context, randomResId);
    }

    public static void stopMusic() {
        if (musicPlayer != null) {
            musicPlayer.stop();
            musicPlayer.release();
            musicPlayer = null;
        }
    }

    public static void toggleMusic(Context context) {
        if (isMuted) {
            isMuted = false;
            startMusic(context);
        } else {
            isMuted = true;
            pauseMusic();
        }
    }

    public static void pauseMusic() {
        if (musicPlayer != null && musicPlayer.isPlaying()) {
            musicPlayer.pause();
        }
    }

    public static boolean isMuted() {
        return isMuted;
    }

    public static int getCurrentResId() {
        return currentResId;
    }

    public static void playClickSound(Context context) {
        MediaPlayer mp = MediaPlayer.create(context, R.raw.buttonclick);
        mp.setOnCompletionListener(MediaPlayer::release);
        mp.start();
    }
}
