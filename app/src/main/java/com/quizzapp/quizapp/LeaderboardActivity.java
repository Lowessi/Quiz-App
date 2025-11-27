package com.quizzapp.quizapp;

import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import java.util.ArrayList;

public class LeaderboardActivity extends AppCompatActivity {

    ListView listScores;
    Button btnBackToMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_leaderboard);

        listScores = findViewById(R.id.listScores);
        btnBackToMenu = findViewById(R.id.btnBackToMenu);

        loadLeaderboard();

        // Back to menu button
        btnBackToMenu.setOnClickListener(v -> {
            startActivity(new Intent(LeaderboardActivity.this, StartActivity.class));
            finish();
        });
    }

    private void loadLeaderboard() {
        ArrayList<String> scores;

        // Get scores from database
        DBHelper db = new DBHelper(this);
        scores = db.getTopScores();
        db.close();

        if (scores.isEmpty()) {
            // If no scores, add a message
            scores.add("No scores yet. Play a quiz to add your score!");
            Toast.makeText(this, "No scores found. Play a quiz first!", Toast.LENGTH_SHORT).show();
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                scores
        );

        listScores.setAdapter(adapter);
    }
}