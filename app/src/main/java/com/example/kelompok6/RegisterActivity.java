package com.example.kelompok6;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;
import com.google.android.material.textfield.TextInputEditText;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText etNamaLengkap, etRegUsername, etRegPassword, etKonfirmasiPassword;
    private Button btnRegister;
    private TextView tvSwitchToLogin;
    private MaterialCardView btnBack;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        MusicManager.startMusic(this);

        etNamaLengkap = findViewById(R.id.etNamaLengkap);
        etRegUsername = findViewById(R.id.etRegUsername);
        etRegPassword = findViewById(R.id.etRegPassword);
        etKonfirmasiPassword = findViewById(R.id.etKonfirmasiPassword);
        btnRegister = findViewById(R.id.btnRegister);
        tvSwitchToLogin = findViewById(R.id.tvSwitchToLogin);
        btnBack = findViewById(R.id.btnBack);

        btnBack.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            finish();
        });

        tvSwitchToLogin.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });

        btnRegister.setOnClickListener(v -> {
            MusicManager.playClickSound(this);
            prosesRegistrasi();
        });
    }

    private void prosesRegistrasi() {
        String fullName = etNamaLengkap.getText() != null ? etNamaLengkap.getText().toString().trim() : "";
        String username = etRegUsername.getText() != null ? etRegUsername.getText().toString().trim() : "";
        String password = etRegPassword.getText() != null ? etRegPassword.getText().toString().trim() : "";
        String confirmPassword = etKonfirmasiPassword.getText() != null ? etKonfirmasiPassword.getText().toString().trim() : "";

        if (fullName.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            Toast.makeText(this, "Semua field harus diisi!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (username.length() < 3) {
            Toast.makeText(this, "Username minimal 3 karakter!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (password.length() < 4) {
            Toast.makeText(this, "Password minimal 4 karakter!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!password.equals(confirmPassword)) {
            Toast.makeText(this, "Password dan konfirmasi password tidak cocok!", Toast.LENGTH_SHORT).show();
            return;
        }

        if (UserManager.isUsernameTaken(this, username)) {
            Toast.makeText(this, "Username '" + username + "' sudah terdaftar!", Toast.LENGTH_SHORT).show();
            return;
        }

        boolean success = UserManager.registerUser(this, username, password, fullName);
        if (success) {
            Toast.makeText(this, "Registrasi berhasil! Selamat datang, " + fullName, Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Gagal melakukan registrasi!", Toast.LENGTH_SHORT).show();
        }
    }
}
