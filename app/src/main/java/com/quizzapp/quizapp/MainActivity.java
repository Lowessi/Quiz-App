package com.quizzapp.quizapp;

import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;
import android.app.AlertDialog;
import android.widget.EditText;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    TextView txtQuestion, txtTimer;
    Button btn1, btn2, btn3, btn4;

    ArrayList<Question> questions;
    int index = 0;
    int score = 0;

    CountDownTimer timer;
    long timeLeft = 15000;

    String subject, difficulty;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        txtQuestion = findViewById(R.id.txtQuestion);
        txtTimer = findViewById(R.id.txtTimer);
        btn1 = findViewById(R.id.btnOption1);
        btn2 = findViewById(R.id.btnOption2);
        btn3 = findViewById(R.id.btnOption3);
        btn4 = findViewById(R.id.btnOption4);

        subject = getIntent().getStringExtra("subject");
        difficulty = getIntent().getStringExtra("difficulty");

        // Load questions
        DBHelper db = new DBHelper(this);
        questions = db.getQuestions(subject, difficulty);
        db.close();

        if (questions.isEmpty()) {
            txtQuestion.setText("No questions available for this category!");
            disableButtons();
            return;
        }

        loadQuestion();

        btn1.setOnClickListener(v -> checkAnswer(1));
        btn2.setOnClickListener(v -> checkAnswer(2));
        btn3.setOnClickListener(v -> checkAnswer(3));
        btn4.setOnClickListener(v -> checkAnswer(4));
    }

    private void disableButtons() {
        btn1.setEnabled(false);
        btn2.setEnabled(false);
        btn3.setEnabled(false);
        btn4.setEnabled(false);
    }

    private void loadQuestion() {
        if (timer != null) timer.cancel();

        if (index >= questions.size()) {
            showResult();
            return;
        }

        Question q = questions.get(index);

        txtQuestion.setText(q.question);
        btn1.setText(q.opt1);
        btn2.setText(q.opt2);
        btn3.setText(q.opt3);
        btn4.setText(q.opt4);

        timeLeft = 15000;

        timer = new CountDownTimer(timeLeft, 1000) {
            @Override
            public void onTick(long ms) {
                txtTimer.setText("Time: " + (ms / 1000) + "s");
            }

            @Override
            public void onFinish() {
                index++;
                loadQuestion();
            }
        }.start();
    }

    private void checkAnswer(int selected) {
        if (timer != null) timer.cancel();

        if (selected == questions.get(index).answer)
            score++;

        index++;
        loadQuestion();
    }

    private void showResult() {
        if (timer != null) timer.cancel();

        txtQuestion.setText("Quiz Finished!\nYour Score: " + score + "/" + questions.size());
        txtTimer.setText("");
        disableButtons();

        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Enter Your Name");

        final EditText input = new EditText(this);
        input.setHint("Player Name");
        dialog.setView(input);

        dialog.setPositiveButton("Save", (d, w) -> {
            String name = input.getText().toString().trim();
            if (name.isEmpty()) name = "Anonymous";

            DBHelper db = new DBHelper(this);
            db.saveScore(name, score, subject, difficulty);
            db.close();

            startActivity(new Intent(MainActivity.this, LeaderboardActivity.class));
            finish();
        });

        dialog.setNegativeButton("Skip", (d, w) -> {
            startActivity(new Intent(MainActivity.this, LeaderboardActivity.class));
            finish();
        });

        dialog.setNeutralButton("Try Again", (d, w) -> {
            // Restart the quiz with same settings
            Intent i = new Intent(MainActivity.this, MainActivity.class);
            i.putExtra("subject", subject);
            i.putExtra("difficulty", difficulty);
            startActivity(i);
            finish();
        });

        dialog.setCancelable(false);
        dialog.show();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}