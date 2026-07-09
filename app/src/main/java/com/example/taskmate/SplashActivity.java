package com.example.taskmate.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;

import androidx.appcompat.app.AppCompatActivity;

import com.example.taskmate.R;
import com.example.taskmate.session.SessionManager;

public class SplashActivity extends AppCompatActivity {

    SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        sessionManager = new SessionManager(this);

        new Handler().postDelayed(() -> {

            if(sessionManager.isLogin()){

                startActivity(new Intent(SplashActivity.this, MainActivity.class));

            }else{

                startActivity(new Intent(SplashActivity.this, LoginActivity.class));

            }

            finish();

        },2000);

    }

}