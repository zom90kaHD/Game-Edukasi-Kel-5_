package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class LoginActivity extends AppCompatActivity {

    private TextInputEditText etUsername, etPassword;
    private Button btnLogin, btnLogout;
    private TextView tvCurrentStatus, tvSwitchToRegister, tvForgotPassword;
    private MaterialCardView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        MusicManager.startMusic(this);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnLogout = findViewById(R.id.btnLogout);
        tvCurrentStatus = findViewById(R.id.tvCurrentStatus);
        tvSwitchToRegister = findViewById(R.id.tvSwitchToRegister);
        tvForgotPassword = findViewById(R.id.tvForgotPassword);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });

        btnLogin.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            prosesLogin();
        });

        btnLogout.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            UserManager.logout(this);
            updateUI();
            Toast.makeText(this, "Berhasil logout", Toast.LENGTH_SHORT).show();
        });

        tvSwitchToRegister.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            finish();
        });

        if (tvForgotPassword != null) {
            tvForgotPassword.setOnClickListener(v -> {
                MusicManager.playClickSound(this);
                tampilkanDialogLupaPassword();
            });
        }

        updateUI();
    }

    private void prosesLogin() {
        String username = etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        if (username.isEmpty()) {
            Toast.makeText(this, "Username tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.isEmpty()) {
            Toast.makeText(this, "Password tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!UserManager.isUsernameTaken(this, username)) {
            Toast.makeText(this, "Akun belum terdaftar! Silakan registrasi terlebih dahulu.", Toast.LENGTH_LONG).show();
            return;
        }

        boolean success = UserManager.verifyLogin(this, username, password);
        if (success) {
            Toast.makeText(this, "Selamat datang kembali, " + username + "!", Toast.LENGTH_SHORT).show();
            updateUI();
            finish();
        } else {
            Toast.makeText(this, "Password salah! Silakan coba lagi.", Toast.LENGTH_SHORT).show();
        }
    }

    private void updateUI() {
        boolean loggedIn = UserManager.isLoggedIn(this);
        String currentUsername = UserManager.getCurrentUsername(this);
        int currentScore = UserManager.getCurrentScore(this);

        if (loggedIn) {
            tvCurrentStatus.setText("Status: Terhubung sebagai (" + currentUsername + ") - Skor: " + currentScore);
            etUsername.setText(currentUsername);
            btnLogout.setVisibility(View.VISIBLE);
        } else {
            tvCurrentStatus.setText("Status: Belum Login (Tamu)");
            etUsername.setText("");
            etPassword.setText("");
            btnLogout.setVisibility(View.GONE);
        }
    }

    private void tampilkanDialogLupaPassword() {
        BottomSheetDialog dialog = new BottomSheetDialog(this, R.style.BottomSheetDialogTheme);
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_forgot_password, null);
        dialog.setContentView(dialogView);

        TextInputEditText etResetUsername = dialogView.findViewById(R.id.etResetUsername);
        TextInputEditText etResetNewPassword = dialogView.findViewById(R.id.etResetNewPassword);
        TextInputEditText etResetConfirmPassword = dialogView.findViewById(R.id.etResetConfirmPassword);

        Button btnSubmitReset = dialogView.findViewById(R.id.btnSubmitReset);
        Button btnCancelReset = dialogView.findViewById(R.id.btnCancelReset);

        String prefillUser = etUsername != null && etUsername.getText() != null ? etUsername.getText().toString().trim() : "";
        if (etResetUsername != null) {
            etResetUsername.setText(prefillUser);
        }

        btnSubmitReset.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            String u = etResetUsername != null && etResetUsername.getText() != null ? etResetUsername.getText().toString().trim() : "";
            String p = etResetNewPassword != null && etResetNewPassword.getText() != null ? etResetNewPassword.getText().toString().trim() : "";
            String cp = etResetConfirmPassword != null && etResetConfirmPassword.getText() != null ? etResetConfirmPassword.getText().toString().trim() : "";

            if (u.isEmpty() || p.isEmpty() || cp.isEmpty()) {
                Toast.makeText(this, "Semua kolom reset password harus diisi!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!UserManager.isUsernameTaken(this, u)) {
                Toast.makeText(this, "Username '" + u + "' tidak ditemukan!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (p.length() < 4) {
                Toast.makeText(this, "Password minimal 4 karakter!", Toast.LENGTH_SHORT).show();
                return;
            }

            if (!p.equals(cp)) {
                Toast.makeText(this, "Password dan konfirmasi password tidak cocok!", Toast.LENGTH_SHORT).show();
                return;
            }

            boolean ok = UserManager.resetPassword(this, u, p);
            if (ok) {
                Toast.makeText(this, "Password berhasil diperbarui! Silakan login kembali.", Toast.LENGTH_LONG).show();
                if (etUsername != null) etUsername.setText(u);
                if (etPassword != null) etPassword.setText("");
                dialog.dismiss();
            } else {
                Toast.makeText(this, "Gagal mereset password!", Toast.LENGTH_SHORT).show();
            }
        });

        btnCancelReset.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            dialog.dismiss();
        });

        dialog.show();
    }
}
