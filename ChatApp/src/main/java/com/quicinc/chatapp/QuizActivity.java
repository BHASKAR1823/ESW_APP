package com.quicinc.chatapp;

import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.List;

public class QuizActivity extends AppCompatActivity {

    private TextView questionText;
    private TextView questionNumber;
    private TextView timerText;
    private TextView scoreText;
    private RadioGroup optionsGroup;
    private Button nextButton;
    private Button previousButton;
    private Button submitButton;
    private ProgressBar progressBar;
    private LinearLayout resultLayout;
    private TextView resultScoreText;
    private TextView resultPercentageText;
    private Button retakeButton;
    private Button backToMainButton;

    private List<QuizQuestion> questions;
    private int currentQuestionIndex = 0;
    private int score = 0;
    private CountDownTimer timer;
    private long timeRemaining = 600000; // 10 minutes in milliseconds
    private boolean quizCompleted = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_quiz);

        initializeViews();
        initializeQuestions();
        setupClickListeners();
        startQuiz();
    }

    private void initializeViews() {
        questionText = findViewById(R.id.question_text);
        questionNumber = findViewById(R.id.question_number);
        timerText = findViewById(R.id.timer_text);
        scoreText = findViewById(R.id.score_text);
        optionsGroup = findViewById(R.id.options_group);
        nextButton = findViewById(R.id.next_button);
        previousButton = findViewById(R.id.previous_button);
        submitButton = findViewById(R.id.submit_button);
        progressBar = findViewById(R.id.quiz_progress);
        resultLayout = findViewById(R.id.result_layout);
        resultScoreText = findViewById(R.id.result_score_text);
        resultPercentageText = findViewById(R.id.result_percentage_text);
        retakeButton = findViewById(R.id.retake_button);
        backToMainButton = findViewById(R.id.back_to_main_button);
    }

    private void initializeQuestions() {
        questions = new ArrayList<>();
        
        // Sample Math questions
        questions.add(new QuizQuestion(
            "What is 15 + 27?",
            new String[]{"40", "42", "44", "46"},
            1 // Correct answer index (42)
        ));
        
        questions.add(new QuizQuestion(
            "What is the square root of 64?",
            new String[]{"6", "7", "8", "9"},
            2 // Correct answer index (8)
        ));
        
        questions.add(new QuizQuestion(
            "What is 12 × 8?",
            new String[]{"84", "92", "96", "104"},
            2 // Correct answer index (96)
        ));
        
        questions.add(new QuizQuestion(
            "What is 144 ÷ 12?",
            new String[]{"10", "11", "12", "13"},
            2 // Correct answer index (12)
        ));
        
        questions.add(new QuizQuestion(
            "What is 2³ (2 to the power of 3)?",
            new String[]{"6", "8", "9", "12"},
            1 // Correct answer index (8)
        ));
    }

    private void setupClickListeners() {
        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCurrentAnswer();
                if (currentQuestionIndex < questions.size() - 1) {
                    currentQuestionIndex++;
                    displayQuestion();
                }
            }
        });

        previousButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCurrentAnswer();
                if (currentQuestionIndex > 0) {
                    currentQuestionIndex--;
                    displayQuestion();
                }
            }
        });

        submitButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                saveCurrentAnswer();
                finishQuiz();
            }
        });

        retakeButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                restartQuiz();
            }
        });

        backToMainButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void startQuiz() {
        displayQuestion();
        startTimer();
        updateUI();
    }

    private void displayQuestion() {
        if (currentQuestionIndex < questions.size()) {
            QuizQuestion question = questions.get(currentQuestionIndex);
            
            questionText.setText(question.getQuestion());
            questionNumber.setText(getString(R.string.quiz_progress, 
                currentQuestionIndex + 1, questions.size()));
            
            // Clear previous options
            optionsGroup.removeAllViews();
            
            // Add new options
            String[] options = question.getOptions();
            for (int i = 0; i < options.length; i++) {
                RadioButton radioButton = new RadioButton(this);
                radioButton.setText(options[i]);
                radioButton.setId(i);
                radioButton.setTextSize(16);
                radioButton.setPadding(16, 16, 16, 16);
                
                if (question.getSelectedAnswer() == i) {
                    radioButton.setChecked(true);
                }
                
                optionsGroup.addView(radioButton);
            }
            
            updateProgressBar();
            updateNavigationButtons();
        }
    }

    private void saveCurrentAnswer() {
        if (currentQuestionIndex < questions.size()) {
            int selectedId = optionsGroup.getCheckedRadioButtonId();
            if (selectedId != -1) {
                questions.get(currentQuestionIndex).setSelectedAnswer(selectedId);
            }
        }
    }

    private void updateProgressBar() {
        int progress = (int) (((float) (currentQuestionIndex + 1) / questions.size()) * 100);
        progressBar.setProgress(progress);
    }

    private void updateNavigationButtons() {
        previousButton.setEnabled(currentQuestionIndex > 0);
        
        if (currentQuestionIndex == questions.size() - 1) {
            nextButton.setVisibility(View.GONE);
            submitButton.setVisibility(View.VISIBLE);
        } else {
            nextButton.setVisibility(View.VISIBLE);
            submitButton.setVisibility(View.GONE);
        }
    }

    private void updateUI() {
        scoreText.setText(getString(R.string.quiz_score, score, questions.size()));
    }

    private void startTimer() {
        timer = new CountDownTimer(timeRemaining, 1000) {
            @Override
            public void onTick(long millisUntilFinished) {
                timeRemaining = millisUntilFinished;
                long minutes = millisUntilFinished / 60000;
                long seconds = (millisUntilFinished % 60000) / 1000;
                timerText.setText(getString(R.string.quiz_timer, 
                    String.format("%02d:%02d", minutes, seconds)));
            }

            @Override
            public void onFinish() {
                Toast.makeText(QuizActivity.this, "Time's up!", Toast.LENGTH_SHORT).show();
                finishQuiz();
            }
        }.start();
    }

    private void finishQuiz() {
        if (quizCompleted) return;
        
        quizCompleted = true;
        if (timer != null) {
            timer.cancel();
        }
        
        calculateScore();
        showResults();
    }

    private void calculateScore() {
        score = 0;
        for (QuizQuestion question : questions) {
            if (question.getSelectedAnswer() == question.getCorrectAnswer()) {
                score++;
            }
        }
    }

    private void showResults() {
        // Hide quiz UI
        findViewById(R.id.quiz_content).setVisibility(View.GONE);
        
        // Show results
        resultLayout.setVisibility(View.VISIBLE);
        
        int percentage = (int) (((float) score / questions.size()) * 100);
        
        resultScoreText.setText(getString(R.string.quiz_score, score, questions.size()));
        resultPercentageText.setText(percentage + "%");
        
        // Set result message based on performance
        TextView resultMessage = findViewById(R.id.result_message);
        if (percentage >= 80) {
            resultMessage.setText("Excellent work! 🎉");
            resultMessage.setTextColor(getResources().getColor(R.color.success_color));
        } else if (percentage >= 60) {
            resultMessage.setText("Good job! Keep practicing! 👍");
            resultMessage.setTextColor(getResources().getColor(R.color.warning_color));
        } else {
            resultMessage.setText("Keep studying and try again! 📚");
            resultMessage.setTextColor(getResources().getColor(R.color.error_color));
        }
    }

    private void restartQuiz() {
        currentQuestionIndex = 0;
        score = 0;
        timeRemaining = 600000;
        quizCompleted = false;
        
        // Reset all answers
        for (QuizQuestion question : questions) {
            question.setSelectedAnswer(-1);
        }
        
        // Show quiz UI
        findViewById(R.id.quiz_content).setVisibility(View.VISIBLE);
        resultLayout.setVisibility(View.GONE);
        
        startQuiz();
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
        }
    }
}