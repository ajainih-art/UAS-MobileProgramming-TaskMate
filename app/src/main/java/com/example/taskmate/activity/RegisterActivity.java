package com.example.taskmate.activity;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.example.taskmate.R;
import com.example.taskmate.api.ApiConfig;
import com.example.taskmate.helper.VolleySingleton;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;

import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class RegisterActivity extends AppCompatActivity {

    private TextInputEditText edtNama, edtEmail, edtPassword;
    private MaterialButton btnRegister;
    private TextView txtLogin;
    private ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edtNama = findViewById(R.id.edtNama);
        edtEmail = findViewById(R.id.edtEmail);
        edtPassword = findViewById(R.id.edtPassword);

        btnRegister = findViewById(R.id.btnRegister);
        txtLogin = findViewById(R.id.txtLogin);
        progressBar = findViewById(R.id.progressBar);

        txtLogin.setOnClickListener(v -> {
            startActivity(new Intent(RegisterActivity.this, LoginActivity.class));
            finish();
        });

        btnRegister.setOnClickListener(v -> registerUser());
    }

    private void registerUser() {

        String nama = edtNama.getText().toString().trim();
        String email = edtEmail.getText().toString().trim();
        String password = edtPassword.getText().toString().trim();

        if (nama.isEmpty()) {
            edtNama.setError("Nama wajib diisi");
            return;
        }

        if (email.isEmpty()) {
            edtEmail.setError("Email wajib diisi");
            return;
        }

        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            edtEmail.setError("Format email salah");
            return;
        }

        if (password.length() < 6) {
            edtPassword.setError("Password minimal 6 karakter");
            return;
        }

        progressBar.setVisibility(View.VISIBLE);

        StringRequest request = new StringRequest(
                Request.Method.POST,
                ApiConfig.BASE_URL + "auth/register.php",

                response -> {

                    progressBar.setVisibility(View.GONE);

                    try {

                        JSONObject object = new JSONObject(response);

                        Toast.makeText(
                                RegisterActivity.this,
                                object.getString("message"),
                                Toast.LENGTH_SHORT
                        ).show();

                        if (object.getBoolean("success")) {

                            startActivity(new Intent(
                                    RegisterActivity.this,
                                    LoginActivity.class));

                            finish();

                        }

                    } catch (Exception e) {

                        Toast.makeText(
                                RegisterActivity.this,
                                "Response Error",
                                Toast.LENGTH_SHORT
                        ).show();

                    }

                },

                error -> {

                    progressBar.setVisibility(View.GONE);

                    Toast.makeText(
                            RegisterActivity.this,
                            "Server tidak dapat dihubungi",
                            Toast.LENGTH_SHORT
                    ).show();

                }

        ) {

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();

                params.put("nama", nama);
                params.put("email", email);
                params.put("password", password);

                return params;
            }

        };

        VolleySingleton.getInstance(this).addToRequestQueue(request);

    }

}