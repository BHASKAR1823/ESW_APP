package com.quicinc.chatapp;

import android.animation.AnimatorInflater;
import android.animation.AnimatorSet;
import android.content.Intent;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import java.util.ArrayList;
import java.util.List;

public class FlashcardActivity extends AppCompatActivity {

    private CardView flashcardView;
    private TextView frontText;
    private TextView backText;
    private View frontLayout;
    private View backLayout;
    private TextView cardCounter;
    private Button easyButton;
    private Button mediumButton;
    private Button hardButton;
    private ImageButton previousButton;
    private ImageButton nextButton;
    private LinearLayout difficultyLayout;

    private List<Flashcard> flashcards;
    private int currentCardIndex = 0;
    private boolean isShowingFront = true;
    private GestureDetector gestureDetector;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flashcard);

        initializeViews();
        initializeFlashcards();
        setupGestureDetector();
        setupClickListeners();
        displayCurrentCard();
    }

    private void initializeViews() {
        flashcardView = findViewById(R.id.flashcard_view);
        frontText = findViewById(R.id.front_text);
        backText = findViewById(R.id.back_text);
        frontLayout = findViewById(R.id.front_layout);
        backLayout = findViewById(R.id.back_layout);
        cardCounter = findViewById(R.id.card_counter);
        easyButton = findViewById(R.id.easy_button);
        mediumButton = findViewById(R.id.medium_button);
        hardButton = findViewById(R.id.hard_button);
        previousButton = findViewById(R.id.previous_card_button);
        nextButton = findViewById(R.id.next_card_button);
        difficultyLayout = findViewById(R.id.difficulty_layout);
    }

    private void initializeFlashcards() {
        flashcards = new ArrayList<>();
        
        // Sample Math flashcards
        flashcards.add(new Flashcard(
            "What is the Pythagorean theorem?",
            "a² + b² = c²\n\nIn a right triangle, the square of the hypotenuse equals the sum of squares of the other two sides.",
            "Math"
        ));
        
        flashcards.add(new Flashcard(
            "What is the quadratic formula?",
            "x = (-b ± √(b² - 4ac)) / 2a\n\nUsed to solve quadratic equations of the form ax² + bx + c = 0",
            "Math"
        ));
        
        flashcards.add(new Flashcard(
            "What is the derivative of sin(x)?",
            "cos(x)\n\nThe derivative of sine is cosine.",
            "Math"
        ));
        
        flashcards.add(new Flashcard(
            "What is Newton's Second Law?",
            "F = ma\n\nForce equals mass times acceleration.",
            "Physics"
        ));
        
        flashcards.add(new Flashcard(
            "What is the chemical formula for water?",
            "H₂O\n\nTwo hydrogen atoms bonded to one oxygen atom.",
            "Chemistry"
        ));
    }

    private void setupGestureDetector() {
        gestureDetector = new GestureDetector(this, new GestureDetector.SimpleOnGestureListener() {
            @Override
            public boolean onFling(MotionEvent e1, MotionEvent e2, float velocityX, float velocityY) {
                float diffX = e2.getX() - e1.getX();
                float diffY = e2.getY() - e1.getY();
                
                if (Math.abs(diffX) > Math.abs(diffY)) {
                    if (Math.abs(diffX) > 100 && Math.abs(velocityX) > 100) {
                        if (diffX > 0) {
                            // Swipe right - previous card
                            showPreviousCard();
                        } else {
                            // Swipe left - next card
                            showNextCard();
                        }
                        return true;
                    }
                }
                return false;
            }

            @Override
            public boolean onSingleTapConfirmed(MotionEvent e) {
                flipCard();
                return true;
            }
        });
    }

    private void setupClickListeners() {
        flashcardView.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View v, MotionEvent event) {
                return gestureDetector.onTouchEvent(event);
            }
        });

        previousButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPreviousCard();
            }
        });

        nextButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showNextCard();
            }
        });

        easyButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markDifficulty(Flashcard.Difficulty.EASY);
            }
        });

        mediumButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markDifficulty(Flashcard.Difficulty.MEDIUM);
            }
        });

        hardButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                markDifficulty(Flashcard.Difficulty.HARD);
            }
        });

        // Create new flashcard button
        findViewById(R.id.create_flashcard_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // TODO: Implement create flashcard functionality
                Toast.makeText(FlashcardActivity.this, "Create flashcard coming soon!", Toast.LENGTH_SHORT).show();
            }
        });

        // Back button
        findViewById(R.id.back_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void displayCurrentCard() {
        if (flashcards.isEmpty()) return;

        Flashcard card = flashcards.get(currentCardIndex);
        frontText.setText(card.getFront());
        backText.setText(card.getBack());
        
        cardCounter.setText((currentCardIndex + 1) + " / " + flashcards.size());
        
        // Show front side
        isShowingFront = true;
        frontLayout.setVisibility(View.VISIBLE);
        backLayout.setVisibility(View.GONE);
        difficultyLayout.setVisibility(View.GONE);
        
        updateNavigationButtons();
        updateCardColor(card);
    }

    private void updateCardColor(Flashcard card) {
        int backgroundColor;
        switch (card.getDifficulty()) {
            case EASY:
                backgroundColor = getResources().getColor(R.color.success_color);
                break;
            case HARD:
                backgroundColor = getResources().getColor(R.color.error_color);
                break;
            case MEDIUM:
            default:
                backgroundColor = getResources().getColor(R.color.warning_color);
                break;
        }
        
        // Set a subtle background tint
        flashcardView.setCardBackgroundColor(backgroundColor);
        flashcardView.setAlpha(0.1f);
        flashcardView.animate().alpha(1.0f).setDuration(200);
    }

    private void flipCard() {
        AnimatorSet flipOut = (AnimatorSet) AnimatorInflater.loadAnimator(this, android.R.animator.fade_out);
        AnimatorSet flipIn = (AnimatorSet) AnimatorInflater.loadAnimator(this, android.R.animator.fade_in);
        
        if (isShowingFront) {
            flipOut.setTarget(frontLayout);
            flipIn.setTarget(backLayout);
            
            flipOut.start();
            flipOut.addListener(new android.animation.AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(android.animation.Animator animation) {
                    frontLayout.setVisibility(View.GONE);
                    backLayout.setVisibility(View.VISIBLE);
                    difficultyLayout.setVisibility(View.VISIBLE);
                    flipIn.start();
                }
            });
            
            isShowingFront = false;
        } else {
            flipOut.setTarget(backLayout);
            flipIn.setTarget(frontLayout);
            
            flipOut.start();
            flipOut.addListener(new android.animation.AnimatorListenerAdapter() {
                @Override
                public void onAnimationEnd(android.animation.Animator animation) {
                    backLayout.setVisibility(View.GONE);
                    difficultyLayout.setVisibility(View.GONE);
                    frontLayout.setVisibility(View.VISIBLE);
                    flipIn.start();
                }
            });
            
            isShowingFront = true;
        }
    }

    private void showPreviousCard() {
        if (currentCardIndex > 0) {
            currentCardIndex--;
            displayCurrentCard();
        }
    }

    private void showNextCard() {
        if (currentCardIndex < flashcards.size() - 1) {
            currentCardIndex++;
            displayCurrentCard();
        }
    }

    private void updateNavigationButtons() {
        previousButton.setEnabled(currentCardIndex > 0);
        nextButton.setEnabled(currentCardIndex < flashcards.size() - 1);
    }

    private void markDifficulty(Flashcard.Difficulty difficulty) {
        if (!flashcards.isEmpty()) {
            flashcards.get(currentCardIndex).setDifficulty(difficulty);
            
            String message = "Marked as " + difficulty.toString().toLowerCase();
            Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
            
            // Auto advance to next card after marking difficulty
            if (currentCardIndex < flashcards.size() - 1) {
                showNextCard();
            } else {
                // Show completion message
                Toast.makeText(this, "All cards reviewed! Great job! 🎉", Toast.LENGTH_LONG).show();
            }
        }
    }
}