package com.quicinc.chatapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.ProgressBar;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class SubjectAdapter extends RecyclerView.Adapter<SubjectAdapter.SubjectViewHolder> {

    private List<Subject> subjects;
    private OnSubjectClickListener clickListener;

    public interface OnSubjectClickListener {
        void onSubjectClick(Subject subject);
        void onQuizClick(Subject subject);
        void onFlashcardsClick(Subject subject);
    }

    public SubjectAdapter(List<Subject> subjects, OnSubjectClickListener clickListener) {
        this.subjects = subjects;
        this.clickListener = clickListener;
    }

    @NonNull
    @Override
    public SubjectViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_subject, parent, false);
        return new SubjectViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull SubjectViewHolder holder, int position) {
        Subject subject = subjects.get(position);
        holder.bind(subject, clickListener);
    }

    @Override
    public int getItemCount() {
        return subjects.size();
    }

    static class SubjectViewHolder extends RecyclerView.ViewHolder {
        private CardView cardView;
        private TextView nameText;
        private TextView descriptionText;
        private TextView progressText;
        private TextView levelText;
        private TextView questionsText;
        private TextView flashcardsText;
        private ProgressBar progressBar;
        private ImageButton quizButton;
        private ImageButton flashcardsButton;

        public SubjectViewHolder(@NonNull View itemView) {
            super(itemView);
            cardView = itemView.findViewById(R.id.subject_card);
            nameText = itemView.findViewById(R.id.subject_name);
            descriptionText = itemView.findViewById(R.id.subject_description);
            progressText = itemView.findViewById(R.id.progress_text);
            levelText = itemView.findViewById(R.id.level_text);
            questionsText = itemView.findViewById(R.id.questions_count);
            flashcardsText = itemView.findViewById(R.id.flashcards_count);
            progressBar = itemView.findViewById(R.id.progress_bar);
            quizButton = itemView.findViewById(R.id.quiz_button);
            flashcardsButton = itemView.findViewById(R.id.flashcards_button);
        }

        public void bind(Subject subject, OnSubjectClickListener clickListener) {
            nameText.setText(subject.getName());
            descriptionText.setText(subject.getDescription());
            progressText.setText(subject.getProgress() + "%");
            levelText.setText(subject.getProgressLevel());
            questionsText.setText(subject.getQuestionsAnswered() + " questions");
            flashcardsText.setText(subject.getFlashcardsStudied() + " flashcards");
            
            progressBar.setProgress(subject.getProgress());
            
            // Set card background color
            int color = itemView.getContext().getResources().getColor(subject.getColorResId());
            cardView.setCardBackgroundColor(color);
            cardView.setAlpha(0.9f);

            // Click listeners
            cardView.setOnClickListener(v -> clickListener.onSubjectClick(subject));
            quizButton.setOnClickListener(v -> clickListener.onQuizClick(subject));
            flashcardsButton.setOnClickListener(v -> clickListener.onFlashcardsClick(subject));
        }
    }
}