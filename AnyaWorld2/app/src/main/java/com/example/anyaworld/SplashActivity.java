package com.example.anyaworld;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.widget.ProgressBar;

import androidx.appcompat.app.AppCompatActivity;

public class SplashActivity extends AppCompatActivity {

    ProgressBar progressBar;

    int progress = 0;

    Handler handler = new Handler();

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_splash);

        progressBar = findViewById(R.id.progressBar);

        handler.postDelayed(new Runnable() {
            @Override
            public void run() {

                progress += 2;

                progressBar.setProgress(progress);

                if(progress < 100){

                    handler.postDelayed(this,100);

                }
                else{

                    Intent intent = new Intent(SplashActivity.this, HomeActivity.class);

                    startActivity(intent);

                    finish();

                }

            }
        },100);

    }

}