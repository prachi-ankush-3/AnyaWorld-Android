package com.example.anyaworld;

import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Intent;
import android.widget.Button;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;

import androidx.appcompat.app.AppCompatActivity;

public class HomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);
        Button read1 = findViewById(R.id.readBtn1);
        Button read2=findViewById(R.id.readBtn2);
        Button read3=findViewById(R.id.readBtn3);
        Button read4=findViewById(R.id.readBtn4);

        read1.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    Chapter1Activity.class);

            startActivity(intent);

        });
        read2.setOnClickListener(v -> {

            Intent intent = new Intent(HomeActivity.this,
                    Chapter2Activity.class);

            startActivity(intent);

        });
        read3.setOnClickListener(v ->{
            Intent intent=new Intent(HomeActivity.this,Chapter3Activity.class);
            startActivity(intent);
        });


        // Floating Animation for Cards
        startFloating(findViewById(R.id.card1), 0);
        startFloating(findViewById(R.id.card2), 400);
        startFloating(findViewById(R.id.card3), 800);
        startFloating(findViewById(R.id.card4), 1200);
        // startFloating(findViewById(R.id.card5), 1600);
    }

    private void startFloating(View card, long delay) {

        ObjectAnimator animator = ObjectAnimator.ofFloat(
                card,
                "translationY",
                0f,
                -70f      // Card moves up by 40px
        );

        animator.setDuration(2000); // 2 sec up, 2 sec down
        animator.setStartDelay(delay);
        animator.setInterpolator(new AccelerateDecelerateInterpolator());

        animator.setRepeatMode(ValueAnimator.REVERSE);
        animator.setRepeatCount(ValueAnimator.INFINITE);

        animator.start();
    }
}