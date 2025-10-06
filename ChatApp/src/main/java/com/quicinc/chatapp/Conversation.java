// ---------------------------------------------------------------------
// Copyright (c) 2024 Qualcomm Innovation Center, Inc. All rights reserved.
// SPDX-License-Identifier: BSD-3-Clause
// ---------------------------------------------------------------------
package com.quicinc.chatapp;

import android.os.Bundle;
import android.system.Os;
import android.util.Log;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;


public class Conversation extends AppCompatActivity {

    ArrayList<ChatMessage> messages = new ArrayList<ChatMessage>(1000);

    private static final String cWelcomeMessage = "Hi! I'm Atom, your AI tutor. I'm here to help you learn and understand any subject. What would you like to study today?";
    public static final String cConversationActivityKeyHtpConfig = "htp_config_path";
    public static final String cConversationActivityKeyModelName = "model_dir_name";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.chat);
        RecyclerView recyclerView = findViewById(R.id.chat_recycler_view);
        Message_RecyclerViewAdapter adapter = new Message_RecyclerViewAdapter(this, messages);
        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        com.google.android.material.floatingactionbutton.FloatingActionButton sendUserMsgButton = 
            (com.google.android.material.floatingactionbutton.FloatingActionButton) findViewById(R.id.send_button);
        com.google.android.material.textfield.TextInputEditText userMsg = 
            (com.google.android.material.textfield.TextInputEditText) findViewById(R.id.user_input);
        
        // Setup tutor-specific UI elements
        ImageButton pdfUploadButton = findViewById(R.id.pdf_upload_button);
        ImageButton subjectSelectorButton = findViewById(R.id.subject_selector_button);
        View subjectSelectionBar = findViewById(R.id.subject_selection_bar);
        View pdfProcessingStatus = findViewById(R.id.pdf_processing_status);
        
        // PDF Upload functionality
        pdfUploadButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // TODO: Implement PDF upload functionality
                Toast.makeText(Conversation.this, "PDF upload coming soon!", Toast.LENGTH_SHORT).show();
            }
        });
        
        // Subject Selector functionality
        subjectSelectorButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (subjectSelectionBar.getVisibility() == View.VISIBLE) {
                    subjectSelectionBar.setVisibility(View.GONE);
                } else {
                    subjectSelectionBar.setVisibility(View.VISIBLE);
                }
            }
        });
        
        // Quick action buttons
        findViewById(R.id.explain_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                userMsg.setText("Please explain this concept in detail");
                // Trigger send button click
                sendUserMsgButton.performClick();
            }
        });
        
        findViewById(R.id.quiz_me_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                userMsg.setText("Create a quiz for me on this topic");
                sendUserMsgButton.performClick();
            }
        });
        
        findViewById(R.id.summarize_button).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                userMsg.setText("Please summarize the key points");
                sendUserMsgButton.performClick();
            }
        });

        try {
            // Make QNN libraries discoverable
            String nativeLibPath = getApplicationContext().getApplicationInfo().nativeLibraryDir;
            Os.setenv("ADSP_LIBRARY_PATH", nativeLibPath, true);
            Os.setenv("LD_LIBRARY_PATH", nativeLibPath, true);

            // Get information from MainActivity regarding
            //  - Model to run
            //  - HTP config to use
            Bundle bundle = getIntent().getExtras();
            if (bundle == null) {
                Log.e("ChatApp", "Error getting additional info from bundle.");
                Toast.makeText(this, "Unexpected error observed. Exiting app.", Toast.LENGTH_LONG).show();
                finish();
            }

            String htpExtensionsDir = bundle.getString(cConversationActivityKeyHtpConfig);
            String modelName = bundle.getString(cConversationActivityKeyModelName);
            String externalCacheDir = this.getExternalCacheDir().getAbsolutePath().toString();
            String modelDir = Paths.get(externalCacheDir, "models", modelName).toString();

            // Load Model
            GenieWrapper genieWrapper = new GenieWrapper(modelDir, htpExtensionsDir);
            Log.i("ChatApp", modelName + " Loaded.");

            messages.add(new ChatMessage(cWelcomeMessage, MessageSender.BOT));

            // Get response from Bot once user message is sent
            sendUserMsgButton.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    String userInputMsg = userMsg.getText().toString().trim();
                    if (!userInputMsg.isEmpty()) {
                        // Reset user message box
                        userMsg.setText("");

                        // Insert user message in the conversation
                        adapter.addMessage(new ChatMessage(userInputMsg, MessageSender.USER));
                        adapter.notifyItemInserted(adapter.getItemCount() - 1);

                        int botResponseMsgIndex = adapter.getItemCount();
                        recyclerView.smoothScrollToPosition(botResponseMsgIndex);

                        ExecutorService service = Executors.newSingleThreadExecutor();
                        service.execute(new Runnable() {
                            @Override
                            public void run() {
                                genieWrapper.getResponseForPrompt(userInputMsg, new StringCallback() {
                                    @Override
                                    public void onNewString(String response) {
                                        runOnUiThread(() -> {
                                            // Update the last item in the adapter
                                            adapter.updateBotMessage(response);
                                            adapter.notifyItemChanged(botResponseMsgIndex);
                                        });
                                    }
                                });
                            }
                        });

                        // Scroll to last message
                        recyclerView.scrollToPosition(adapter.getItemCount() - 1);
                    }
                }
            });

        } catch (Exception e) {
            Log.e("ChatApp", "Error during conversation with Chatbot: " + e.toString());
            Toast.makeText(this, "Unexpected error observed. Exiting app.", Toast.LENGTH_SHORT).show();
            finish();
        }
    }
}
