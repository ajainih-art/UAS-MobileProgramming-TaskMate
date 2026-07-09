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
    import com.example.taskmate.session.SessionManager;
    import com.google.android.material.button.MaterialButton;
    import com.google.android.material.textfield.TextInputEditText;

    import org.json.JSONException;
    import org.json.JSONObject;

    import java.util.HashMap;
    import java.util.Map;

    public class LoginActivity extends AppCompatActivity {

        private TextInputEditText edtEmail, edtPassword;
        private MaterialButton btnLogin;
        private TextView txtRegister;
        private ProgressBar progressBar;
        private SessionManager sessionManager;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_login);

            edtEmail = findViewById(R.id.edtEmail);
            edtPassword = findViewById(R.id.edtPassword);
            btnLogin = findViewById(R.id.btnLogin);
            txtRegister = findViewById(R.id.txtRegister);
            progressBar = findViewById(R.id.progressBar);

            sessionManager = new SessionManager(this);

            // Jika sudah login langsung ke MainActivity
            if (sessionManager.isLogin()) {
                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                finish();
            }

            // Tombol Login
            btnLogin.setOnClickListener(v -> loginUser());

            // Pindah ke Register
            txtRegister.setOnClickListener(v -> {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            });
        }

        private void loginUser() {

            String email = edtEmail.getText().toString().trim();
            String password = edtPassword.getText().toString().trim();

            // Validasi Email
            if (email.isEmpty()) {
                edtEmail.setError("Email wajib diisi");
                edtEmail.requestFocus();
                return;
            }

            if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
                edtEmail.setError("Format email tidak valid");
                edtEmail.requestFocus();
                return;
            }

            // Validasi Password
            if (password.isEmpty()) {
                edtPassword.setError("Password wajib diisi");
                edtPassword.requestFocus();
                return;
            }

            progressBar.setVisibility(View.VISIBLE);

            StringRequest request = new StringRequest(
                    Request.Method.POST,
                    ApiConfig.BASE_URL + "auth/login.php",

                    response -> {

                        progressBar.setVisibility(View.GONE);

                        try {

                            JSONObject object = new JSONObject(response);

                            if (object.getBoolean("success")) {

                                JSONObject user = object.getJSONObject("user");

                                sessionManager.createSession(
                                        user.getString("id"),
                                        user.getString("nama"),
                                        user.getString("email")
                                );

                                Toast.makeText(LoginActivity.this,
                                        "Login Berhasil",
                                        Toast.LENGTH_SHORT).show();

                                startActivity(new Intent(LoginActivity.this, MainActivity.class));
                                finish();

                            } else {

                                Toast.makeText(LoginActivity.this,
                                        object.getString("message"),
                                        Toast.LENGTH_SHORT).show();

                            }

                        } catch (JSONException e) {

                            e.printStackTrace();

                            Toast.makeText(LoginActivity.this,
                                    "Response tidak valid",
                                    Toast.LENGTH_SHORT).show();

                        }

                    },

                    error -> {

                        progressBar.setVisibility(View.GONE);

                        Toast.makeText(LoginActivity.this,
                                "Tidak dapat terhubung ke server",
                                Toast.LENGTH_SHORT).show();

                    }

            ) {

                @Override
                protected Map<String, String> getParams() {

                    Map<String, String> params = new HashMap<>();

                    params.put("email", email);
                    params.put("password", password);

                    return params;
                }
            };

            VolleySingleton.getInstance(this).addToRequestQueue(request);
        }
    }