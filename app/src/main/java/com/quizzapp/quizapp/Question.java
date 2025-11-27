package com.quizzapp.quizapp;

public class Question {
    String question, opt1, opt2, opt3, opt4, subject, difficulty;
    int answer;

    public Question(String question, String opt1, String opt2, String opt3, String opt4,
                    int answer, String subject, String difficulty) {

        this.question = question;
        this.opt1 = opt1;
        this.opt2 = opt2;
        this.opt3 = opt3;
        this.opt4 = opt4;
        this.answer = answer;
        this.subject = subject;
        this.difficulty = difficulty;
    }
}
