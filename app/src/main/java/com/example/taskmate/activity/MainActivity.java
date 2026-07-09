package com.example.taskmate.activity;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonObjectRequest;
import com.example.taskmate.R;
import com.example.taskmate.adapter.TaskAdapter;
import com.example.taskmate.api.ApiConfig;
import com.example.taskmate.helper.VolleySingleton;
import com.example.taskmate.model.Task;
import com.example.taskmate.session.SessionManager;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAddTask;
    private ImageButton btnProfile;
    private TextView txtWelcome;

    private ArrayList<Task> taskList;
    private TaskAdapter adapter;
    private SessionManager session;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerTask);
        fabAddTask = findViewById(R.id.fabAddTask);
        txtWelcome = findViewById(R.id.txtWelcome);
        btnProfile = findViewById(R.id.btnProfile);

        session = new SessionManager(this);

        // Jika belum login, kembali ke Login
        if (!session.isLogin()) {
            startActivity(new Intent(MainActivity.this, LoginActivity.class));
            finish();
            return;
        }

        txtWelcome.setText("Selamat Datang, " + session.getNama());

        taskList = new ArrayList<>();
        adapter = new TaskAdapter(this, taskList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Tombol Tambah Task
        fabAddTask.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, AddTaskActivity.class);
            startActivity(intent);

        });

        // Tombol Profile
        btnProfile.setOnClickListener(v -> {

            Intent intent = new Intent(MainActivity.this, ProfileActivity.class);
            startActivity(intent);

        });

    }

    @Override
    protected void onResume() {
        super.onResume();
        loadTask();
    }

    private void loadTask() {

        taskList.clear();

        String url = ApiConfig.GET_TASK + "?user_id=" + session.getId();

        JsonObjectRequest request = new JsonObjectRequest(
                Request.Method.GET,
                url,
                null,

                response -> {

                    try {

                        JSONArray array = response.getJSONArray("tasks");

                        for (int i = 0; i < array.length(); i++) {

                            JSONObject obj = array.getJSONObject(i);

                            Task task = new Task(
                                    obj.getString("id"),
                                    obj.getString("user_id"),
                                    obj.getString("judul"),
                                    obj.getString("deskripsi"),
                                    obj.getString("deadline"),
                                    obj.getString("status")
                            );

                            taskList.add(task);

                        }

                        adapter.notifyDataSetChanged();

                    } catch (Exception e) {

                        e.printStackTrace();

                    }

                },

                error -> error.printStackTrace()

        );

        VolleySingleton.getInstance(this).addToRequestQueue(request);

    }

}