package com.example.jh;

public class Question {
    private String question;
    private String[] answers;

    private boolean correct;

    private boolean isCorrect;

    public Question(String question, boolean correct, String answer1, String answer2, String answer3, String answer4 ) {
        this.question = question;
        this.correct = correct;
        answers = new String[] {
                answer1,
                answer2,
                answer3,
                answer4
        };
        this.isCorrect = false;
    }
}
