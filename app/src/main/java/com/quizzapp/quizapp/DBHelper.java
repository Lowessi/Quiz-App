package com.quizzapp.quizapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DBHelper extends SQLiteOpenHelper {

    private static final String DB_NAME = "QuizDB";
    private static final int DB_VERSION = 2; // Changed from 1 to 2

    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create questions table
        db.execSQL("CREATE TABLE questions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "question TEXT, " +
                "opt1 TEXT, " +
                "opt2 TEXT, " +
                "opt3 TEXT, " +
                "opt4 TEXT, " +
                "answer INTEGER, " +
                "subject TEXT, " +
                "difficulty TEXT)");

        // Create scores table
        db.execSQL("CREATE TABLE scores (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT, " +
                "score INTEGER, " +
                "subject TEXT, " +
                "difficulty TEXT, " +
                "timestamp DATETIME DEFAULT CURRENT_TIMESTAMP)");

        // Insert sample questions
        insertSampleQuestions(db);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS questions");
        db.execSQL("DROP TABLE IF EXISTS scores");
        onCreate(db);
    }

    private void insertSampleQuestions(SQLiteDatabase db) {
        // English - Easy
        insertQuestion(db, "What is a synonym for 'happy'?", "Sad", "Joyful", "Angry", "Tired", 2, "English", "Easy");
        insertQuestion(db, "Which word is a noun?", "Run", "Beautiful", "Dog", "Quickly", 3, "English", "Easy");
        insertQuestion(db, "What is the past tense of 'go'?", "Goes", "Gone", "Went", "Going", 3, "English", "Easy");
        insertQuestion(db, "How many vowels are in the English alphabet?", "3", "4", "5", "6", 3, "English", "Easy");
        insertQuestion(db, "What punctuation mark ends a question?", "Period", "Comma", "Question mark", "Exclamation", 3, "English", "Easy");

        // English - Intermediate
        insertQuestion(db, "What is an antonym for 'brave'?", "Courageous", "Cowardly", "Bold", "Fearless", 2, "English", "Intermediate");
        insertQuestion(db, "Identify the adjective: 'The quick brown fox'", "The", "Quick", "Brown", "Both B & C", 4, "English", "Intermediate");
        insertQuestion(db, "What is a metaphor?", "Direct comparison", "Exaggeration", "Sound imitation", "Implied comparison", 4, "English", "Intermediate");

        // English - Advanced
        insertQuestion(db, "What literary device uses 'like' or 'as'?", "Metaphor", "Simile", "Personification", "Hyperbole", 2, "English", "Advanced");
        insertQuestion(db, "Identify the gerund: 'Swimming is fun'", "Swimming", "Is", "Fun", "None", 1, "English", "Advanced");

        // Math - Easy
        insertQuestion(db, "What is 5 + 3?", "6", "7", "8", "9", 3, "Math", "Easy");
        insertQuestion(db, "What is 10 - 4?", "5", "6", "7", "8", 2, "Math", "Easy");
        insertQuestion(db, "What is 3 × 4?", "7", "12", "15", "16", 2, "Math", "Easy");
        insertQuestion(db, "What is 20 ÷ 5?", "3", "4", "5", "6", 2, "Math", "Easy");
        insertQuestion(db, "What is 7 + 8?", "14", "15", "16", "17", 2, "Math", "Easy");

        // Math - Intermediate
        insertQuestion(db, "What is 15% of 200?", "25", "30", "35", "40", 2, "Math", "Intermediate");
        insertQuestion(db, "Solve: 3x = 15", "x=3", "x=5", "x=6", "x=12", 2, "Math", "Intermediate");
        insertQuestion(db, "What is the square root of 64?", "6", "7", "8", "9", 3, "Math", "Intermediate");

        // Math - Advanced
        insertQuestion(db, "What is the value of π (rounded)?", "3.12", "3.14", "3.16", "3.18", 2, "Math", "Advanced");
        insertQuestion(db, "Solve: 2x + 5 = 13", "x=3", "x=4", "x=5", "x=6", 2, "Math", "Advanced");

        // Science - Easy
        insertQuestion(db, "What planet do we live on?", "Mars", "Venus", "Earth", "Jupiter", 3, "Science", "Easy");
        insertQuestion(db, "How many legs does a spider have?", "6", "8", "10", "12", 2, "Science", "Easy");
        insertQuestion(db, "What do plants need to grow?", "Water", "Sunlight", "Soil", "All of above", 4, "Science", "Easy");
        insertQuestion(db, "What color is the sky on a clear day?", "Red", "Blue", "Green", "Yellow", 2, "Science", "Easy");
        insertQuestion(db, "What is the largest ocean on Earth?", "Atlantic", "Indian", "Pacific", "Arctic", 3, "Science", "Easy");

        // Science - Intermediate
        insertQuestion(db, "What is the chemical symbol for water?", "H2O", "O2", "CO2", "H2", 1, "Science", "Intermediate");
        insertQuestion(db, "What organ pumps blood through the body?", "Lungs", "Brain", "Heart", "Liver", 3, "Science", "Intermediate");
        insertQuestion(db, "What is the speed of light approximately?", "300,000 km/s", "150,000 km/s", "450,000 km/s", "600,000 km/s", 1, "Science", "Intermediate");

        // Science - Advanced
        insertQuestion(db, "What is the powerhouse of the cell?", "Nucleus", "Mitochondria", "Ribosome", "Chloroplast", 2, "Science", "Advanced");
        insertQuestion(db, "What is the atomic number of Carbon?", "4", "6", "8", "12", 2, "Science", "Advanced");
    }

    private void insertQuestion(SQLiteDatabase db, String question, String opt1, String opt2,
                                String opt3, String opt4, int answer, String subject, String difficulty) {
        ContentValues cv = new ContentValues();
        cv.put("question", question);
        cv.put("opt1", opt1);
        cv.put("opt2", opt2);
        cv.put("opt3", opt3);
        cv.put("opt4", opt4);
        cv.put("answer", answer);
        cv.put("subject", subject);
        cv.put("difficulty", difficulty);
        db.insert("questions", null, cv);
    }

    public ArrayList<Question> getQuestions(String subject, String difficulty) {
        ArrayList<Question> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.query("questions",
                null,
                "subject = ? AND difficulty = ?",
                new String[]{subject, difficulty},
                null, null, "RANDOM()", "10");

        if (cursor.moveToFirst()) {
            do {
                list.add(new Question(
                        cursor.getString(cursor.getColumnIndexOrThrow("question")),
                        cursor.getString(cursor.getColumnIndexOrThrow("opt1")),
                        cursor.getString(cursor.getColumnIndexOrThrow("opt2")),
                        cursor.getString(cursor.getColumnIndexOrThrow("opt3")),
                        cursor.getString(cursor.getColumnIndexOrThrow("opt4")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("answer")),
                        cursor.getString(cursor.getColumnIndexOrThrow("subject")),
                        cursor.getString(cursor.getColumnIndexOrThrow("difficulty"))
                ));
            } while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public void saveScore(String name, int score, String subject, String difficulty) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", name);
        cv.put("score", score);
        cv.put("subject", subject);
        cv.put("difficulty", difficulty);
        db.insert("scores", null, cv);
    }

    public ArrayList<String> getTopScores() {
        ArrayList<String> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        try {
            Cursor cursor = db.query("scores",
                    new String[]{"name", "score", "subject", "difficulty"},
                    null, null, null, null,
                    "score DESC, timestamp DESC", "20");

            if (cursor.moveToFirst()) {
                do {
                    String name = cursor.getString(0);
                    int score = cursor.getInt(1);
                    String subject = cursor.getString(2);
                    String difficulty = cursor.getString(3);
                    list.add(name + " - " + score + " pts (" + subject + " - " + difficulty + ")");
                } while (cursor.moveToNext());
            }
            cursor.close();
        } catch (Exception e) {
            e.printStackTrace();
            list.add("Error loading scores: " + e.getMessage());
        }

        return list;
    }

    @Override
    public void close() {
        super.close();
    }
}