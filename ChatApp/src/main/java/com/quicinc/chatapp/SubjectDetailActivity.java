package com.quicinc.chatapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

public class SubjectDetailActivity extends AppCompatActivity {

    private String subjectName;
    private String subjectDescription;
    private int subjectColor;
    private int subjectProgress;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subject_detail);

        // Get data from intent
        subjectName = getIntent().getStringExtra("subject_name");
        subjectDescription = getIntent().getStringExtra("subject_description");
        subjectColor = getIntent().getIntExtra("subject_color", R.color.primary_blue);
        subjectProgress = getIntent().getIntExtra("subject_progress", 0);

        initializeViews();
        setupClickListeners();
    }

    private void initializeViews() {
        TextView nameText = findViewById(R.id.subject_name);
        TextView descriptionText = findViewById(R.id.subject_description);
        TextView progressText = findViewById(R.id.progress_text);
        ProgressBar progressBar = findViewById(R.id.progress_bar);
        CardView headerCard = findViewById(R.id.header_card);

        nameText.setText(subjectName);
        descriptionText.setText(subjectDescription);
        progressText.setText(subjectProgress + "% Complete");
        progressBar.setProgress(subjectProgress);
        
        // Set header color
        int color = getResources().getColor(subjectColor);
        headerCard.setCardBackgroundColor(color);
    }

    private void setupClickListeners() {
        findViewById(R.id.back_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.chat_with_atom_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SubjectDetailActivity.this, Conversation.class);
                // Add subject context to the chat
                intent.putExtra("subject_context", subjectName);
                startActivity(intent);
            }
        });

        findViewById(R.id.take_quiz_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SubjectDetailActivity.this, QuizActivity.class);
                intent.putExtra("subject", subjectName);
                startActivity(intent);
            }
        });

        findViewById(R.id.study_flashcards_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(SubjectDetailActivity.this, FlashcardActivity.class);
                intent.putExtra("subject", subjectName);
                startActivity(intent);
            }
        });

        findViewById(R.id.upload_notes_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(SubjectDetailActivity.this, "Upload notes coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}