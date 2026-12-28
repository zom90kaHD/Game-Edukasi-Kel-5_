package com.example.kelompok6;

import android.content.Intent;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

import java.text.NumberFormat;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;

public class ProfileActivity extends AppCompatActivity {

    private TextView tvProfileFullName, tvProfileUsername, tvProfileStatus;
    private TextView tvStatScore, tvStatRank, tvStatBadge, tvStatStatus;
    private Button btnGoLeaderboard, btnGoBadge, btnLogout;
    private MaterialCardView btnBack, cvAvatarContainer, btnEditAvatar;
    private ImageView ivProfileAvatar, btnEditUsername;
    private View containerEditUsername;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        MusicManager.startMusic(this);

        btnBack = findViewById(R.id.btnBack);
        cvAvatarContainer = findViewById(R.id.cvAvatarContainer);
        btnEditAvatar = findViewById(R.id.btnEditAvatar);
        ivProfileAvatar = findViewById(R.id.ivProfileAvatar);
        containerEditUsername = findViewById(R.id.containerEditUsername);
        btnEditUsername = findViewById(R.id.btnEditUsername);

        tvProfileFullName = findViewById(R.id.tvProfileFullName);
        tvProfileUsername = findViewById(R.id.tvProfileUsername);
        tvProfileStatus = findViewById(R.id.tvProfileStatus);

        tvStatScore = findViewById(R.id.tvStatScore);
        tvStatRank = findViewById(R.id.tvStatRank);
        tvStatBadge = findViewById(R.id.tvStatBadge);
        tvStatStatus = findViewById(R.id.tvStatStatus);

        btnGoLeaderboard = findViewById(R.id.btnGoLeaderboard);
        btnGoBadge = findViewById(R.id.btnGoBadge);
        btnLogout = findViewById(R.id.btnLogout);

