package com.example.taskmate.activity;

import android.app.AlertDialog;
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

import java.util.Calendar;
import java.util.HashMap;
import java.util.Map;

public class EditTaskActivity extends AppCompatActivity {

    private EditText edtJudul, edtDeskripsi, edtDeadline;
    private Spinner spStatus;
    private Button btnUpdate, btnDelete;

    private String id;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_task);

        edtJudul = findViewById(R.id.edtJudul);
        edtDeskripsi = findViewById(R.id.edtDeskripsi);
        edtDeadline = findViewById(R.id.edtDeadline);
        spStatus = findViewById(R.id.spStatus);
        btnUpdate = findViewById(R.id.btnUpdate);
        btnDelete = findViewById(R.id.btnDelete);

        edtDeadline.setFocusable(false);

        edtDeadline.setOnClickListener(v -> showDatePicker());

        String[] status = {
                "Pending",
                "Progress",
                "Completed"
        };

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                status
        );

        spStatus.setAdapter(adapter);

        id = getIntent().getStringExtra("id");

        edtJudul.setText(getIntent().getStringExtra("judul"));
        edtDeskripsi.setText(getIntent().getStringExtra("deskripsi"));
        edtDeadline.setText(getIntent().getStringExtra("deadline"));

        String currentStatus = getIntent().getStringExtra("status");

        for (int i = 0; i < status.length; i++) {

            if (status[i].equals(currentStatus)) {

                spStatus.setSelection(i);
                break;

            }

        }

        btnUpdate.setOnClickListener(v -> {

            if (validateInput()) {

                updateTask();

            }

        });

        btnDelete.setOnClickListener(v -> {

            new AlertDialog.Builder(EditTaskActivity.this)
                    .setTitle("Konfirmasi")
                    .setMessage("Apakah Anda yakin ingin menghapus task ini?")
                    .setPositiveButton("Ya", (dialog, which) -> deleteTask())
                    .setNegativeButton("Batal", null)
                    .show();

        });

    }

    private void showDatePicker() {

        Calendar calendar = Calendar.getInstance();

        DatePickerDialog dialog = new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) -> {

                    month++;

                    String tanggal =
                            year + "-" +
                                    String.format("%02d", month) + "-" +
                                    String.format("%02d", dayOfMonth);

                    edtDeadline.setText(tanggal);

                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        );

        dialog.show();

    }

    private boolean validateInput() {

        if (edtJudul.getText().toString().trim().isEmpty()) {

            edtJudul.setError("Judul wajib diisi");
            return false;

        }

        if (edtDeskripsi.getText().toString().trim().isEmpty()) {

            edtDeskripsi.setError("Deskripsi wajib diisi");
            return false;

        }

        if (edtDeadline.getText().toString().trim().isEmpty()) {

            edtDeadline.setError("Deadline wajib diisi");
            return false;

        }

        return true;

    }

    private void updateTask() {

        StringRequest request = new StringRequest(

                Request.Method.POST,
                ApiConfig.UPDATE_TASK,

                response -> {

                    Toast.makeText(
                            EditTaskActivity.this,
                            "Task berhasil diperbarui",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                },

                error -> Toast.makeText(
                        EditTaskActivity.this,
                        "Gagal update data",
                        Toast.LENGTH_SHORT
                ).show()

        ) {

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();

                params.put("id", id);
                params.put("judul", edtJudul.getText().toString().trim());
                params.put("deskripsi", edtDeskripsi.getText().toString().trim());
                params.put("deadline", edtDeadline.getText().toString().trim());
                params.put("status", spStatus.getSelectedItem().toString());

                return params;

            }

        };

        VolleySingleton.getInstance(this).addToRequestQueue(request);

    }

    private void deleteTask() {

        StringRequest request = new StringRequest(

                Request.Method.POST,
                ApiConfig.DELETE_TASK,

                response -> {

                    Toast.makeText(
                            EditTaskActivity.this,
                            "Task berhasil dihapus",
                            Toast.LENGTH_SHORT
                    ).show();

                    finish();

                },

                error -> Toast.makeText(
                        EditTaskActivity.this,
                        "Gagal menghapus task",
                        Toast.LENGTH_SHORT
                ).show()

        ) {

            @Override
            protected Map<String, String> getParams() {

                Map<String, String> params = new HashMap<>();

                params.put("id", id);

                return params;

            }

        };

        VolleySingleton.getInstance(this).addToRequestQueue(request);

    }

}