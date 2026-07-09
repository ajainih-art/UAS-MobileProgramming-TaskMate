package com.example.taskmate.activity;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.example.taskmate.R;
import com.example.taskmate.api.ApiConfig;
import com.example.taskmate.helper.VolleySingleton;
import com.example.taskmate.session.SessionManager;

import org.json.JSONObject;

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class AddTaskActivity extends AppCompatActivity {

    private EditText edtJudul, edtDeskripsi, edtDeadline;
    private Spinner spStatus;
    private Button btnSimpan;

    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_task);

        edtJudul = findViewById(R.id.edtJudul);
        edtDeskripsi = findViewById(R.id.edtDeskripsi);
        edtDeadline = findViewById(R.id.edtDeadline);
        spStatus = findViewById(R.id.spStatus);
        btnSimpan = findViewById(R.id.btnSimpan);

        session = new SessionManager(this);

        String[] status = {"Pending", "Progress", "Completed"};

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                status
        );

        spStatus.setAdapter(adapter);

        edtDeadline.setFocusable(false);
        edtDeadline.setOnClickListener(v -> showDatePicker());

        btnSimpan.setOnClickListener(v -> simpanTask());
    }

    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, day) -> {

                    month++;

                    String tanggal = year + "-"
                            + String.format("%02d", month) + "-"
                            + String.format("%02d", day);

                    edtDeadline.setText(tanggal);

                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();
    }

    private void simpanTask() {

        String userId = session.getId();

        if (userId == null || userId.isEmpty()) {
            Toast.makeText(this,
                    "Session login tidak ditemukan. Silakan login kembali.",
                    Toast.LENGTH_LONG).show();
            return;
        }

        String judul = edtJudul.getText().toString().trim();
        String deskripsi = edtDeskripsi.getText().toString().trim();
        String deadline = edtDeadline.getText().toString().trim();
        String status = spStatus.getSelectedItem().toString();

        if (judul.isEmpty()) {
            edtJudul.setError("Judul wajib diisi");
            return;
        }

        if (deskripsi.isEmpty()) {
            edtDeskripsi.setError("Deskripsi wajib diisi");
            return;
        }

        if (deadline.isEmpty()) {
            edtDeadline.setError("Deadline wajib diisi");
            return;
        }

        StringRequest request = new StringRequest(

                Request.Method.POST,
                ApiConfig.ADD_TASK,

                response -> {

                    try {

                        JSONObject object = new JSONObject(response);

                        Toast.makeText(
                                AddTaskActivity.this,
                                object.getString("message"),
                                Toast.LENGTH_LONG
                        ).show();

                        if (object.getBoolean("success")) {

                            setResult(RESULT_OK);
                            finish();

                        }

                    } catch (Exception e) {

                        Toast.makeText(
                                AddTaskActivity.this,
                                response,
                                Toast.LENGTH_LONG
                        ).show();

                    }

                },

                error -> {

                    if (error.networkResponse != null) {

                        Toast.makeText(
                                AddTaskActivity.this,
                                "HTTP " + error.networkResponse.statusCode,
                                Toast.LENGTH_LONG
                        ).show();

                    } else {

                        Toast.makeText(
                                AddTaskActivity.this,
                                error.toString(),
                                Toast.LENGTH_LONG
                        ).show();

                    }

                }

        ) {

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();

                params.put("user_id", userId);
                params.put("judul", judul);
                params.put("deskripsi", deskripsi);
                params.put("deadline", deadline);
                params.put("status", status);

                return params;
            }

        };

        VolleySingleton.getInstance(this).addToRequestQueue(request);
    }
}