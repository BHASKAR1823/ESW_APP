package com.quicinc.chatapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class SubjectsActivity extends AppCompatActivity {

    private RecyclerView subjectsRecyclerView;
    private SubjectAdapter subjectAdapter;
    private List<Subject> subjects;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_subjects);

        initializeViews();
        initializeSubjects();
        setupRecyclerView();
        setupClickListeners();
    }

    private void initializeViews() {
        subjectsRecyclerView = findViewById(R.id.subjects_recycler_view);
    }

    private void initializeSubjects() {
        subjects = new ArrayList<>();
        
        subjects.add(new Subject(
            "Mathematics",
            "Algebra, Geometry, Calculus",
            R.color.math_color,
            85,
            120,
            15
        ));
        
        subjects.add(new Subject(
            "Science",
            "Physics, Chemistry, Biology",
            R.color.science_color,
            78,
            95,
            12
        ));
        
        subjects.add(new Subject(
            "History",
            "World History, Ancient Civilizations",
            R.color.history_color,
            92,
            65,
            8
        ));
        
        subjects.add(new Subject(
            "English",
            "Literature, Grammar, Writing",
            R.color.english_color,
            88,
            80,
            10
        ));
        
        subjects.add(new Subject(
            "Geography",
            "Physical, Political, Cultural",
            R.color.geography_color,
            75,
            45,
            6
        ));
        
        subjects.add(new Subject(
            "Computer Science",
            "Programming, Algorithms, Data Structures",
            R.color.primary_blue,
            95,
            110,
            18
        ));
    }

    private void setupRecyclerView() {
        subjectAdapter = new SubjectAdapter(subjects, new SubjectAdapter.OnSubjectClickListener() {
            @Override
            public void onSubjectClick(Subject subject) {
                // Navigate to subject detail or start study session
                Intent intent = new Intent(SubjectsActivity.this, SubjectDetailActivity.class);
                intent.putExtra("subject_name", subject.getName());
                intent.putExtra("subject_description", subject.getDescription());
                intent.putExtra("subject_color", subject.getColorResId());
                intent.putExtra("subject_progress", subject.getProgress());
                startActivity(intent);
            }

            @Override
            public void onQuizClick(Subject subject) {
                // Start quiz for this subject
                Intent intent = new Intent(SubjectsActivity.this, QuizActivity.class);
                intent.putExtra("subject", subject.getName());
                startActivity(intent);
            }

            @Override
            public void onFlashcardsClick(Subject subject) {
                // Start flashcards for this subject
                Intent intent = new Intent(SubjectsActivity.this, FlashcardActivity.class);
                intent.putExtra("subject", subject.getName());
                startActivity(intent);
            }
        });

        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        subjectsRecyclerView.setLayoutManager(gridLayoutManager);
        subjectsRecyclerView.setAdapter(subjectAdapter);
    }

    private void setupClickListeners() {
        findViewById(R.id.back_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        findViewById(R.id.add_subject_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement add custom subject functionality
                Toast.makeText(SubjectsActivity.this, "Add custom subject coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
    }
}