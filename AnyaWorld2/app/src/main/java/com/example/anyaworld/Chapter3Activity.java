package com.example.anyaworld;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class Chapter3Activity extends AppCompatActivity {

    Button previousBtn, homeBtn, nextBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_chapter3);

        previousBtn = findViewById(R.id.previousBtn);
        homeBtn = findViewById(R.id.homeBtn);
        nextBtn = findViewById(R.id.nextBtn);

        // Previous -> Chapter 2
        previousBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Chapter3Activity.this, Chapter2Activity.class);
                startActivity(intent);
            }
        });

        // Home -> Home Page
        homeBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Chapter3Activity.this, HomeActivity.class);
                startActivity(intent);
            }
        });

        // Next -> Chapter 4
        nextBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Chapter3Activity.this, Chapter4Activity.class);
                startActivity(intent);
            }
        });

    }
}