package com.makeseasy.languagelearningapp;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;

public class MainActivity extends AppCompatActivity {

    TextView tvWord, tvPronunciation, tvTranslation, tvCount, tvQuizQuestion, tvResult, tvScore;
    EditText etQuizAnswer;
    Button btnShowTranslation, btnPrev, btnNext, btnCheckAnswer;
    ProgressBar progressBar;

    int currentIndex = 0;
    int score = 0;

    String[] words = {"Hello", "Thank You", "Water", "Food", "House", "Book", "School", "Friend", "Happy", "Love"};
    String[] pronunciations = {"Heh-loh", "Thangk-yoo", "Waw-ter", "Food", "Hows", "Buk", "Skool", "Frend", "Hap-ee", "Luv"};
    String[] translations = {"ہیلو", "شکریہ", "پانی", "کھانا", "گھر", "کتاب", "اسکول", "دوست", "خوش", "محبت"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        tvWord = findViewById(R.id.tvWord);
        tvPronunciation = findViewById(R.id.tvPronunciation);
        tvTranslation = findViewById(R.id.tvTranslation);
        tvCount = findViewById(R.id.tvCount);
        tvQuizQuestion = findViewById(R.id.tvQuizQuestion);
        tvResult = findViewById(R.id.tvResult);
        tvScore = findViewById(R.id.tvScore);
        etQuizAnswer = findViewById(R.id.etQuizAnswer);
        btnShowTranslation = findViewById(R.id.btnShowTranslation);
        btnPrev = findViewById(R.id.btnPrev);
        btnNext = findViewById(R.id.btnNext);
        btnCheckAnswer = findViewById(R.id.btnCheckAnswer);
        progressBar = findViewById(R.id.progressBar);

        updateCard();

        btnShowTranslation.setOnClickListener(v -> {
            tvTranslation.setVisibility(View.VISIBLE);
            btnShowTranslation.setVisibility(View.GONE);
        });

        btnNext.setOnClickListener(v -> {
            if (currentIndex < words.length - 1) {
                currentIndex++;
                updateCard();
            }
        });

        btnPrev.setOnClickListener(v -> {
            if (currentIndex > 0) {
                currentIndex--;
                updateCard();
            }
        });

        btnCheckAnswer.setOnClickListener(v -> checkAnswer());
    }

    void updateCard() {
        tvWord.setText(words[currentIndex]);
        tvPronunciation.setText(pronunciations[currentIndex]);
        tvTranslation.setText(translations[currentIndex]);
        tvTranslation.setVisibility(View.GONE);
        btnShowTranslation.setVisibility(View.VISIBLE);
        tvCount.setText((currentIndex + 1) + "/" + words.length);
        tvQuizQuestion.setText("What is the Urdu translation of: " + words[currentIndex] + "?");
        tvResult.setText("");
        etQuizAnswer.setText("");
    }

    void checkAnswer() {
        String answer = etQuizAnswer.getText().toString().trim();
        if (answer.isEmpty()) {
            Toast.makeText(this, "Please enter an answer!", Toast.LENGTH_SHORT).show();
            return;
        }
        if (answer.equals(translations[currentIndex])) {
            tvResult.setText("✅ Correct!");
            tvResult.setTextColor(0xFF388E3C);
            score++;
            progressBar.setProgress(score);
            tvScore.setText("Score: " + score + "/" + words.length);
        } else {
            tvResult.setText("❌ Wrong! Answer: " + translations[currentIndex]);
            tvResult.setTextColor(0xFFD32F2F);
        }
    }
}