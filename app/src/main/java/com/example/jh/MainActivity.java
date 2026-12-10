package com.example.jh;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    int currentQuestion = 0;
    private ArrayList<Question> questions;
    private RadioGroup radioGroup;

    private RadioButton button1, button2, button3, button4;

    private RadioButton[] radioButtons;

    private TextView textView;
    private TextView scoreTextView;

    private Button checkButton;
    private Button checkButton2;


    boolean checkAnswer() {
        for (int i = 0; i < radioButtons.length; i++) {
            if (radioButtons[i].isChecked()) {
                questions.get(currentQuestion).setChoosedAnswer(i);
                return questions.get(currentQuestion).checkAnswer(i);
            }
        }
        return false;
    }

    int countCorrectAnswers() {
        int correct = 0;
        for (Question question : questions) {
            if (question.isCorrect()) {
                correct++;
            }
        }
        return correct;
    }


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        radioGroup = findViewById(R.id.radioGroup);
        button1 = findViewById(R.id.radioButton1);
        button2 = findViewById(R.id.radioButton2);
        button3 = findViewById(R.id.radioButton3);
        button4 = findViewById(R.id.radioButton4);
        textView = findViewById(R.id.questionTextView);
        scoreTextView = findViewById(R.id.scoreTextView);


        radioButtons =  new RadioButton[]{
                button1, button2, button3, button4
        };
        checkButton = findViewById(R.id.buttonCheck);
        checkButton2 = findViewById(R.id.buttonCheck2);
        checkButton2.setVisibility(INVISIBLE);
        createQuestion();
        insertQuestionToView(0);


        checkButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (currentQuestion >= questions.size()) {
                    checkButton.setEnabled(false);
                    return;
                }

                if (checkAnswer()) {
                    Toast.makeText(MainActivity.this, "Poprawna odpowiedz!", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(MainActivity.this, "Niepoprawna odpowiedz!", Toast.LENGTH_SHORT).show();
                }

                currentQuestion++;

                if (currentQuestion < questions.size()) {
                    scoreTextView.setVisibility(INVISIBLE);
                    insertQuestionToView(currentQuestion);

                } else {
                    int correct = countCorrectAnswers();
                    textView.setText("PODSUMOWANIE");
                    radioGroup.setVisibility(INVISIBLE);
                    scoreTextView.setVisibility(VISIBLE);
                    checkButton2.setVisibility(VISIBLE);
                    checkButton.setEnabled(false);
                    scoreTextView.setText("Odpowiedziano poprawnie na " + correct + "/ " + questions.size() + " pytan");
                }
            }
        });

    }

    private void createQuestion() {
        questions = new ArrayList<>();
        questions.add(new Question("System Android powstal w oparciu o", 1, "System Windows  ", "System Linux ", "Mac OS ", "zostal napiany od zera  "));
        questions.add(new Question("Kolejne wersje systemu Android mają często", 2, "Jablko", "Pomior", "Ciastko", "Paella"));
        questions.add(new Question("W jakim języku nie programuje się aplikacji na Android?", 2, "w Javie", "w Kotlinie", "w SQL", " w C#"));
    }

    private void insertQuestionToView(int whichQuestion) {
       Question question = questions.get(whichQuestion);
       textView.setText(question.getQuestion());
       int currentButton = 0;
       String[] answers = question.getAnswers();
       for (RadioButton btn : radioButtons) {
           btn.setText(answers[currentButton]);
           currentButton++;
       }
    }


}