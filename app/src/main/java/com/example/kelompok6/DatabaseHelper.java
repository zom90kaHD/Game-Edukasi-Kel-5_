package com.example.kelompok6;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;

import java.io.ByteArrayOutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class DatabaseHelper extends SQLiteOpenHelper {

    private static final String DATABASE_NAME = "rancak_app.db";
    private static final int DATABASE_VERSION = 14;

    public static final String TABLE_USERS = "table_users";
    public static final String COL_USER_ID = "id";
    public static final String COL_USERNAME = "username";
    public static final String COL_PASSWORD = "password";
    public static final String COL_FULL_NAME = "full_name";
    public static final String COL_SCORE = "score";
    public static final String COL_AVATAR = "avatar";

    public static final String TABLE_SCORE = "table_score";
    public static final String TABLE_LEADERBOARD = TABLE_SCORE;
    public static final String COL_LB_ID = "id";
    public static final String COL_LB_USERNAME = "username";
    public static final String COL_LB_SCORE = "score";
    public static final String COL_LB_UPDATED_AT = "updated_at";

    public static final String TABLE_SOAL = "table_soal";
    public static final String COL_SOAL_ID = "id";
    public static final String COL_PERTANYAAN = "pertanyaan";
    public static final String COL_OPSI_A = "opsi_a";
    public static final String COL_OPSI_B = "opsi_b";
    public static final String COL_OPSI_C = "opsi_c";
    public static final String COL_OPSI_D = "opsi_d";
    public static final String COL_JAWABAN = "jawaban";
    public static final String COL_PENJELASAN = "penjelasan";
    public static final String COL_GAMBAR = "gambar";
    public static final String COL_AUDIO = "audio";
    public static final String COL_LEVEL = "level"; // "mudah", "sedang", "sulit"
    public static final String COL_TYPE = "type";   // "gambar", "audio", "biasa"

    public static final String TABLE_MEDIA_BLOB = "table_media_blob";
    public static final String COL_BLOB_ID = "id";
    public static final String COL_BLOB_NAMA = "nama";
    public static final String COL_BLOB_GAMBAR = "gambar_blob";
    public static final String COL_BLOB_AUDIO = "audio_blob";

    private static DatabaseHelper instance;

    public static synchronized DatabaseHelper getInstance(Context context) {
        if (instance == null) {
            instance = new DatabaseHelper(context.getApplicationContext());
        }
        return instance;
    }

    private DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String createTableUsers = "CREATE TABLE IF NOT EXISTS " + TABLE_USERS + " (" +
                COL_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_USERNAME + " TEXT UNIQUE, " +
                COL_PASSWORD + " TEXT, " +
                COL_FULL_NAME + " TEXT, " +
                COL_SCORE + " INTEGER DEFAULT 0, " +
                COL_AVATAR + " INTEGER DEFAULT 0" +
                ")";

        String createTableScore = "CREATE TABLE IF NOT EXISTS " + TABLE_SCORE + " (" +
                COL_LB_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_LB_USERNAME + " TEXT UNIQUE, " +
                COL_LB_SCORE + " INTEGER DEFAULT 0, " +
                COL_LB_UPDATED_AT + " TEXT, " +
                COL_AVATAR + " INTEGER DEFAULT 0" +
                ")";

        String createTableSoal = "CREATE TABLE IF NOT EXISTS " + TABLE_SOAL + " (" +
                COL_SOAL_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_PERTANYAAN + " TEXT, " +
                COL_OPSI_A + " TEXT, " +
                COL_OPSI_B + " TEXT, " +
                COL_OPSI_C + " TEXT, " +
                COL_OPSI_D + " TEXT, " +
                COL_JAWABAN + " TEXT, " +
                COL_PENJELASAN + " TEXT, " +
                COL_GAMBAR + " INTEGER, " +
                COL_AUDIO + " INTEGER, " +
                COL_LEVEL + " TEXT, " +
                COL_TYPE + " TEXT" +
                ")";

        String createTableMediaBlob = "CREATE TABLE IF NOT EXISTS " + TABLE_MEDIA_BLOB + " (" +
                COL_BLOB_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                COL_BLOB_NAMA + " TEXT, " +
                COL_BLOB_GAMBAR + " BLOB, " +
                COL_BLOB_AUDIO + " BLOB" +
                ")";

        db.execSQL(createTableUsers);
        db.execSQL(createTableScore);
        db.execSQL(createTableSoal);
        db.execSQL(createTableMediaBlob);

        // Seed initial questions from DataSoal
        for (Soal s : DataSoal.getAllSoal()) {
            ContentValues cv = new ContentValues();
            cv.put(COL_PERTANYAAN, s.getPertanyaan());
            cv.put(COL_OPSI_A, s.getOpsiA());
            cv.put(COL_OPSI_B, s.getOpsiB());
            cv.put(COL_OPSI_C, s.getOpsiC());
            cv.put(COL_OPSI_D, s.getOpsiD());
            cv.put(COL_JAWABAN, s.getJawaban());
            cv.put(COL_PENJELASAN, s.getPenjelasan());
            cv.put(COL_GAMBAR, s.getGambar());
            cv.put(COL_AUDIO, s.getAudio());
            cv.put(COL_LEVEL, s.getLevel());
            cv.put(COL_TYPE, s.getType());
            db.insert(TABLE_SOAL, null, cv);
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        try {
            db.execSQL("ALTER TABLE " + TABLE_USERS + " ADD COLUMN " + COL_AVATAR + " INTEGER DEFAULT 0");
        } catch (Exception ignored) {
        }
        try {
            db.execSQL("ALTER TABLE " + TABLE_SCORE + " ADD COLUMN " + COL_AVATAR + " INTEGER DEFAULT 0");
        } catch (Exception ignored) {
        }
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_SOAL);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_MEDIA_BLOB);
        onCreate(db);
    }

    @Override
    public void onOpen(SQLiteDatabase db) {
        super.onOpen(db);
        try {
            db.delete(TABLE_USERS, COL_USERNAME + "=? COLLATE NOCASE", new String[]{"admin"});
            db.delete(TABLE_SCORE, COL_LB_USERNAME + "=? COLLATE NOCASE", new String[]{"admin"});
        } catch (Exception ignored) {
        }
    }

    public ArrayList<Soal> getSoalByTypeAndLevel(String type, String level) {
        ArrayList<Soal> listSoal = new ArrayList<>();
        try {
            SQLiteDatabase db = getReadableDatabase();
            Cursor cursor = db.query(TABLE_SOAL, null, COL_TYPE + "=? AND " + COL_LEVEL + "=?",
                    new String[]{type, level}, null, null, null);

            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(COL_SOAL_ID));
                    String p = cursor.getString(cursor.getColumnIndexOrThrow(COL_PERTANYAAN));
                    String a = cursor.getString(cursor.getColumnIndexOrThrow(COL_OPSI_A));
                    String b = cursor.getString(cursor.getColumnIndexOrThrow(COL_OPSI_B));
                    String c = cursor.getString(cursor.getColumnIndexOrThrow(COL_OPSI_C));
                    String d = cursor.getString(cursor.getColumnIndexOrThrow(COL_OPSI_D));
                    String jaw = cursor.getString(cursor.getColumnIndexOrThrow(COL_JAWABAN));
                    String pen = cursor.getString(cursor.getColumnIndexOrThrow(COL_PENJELASAN));
                    int img = cursor.getInt(cursor.getColumnIndexOrThrow(COL_GAMBAR));
                    int aud = cursor.getInt(cursor.getColumnIndexOrThrow(COL_AUDIO));
                    String lvl = cursor.getString(cursor.getColumnIndexOrThrow(COL_LEVEL));
                    String typ = cursor.getString(cursor.getColumnIndexOrThrow(COL_TYPE));

                    listSoal.add(new Soal(id, p, a, b, c, d, jaw, pen, img, aud, lvl, typ));
                } while (cursor.moveToNext());
                cursor.close();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return listSoal;
    }

    public boolean isUsernameExists(String username) {
        if (username == null) return false;
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USERNAME},
                COL_USERNAME + "=?", new String[]{username.trim().toLowerCase()},
                null, null, null);
        boolean exists = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        return exists;
    }

    public boolean insertUser(String username, String password, String fullName) {
        if (isUsernameExists(username)) return false;
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        String cleanedUsername = username.trim().toLowerCase();
        String displayName = (fullName != null && !fullName.trim().isEmpty()) ? fullName.trim() : username.trim();
        values.put(COL_USERNAME, cleanedUsername);
        values.put(COL_PASSWORD, password);
        values.put(COL_FULL_NAME, displayName);
        values.put(COL_SCORE, 0);

        long result = db.insert(TABLE_USERS, null, values);
        if (result != -1) {
            saveOrUpdateLeaderboard(displayName, 0);
        }
        return result != -1;
    }

    public boolean insertUser(String username, String password, String fullName, String role) {
        return insertUser(username, password, fullName);
    }

    public boolean checkLoginCredentials(String username, String password) {
        if (username == null || password == null) return false;
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USERNAME},
                COL_USERNAME + "=? AND " + COL_PASSWORD + "=?",
                new String[]{username.trim().toLowerCase(), password},
                null, null, null);
        boolean valid = (cursor != null && cursor.getCount() > 0);
        if (cursor != null) cursor.close();
        return valid;
    }

    public String getUserRole(String username) {
        return "User";
    }

    public int getUserId(String username) {
        if (username == null || username.trim().isEmpty()) return -1;
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USER_ID},
                COL_USERNAME + "=? COLLATE NOCASE", new String[]{username.trim()},
                null, null, null);
        int userId = -1;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int colIdx = cursor.getColumnIndex(COL_USER_ID);
                if (colIdx != -1) userId = cursor.getInt(colIdx);
            }
            cursor.close();
        }
        return userId;
    }

    public String getFullName(String username) {
        if (username == null) return "";
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_FULL_NAME},
                COL_USERNAME + "=?", new String[]{username.trim().toLowerCase()},
                null, null, null);
        String fullName = username;
        if (cursor != null && cursor.moveToFirst()) {
            int colIdx = cursor.getColumnIndex(COL_FULL_NAME);
            if (colIdx != -1) fullName = cursor.getString(colIdx);
            cursor.close();
        }
        return fullName;
    }

    public boolean updateUserFullName(String username, String newFullName) {
        if (username == null || username.trim().isEmpty()) return false;
        String cleanedUser = username.trim().toLowerCase();
        String displayName = (newFullName != null && !newFullName.trim().isEmpty()) ? newFullName.trim() : username.trim();

        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_FULL_NAME, displayName);

        int rows = db.update(TABLE_USERS, values, COL_USERNAME + "=?", new String[]{cleanedUser});
        return rows > 0;
    }

    public boolean updateUserPassword(String username, String newPassword) {
        if (username == null || username.trim().isEmpty() || newPassword == null || newPassword.trim().isEmpty()) {
            return false;
        }
        SQLiteDatabase db = getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_PASSWORD, newPassword);

        int rows = db.update(TABLE_USERS, values, COL_USERNAME + "=? COLLATE NOCASE", new String[]{username.trim()});
        return rows > 0;
    }

    public boolean updateUsername(String oldUsername, String newUsername) {
        if (oldUsername == null || newUsername == null) return false;
        String cleanedOld = oldUsername.trim();
        String cleanedNew = newUsername.trim();
        if (cleanedNew.isEmpty()) return false;

        SQLiteDatabase db = getWritableDatabase();
        db.beginTransaction();
        try {
            ContentValues vUser = new ContentValues();
            vUser.put(COL_USERNAME, cleanedNew.toLowerCase());
            db.update(TABLE_USERS, vUser, COL_USERNAME + "=? COLLATE NOCASE", new String[]{cleanedOld});

            ContentValues vScore = new ContentValues();
            vScore.put(COL_LB_USERNAME, cleanedNew);
            db.update(TABLE_SCORE, vScore, COL_LB_USERNAME + "=? COLLATE NOCASE", new String[]{cleanedOld});

            db.setTransactionSuccessful();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        } finally {
            db.endTransaction();
        }
    }

    public int getUserScore(String username) {
        if (username == null || username.trim().isEmpty()) return 0;
        String cleaned = username.trim();
        SQLiteDatabase db = getReadableDatabase();
        int scoreFromUsers = 0;
        int scoreFromScoreTable = 0;

        // 1. Cek di TABLE_USERS
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_SCORE},
                COL_USERNAME + "=? COLLATE NOCASE", new String[]{cleaned},
                null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int colIdx = cursor.getColumnIndex(COL_SCORE);
                if (colIdx != -1) scoreFromUsers = cursor.getInt(colIdx);
            }
            cursor.close();
        }

        // 2. Cek di TABLE_SCORE
        Cursor lbCursor = db.query(TABLE_SCORE, new String[]{COL_LB_SCORE},
                COL_LB_USERNAME + "=? COLLATE NOCASE", new String[]{cleaned},
                null, null, null);
        if (lbCursor != null) {
            if (lbCursor.moveToFirst()) {
                int colIdx = lbCursor.getColumnIndex(COL_LB_SCORE);
                if (colIdx != -1) scoreFromScoreTable = lbCursor.getInt(colIdx);
            }
            lbCursor.close();
        }

        return Math.max(scoreFromUsers, scoreFromScoreTable);
    }

    public void updateUserScore(String username, int newScore) {
        if (username == null || username.trim().isEmpty()) return;
        String cleanedUser = username.trim();
        SQLiteDatabase db = getWritableDatabase();

        // Jaga agar skor baru tidak lebih rendah dari skor yang pernah didapat sebelumnya
        int existingScore = getUserScore(cleanedUser);
        int finalScore = Math.max(newScore, existingScore);

        // 1. Update/insert di TABLE_USERS
        ContentValues values = new ContentValues();
        values.put(COL_SCORE, finalScore);
        int rows = db.update(TABLE_USERS, values, COL_USERNAME + "=? COLLATE NOCASE", new String[]{cleanedUser});

        if (rows == 0) {
            ContentValues newUsersVal = new ContentValues();
            newUsersVal.put(COL_USERNAME, cleanedUser.toLowerCase());
            newUsersVal.put(COL_PASSWORD, "");
            newUsersVal.put(COL_FULL_NAME, cleanedUser);
            newUsersVal.put(COL_SCORE, finalScore);
            db.insertWithOnConflict(TABLE_USERS, null, newUsersVal, SQLiteDatabase.CONFLICT_REPLACE);
        }

        // 2. Update/insert di TABLE_SCORE
        saveOrUpdateLeaderboard(cleanedUser, finalScore);
    }

    public int getUserAvatar(String username) {
        if (username == null || username.trim().isEmpty()) return R.drawable.game_avatar_01;
        String cleaned = username.trim();
        SQLiteDatabase db = getReadableDatabase();
        int avatarRes = 0;

        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_AVATAR},
                COL_USERNAME + "=? COLLATE NOCASE", new String[]{cleaned},
                null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int colIdx = cursor.getColumnIndex(COL_AVATAR);
                if (colIdx != -1) avatarRes = cursor.getInt(colIdx);
            }
            cursor.close();
        }

        if (avatarRes == 0) {
            Cursor lbCursor = db.query(TABLE_SCORE, new String[]{COL_AVATAR},
                    COL_LB_USERNAME + "=? COLLATE NOCASE", new String[]{cleaned},
                    null, null, null);
            if (lbCursor != null) {
                if (lbCursor.moveToFirst()) {
                    int colIdx = lbCursor.getColumnIndex(COL_AVATAR);
                    if (colIdx != -1) avatarRes = lbCursor.getInt(colIdx);
                }
                lbCursor.close();
            }
        }

        return avatarRes != 0 ? avatarRes : R.drawable.game_avatar_01;
    }

    public void updateUserAvatar(String username, int avatarResId) {
        if (username == null || username.trim().isEmpty()) return;
        String cleanedUser = username.trim();
        SQLiteDatabase db = getWritableDatabase();

        ContentValues values = new ContentValues();
        values.put(COL_AVATAR, avatarResId);

        db.update(TABLE_USERS, values, COL_USERNAME + "=? COLLATE NOCASE", new String[]{cleanedUser});
        db.update(TABLE_SCORE, values, COL_LB_USERNAME + "=? COLLATE NOCASE", new String[]{cleanedUser});
    }

    public void saveOrUpdateLeaderboard(String username, int score) {
        if (username == null || username.trim().isEmpty()) return;
        SQLiteDatabase db = getWritableDatabase();

        int existingScore = getUserScore(username.trim());
        int finalScore = Math.max(score, existingScore);
        int avatar = getUserAvatar(username.trim());

        ContentValues values = new ContentValues();
        values.put(COL_LB_USERNAME, username.trim());
        values.put(COL_LB_SCORE, finalScore);
        values.put(COL_LB_UPDATED_AT, new SimpleDateFormat("dd-MM-yyyy HH:mm:ss", Locale.getDefault()).format(new Date()));
        values.put(COL_AVATAR, avatar);

        db.insertWithOnConflict(TABLE_SCORE, null, values, SQLiteDatabase.CONFLICT_REPLACE);
    }

    public void clearLeaderboardData() {
        SQLiteDatabase db = getWritableDatabase();
        db.delete(TABLE_SCORE, null, null);
    }

    public int getTotalUsersCount() {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT COUNT(*) FROM " + TABLE_SCORE, null);
        int count = 0;
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                count = cursor.getInt(0);
            }
            cursor.close();
        }
        return count;
    }

    public void syncUsersToLeaderboard() {
        SQLiteDatabase db = getWritableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USERNAME, COL_SCORE, COL_FULL_NAME},
                null, null, null, null, null);
        if (cursor != null) {
            while (cursor.moveToNext()) {
                int uIdx = cursor.getColumnIndex(COL_USERNAME);
                int sIdx = cursor.getColumnIndex(COL_SCORE);
                int fIdx = cursor.getColumnIndex(COL_FULL_NAME);
                if (uIdx != -1 && sIdx != -1) {
                    String username = cursor.getString(uIdx);
                    String fullName = (fIdx != -1) ? cursor.getString(fIdx) : username;
                    int userTableScore = cursor.getInt(sIdx);
                    String displayName = (fullName != null && !fullName.trim().isEmpty()) ? fullName : username;
                    int existingScore = getUserScore(displayName);
                    int finalScore = Math.max(userTableScore, existingScore);
                    saveOrUpdateLeaderboard(displayName, finalScore);
                }
            }
            cursor.close();
        }
    }

    public List<LeaderboardItem> getLeaderboardFromDatabase(String currentActiveUser) {
        syncUsersToLeaderboard();
        if (currentActiveUser != null && !currentActiveUser.trim().isEmpty()) {
            saveOrUpdateLeaderboard(currentActiveUser, getUserScore(currentActiveUser));
        }

        List<LeaderboardItem> items = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_LEADERBOARD, null, null, null, null, null, COL_LB_SCORE + " DESC");

        int rank = 1;
        if (cursor != null) {
            while (cursor.moveToNext()) {
                int uIdx = cursor.getColumnIndex(COL_LB_USERNAME);
                int sIdx = cursor.getColumnIndex(COL_LB_SCORE);
                int aIdx = cursor.getColumnIndex(COL_AVATAR);
                if (uIdx != -1 && sIdx != -1) {
                    String username = cursor.getString(uIdx);
                    long score = cursor.getLong(sIdx);
                    int avatarRes = (aIdx != -1) ? cursor.getInt(aIdx) : 0;
                    if (avatarRes == 0) {
                        avatarRes = R.drawable.game_avatar_01;
                    }
                    boolean isCurrent = username.equalsIgnoreCase(currentActiveUser);
                    items.add(new LeaderboardItem(
                            rank,
                            username,
                            score,
                            isCurrent,
                            avatarRes
                    ));
                    rank++;
                }
            }
            cursor.close();
        }
        return items;
    }

    public Map<String, Integer> getAllUserScores() {
        Map<String, Integer> scores = new HashMap<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_USERS, new String[]{COL_USERNAME, COL_SCORE},
                null, null, null, null, COL_SCORE + " DESC");

        if (cursor != null) {
            while (cursor.moveToNext()) {
                int uIdx = cursor.getColumnIndex(COL_USERNAME);
                int sIdx = cursor.getColumnIndex(COL_SCORE);
                if (uIdx != -1 && sIdx != -1) {
                    scores.put(cursor.getString(uIdx), cursor.getInt(sIdx));
                }
            }
            cursor.close();
        }
        return scores;
    }

    public static byte[] bitmapToByteArray(Bitmap bitmap) {
        if (bitmap == null) return null;
        ByteArrayOutputStream stream = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.PNG, 100, stream);
        return stream.toByteArray();
    }

    public static Bitmap byteArrayToBitmap(byte[] imageBytes) {
        if (imageBytes == null || imageBytes.length == 0) return null;
        return BitmapFactory.decodeByteArray(imageBytes, 0, imageBytes.length);
    }

    public boolean insertMediaBlob(String nama, byte[] gambarBlob, byte[] audioBlob) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put(COL_BLOB_NAMA, nama);
        cv.put(COL_BLOB_GAMBAR, gambarBlob);
        cv.put(COL_BLOB_AUDIO, audioBlob);
        long result = db.insert(TABLE_MEDIA_BLOB, null, cv);
        return result != -1;
    }

    public byte[] getGambarBlob(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_MEDIA_BLOB, new String[]{COL_BLOB_GAMBAR},
                COL_BLOB_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idx = cursor.getColumnIndex(COL_BLOB_GAMBAR);
                if (idx != -1) {
                    byte[] bytes = cursor.getBlob(idx);
                    cursor.close();
                    return bytes;
                }
            }
            cursor.close();
        }
        return null;
    }

    public byte[] getAudioBlob(int id) {
        SQLiteDatabase db = getReadableDatabase();
        Cursor cursor = db.query(TABLE_MEDIA_BLOB, new String[]{COL_BLOB_AUDIO},
                COL_BLOB_ID + "=?", new String[]{String.valueOf(id)}, null, null, null);
        if (cursor != null) {
            if (cursor.moveToFirst()) {
                int idx = cursor.getColumnIndex(COL_BLOB_AUDIO);
                if (idx != -1) {
                    byte[] bytes = cursor.getBlob(idx);
                    cursor.close();
                    return bytes;
                }
            }
            cursor.close();
        }
        return null;
    }
}

