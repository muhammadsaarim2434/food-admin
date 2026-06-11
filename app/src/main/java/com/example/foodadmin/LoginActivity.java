package com.example.foodadmin;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    private TextInputLayout tilEmail, tilPassword;
    private TextInputEditText etEmail, etPassword;
    private MaterialButton btnLogin;
    private ProgressBar progressLogin;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilEmail = findViewById(R.id.tilEmail);
        tilPassword = findViewById(R.id.tilPassword);
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        progressLogin = findViewById(R.id.progressLogin);
        CheckBox cbRemember = findViewById(R.id.cbRemember);
        TextView tvForgot = findViewById(R.id.tvForgot);

        btnLogin.setOnClickListener(v -> attemptLogin());

        tvForgot.setOnClickListener(v ->
                Toast.makeText(this, "Password reset link sent (demo)", Toast.LENGTH_SHORT).show());

        cbRemember.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if (isChecked) {
                Toast.makeText(this, "Login will be remembered", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void attemptLogin() {
        tilEmail.setError(null);
        tilPassword.setError(null);

        String email = etEmail.getText() != null ? etEmail.getText().toString().trim() : "";
        String password = etPassword.getText() != null ? etPassword.getText().toString().trim() : "";

        boolean valid = true;
        if (TextUtils.isEmpty(email)) {
            tilEmail.setError("Please enter your email");
            valid = false;
        }
        if (TextUtils.isEmpty(password)) {
            tilPassword.setError("Please enter your password");
            valid = false;
        } else if (password.length() < 4) {
            tilPassword.setError("Password must be at least 4 characters");
            valid = false;
        }

        if (!valid) return;

        // Simulated login (frontend only, no backend / API).
        btnLogin.setEnabled(false);
        progressLogin.setVisibility(View.VISIBLE);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {
            progressLogin.setVisibility(View.GONE);
            btnLogin.setEnabled(true);
            startActivity(new Intent(LoginActivity.this, MainActivity.class));
            finish();
        }, 900);
    }
}
