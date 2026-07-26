package com.example.anyaworld;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Chapter1Activity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_chapter1);

        Button home = findViewById(R.id.homeBtn);
        Button nextbtn = findViewById(R.id.nextBtn);


        home.setOnClickListener(v -> {
            Intent intent = new Intent(Chapter1Activity.this, HomeActivity.class);
            startActivity(intent);
            finish();
        });

        nextbtn.setOnClickListener(v -> {
            Intent intent = new Intent(Chapter1Activity.this, Chapter2Activity.class);
            startActivity(intent);
        });

    }
}