        btnBack.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });

        View.OnClickListener avatarClickListener = v -> {
            MusicManager.playClickSound(this);
            tampilkanDialogPilihAvatar();
        };

        if (cvAvatarContainer != null) cvAvatarContainer.setOnClickListener(avatarClickListener);
        if (btnEditAvatar != null) btnEditAvatar.setOnClickListener(avatarClickListener);

        View.OnClickListener editUsernameClickListener = v -> {
            MusicManager.playClickSound(this);
            tampilkanDialogEditUsername();
        };

        if (containerEditUsername != null) containerEditUsername.setOnClickListener(editUsernameClickListener);
        if (tvProfileUsername != null) tvProfileUsername.setOnClickListener(editUsernameClickListener);
        if (btnEditUsername != null) btnEditUsername.setOnClickListener(editUsernameClickListener);

        btnGoLeaderboard.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(ProfileActivity.this, LeaderboardActivity.class));
        });

        btnGoBadge.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(ProfileActivity.this, BadgeActivity.class));
        });

        btnLogout.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            UserManager.logout(this);
            Toast.makeText(this, "Berhasil logout", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(ProfileActivity.this, LoginActivity.class));
            finish();
        });

        updateProfileData();
    }

    private void tampilkanDialogPilihAvatar() {
        BottomSheetDialog dialog = new BottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_select_avatar, null);
        dialog.setContentView(dialogView);

        RecyclerView rvAvatarOptions = dialogView.findViewById(R.id.rvAvatarOptions);
        Button btnCloseAvatarDialog = dialogView.findViewById(R.id.btnCloseAvatarDialog);

        List<Integer> avatars = Arrays.asList(
                R.drawable.game_avatar_01,
                R.drawable.game_avatar_02,
                R.drawable.game_avatar_03,
                R.drawable.game_avatar_04,
                R.drawable.game_avatar_05,
                R.drawable.game_avatar_06,
                R.drawable.game_avatar_07,
                R.drawable.game_avatar_08,
                R.drawable.game_avatar_09,
                R.drawable.game_avatar_10
        );

        int currentAvatar = UserManager.getCurrentUserAvatar(this);

        AvatarAdapter adapter = new AvatarAdapter(avatars, currentAvatar, selectedResId -> {
            MusicManager.playClickSound(this);
            UserManager.setCurrentUserAvatar(this, selectedResId);
            updateProfileData();
            dialog.dismiss();
            Toast.makeText(this, "Foto avatar berhasil diperbarui!", Toast.LENGTH_SHORT).show();
        });

        rvAvatarOptions.setLayoutManager(new GridLayoutManager(this, 3));
        rvAvatarOptions.setAdapter(adapter);

        btnCloseAvatarDialog.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            dialog.dismiss();
        });

        dialog.show();
    }

    private void tampilkanDialogEditUsername() {
        if (!UserManager.isLoggedIn(this)) {
            Toast.makeText(this, "Anda harus login terlebih dahulu untuk mengubah username tag!", Toast.LENGTH_SHORT).show();
            return;
        }

        String currentUsername = UserManager.getCurrentUsername(this);

        BottomSheetDialog dialog = new BottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_edit_username, null);
        dialog.setContentView(dialogView);

        TextInputEditText etNewUsername = dialogView.findViewById(R.id.etNewUsername);
        Button btnSaveUsername = dialogView.findViewById(R.id.btnSaveUsername);
        Button btnCancelEditUsername = dialogView.findViewById(R.id.btnCancelEditUsername);

        if (etNewUsername != null) {
            etNewUsername.setText(currentUsername);
            if (currentUsername != null) {
                etNewUsername.setSelection(currentUsername.length());
            }
        }

        btnSaveUsername.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            String newUsername = etNewUsername != null && etNewUsername.getText() != null ? etNewUsername.getText().toString().trim() : "";

            if (newUsername.startsWith("@")) {
                newUsername = newUsername.substring(1).trim();
            }

            if (newUsername.isEmpty()) {
                Toast.makeText(this, "Username tidak boleh kosong!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (newUsername.length() < 3) {
                Toast.makeText(this, "Username minimal 3 karakter!", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean success = UserManager.updateUsernameTag(this, newUsername);
            if (success) {
                updateProfileData();
                dialog.dismiss();
                Toast.makeText(this, "Tag username berhasil diperbarui!", Toast.LENGTH_SHORT).show();
            } else {
                Toast.makeText(this, "Username @" + newUsername + " sudah digunakan pemain lain!", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancelEditUsername.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            dialog.dismiss();
        });

        dialog.show();
    }

    private void updateProfileData() {
        String username = UserManager.getCurrentUsername(this);
        String fullName = UserManager.getFullName(this, username);
        int score = UserManager.getCurrentScore(this);
        int badgeCount = BadgeManager.getUnlockedBadgeCount(this);

        tvProfileFullName.setText(fullName.isEmpty() ? username : fullName);
        tvProfileUsername.setText("@" + username);

        int avatarRes = UserManager.getCurrentUserAvatar(this);
        if (ivProfileAvatar != null) {
            if (avatarRes != 0 && avatarRes != R.drawable.ic_person) {
                ivProfileAvatar.setImageResource(avatarRes);
                ivProfileAvatar.setImageTintList(null);
                ivProfileAvatar.setPadding(0, 0, 0, 0);
            } else {
                ivProfileAvatar.setImageResource(R.drawable.ic_person);
                ivProfileAvatar.setImageTintList(ColorStateList.valueOf(Color.parseColor("#8B0000")));
                int paddingPx = (int) (16 * getResources().getDisplayMetrics().density);
                ivProfileAvatar.setPadding(paddingPx, paddingPx, paddingPx, paddingPx);
            }
        }

        if (UserManager.isLoggedIn(this)) {
            tvProfileStatus.setText("Status: Terhubung (User)");
            tvStatStatus.setText("User");
        } else {
            tvProfileStatus.setText("Status: Mode Tamu (Belum Login)");
            tvStatStatus.setText("Tamu");
        }

        NumberFormat formatter = NumberFormat.getInstance(new Locale("id", "ID"));
        tvStatScore.setText(formatter.format(score) + " Poin");
        tvStatBadge.setText(badgeCount + " / 3");

        int rank = 1;
        List<LeaderboardItem> items = LeaderboardManager.getInstance().getLeaderboardList(this);
        for (LeaderboardItem item : items) {
            if (item.getUsername().equalsIgnoreCase(username)) {
                rank = item.getRank();
                break;
            }
        }
        tvStatRank.setText("#" + rank);
    }

    @Override
    protected void onResume() {
        super.onResume();
        MusicManager.startMusic(this);
        updateProfileData();
    }
}
