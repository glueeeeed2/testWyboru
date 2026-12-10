package com.example.jh;

public class Question {
    private String question;
    private String[] answers;

    private int correct;

    private boolean isCorrect;

    public Question(String question, int correct, String answer1, String answer2, String answer3, String answer4 ) {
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

    public String[] getAnswers() {
        return answers;
    }

    public boolean isCorrect() {
        return isCorrect;
    }

    public String getQuestion() {
        return question;
    }

    public boolean checkAnswer(int answer) {
        if (answer == correct) {
            isCorrect = true;
            return true;
        }

        return false;
    }


}
