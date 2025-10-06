package com.quicinc.chatapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class ProfileActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        // Initialize user data (in a real app, this would come from a database or preferences)
        TextView usernameText = findViewById(R.id.username_text);
        TextView levelText = findViewById(R.id.level_text);
        TextView streakText = findViewById(R.id.streak_value);
        TextView questionsText = findViewById(R.id.questions_value);
        TextView flashcardsText = findViewById(R.id.flashcards_value);
        TextView subjectsText = findViewById(R.id.subjects_value);
        TextView accuracyText = findViewById(R.id.accuracy_value);
        TextView timeSpentText = findViewById(R.id.time_spent_value);

        // Set sample data
        usernameText.setText("Study Master");
        levelText.setText("Advanced Learner • Level 15");
        streakText.setText("7 days 🔥");
        questionsText.setText("515");
        flashcardsText.setText("69");
        subjectsText.setText("6");
        accuracyText.setText("87%");
        timeSpentText.setText("24.5 hrs");
    }

    private void setupClickListeners() {
        findViewById(R.id.back_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.edit_profile_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Edit profile coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.achievements_card).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Achievements coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.study_goals_card).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Study goals coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.settings_card).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Settings coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        findViewById(R.id.help_card).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(ProfileActivity.this, "Help & Support coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}