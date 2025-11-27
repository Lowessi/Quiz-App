package com.quizzapp.quizapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

public class StartActivity extends AppCompatActivity {

    Spinner spSubject, spDifficulty;
    Button btnStart, btnViewLeaderboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_start);

        spSubject = findViewById(R.id.spSubject);
        spDifficulty = findViewById(R.id.spDifficulty);
        btnStart = findViewById(R.id.btnStart);
        btnViewLeaderboard = findViewById(R.id.btnViewLeaderboard);

        // Subjects
        spSubject.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"English", "Science", "Math"}
        ));

        // Difficulty
        spDifficulty.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Easy", "Intermediate", "Advanced"}
        ));

        btnStart.setOnClickListener(v -> {
            Intent i = new Intent(StartActivity.this, MainActivity.class);
            i.putExtra("subject", spSubject.getSelectedItem().toString());
            i.putExtra("difficulty", spDifficulty.getSelectedItem().toString());
            startActivity(i);
        });

        btnViewLeaderboard.setOnClickListener(v -> {
            Intent i = new Intent(StartActivity.this, LeaderboardActivity.class);
            startActivity(i);
        });
    }
}