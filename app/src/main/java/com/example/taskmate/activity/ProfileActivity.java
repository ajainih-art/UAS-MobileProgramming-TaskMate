package com.example.taskmate.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskmate.R;
import com.example.taskmate.session.SessionManager;

public class ProfileActivity extends AppCompatActivity {

    private TextView txtNama, txtEmail;
    private Button btnLogout;

    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        txtNama = findViewById(R.id.txtNama);
        txtEmail = findViewById(R.id.txtEmail);
        btnLogout = findViewById(R.id.btnLogout);

        sessionManager = new SessionManager(this);

        // Menampilkan data user
        txtNama.setText(sessionManager.getNama());
        txtEmail.setText(sessionManager.getEmail());

        // Logout
        btnLogout.setOnClickListener(v -> {

            sessionManager.logout();

            Intent intent = new Intent(ProfileActivity.this, LoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);

            finish();

        });

    }

    @Override
    public void onBackPressed() {
        super.onBackPressed();
        finish();
    }
}