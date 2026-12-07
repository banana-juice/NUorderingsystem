package com.lontoc.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** Screen 3: confirms the registration, shares a summary and returns home. */
public class ConfirmationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        View root = findViewById(R.id.confirmationRoot);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        TextView txtConfirmation = findViewById(R.id.txtConfirmation);
        TextView txtName = findViewById(R.id.txtName);

        // Missing String extras can be null, so fall back to "Unknown".
        String received = getIntent().getStringExtra(ProfileActivity.EXTRA_NAME);
        String name = received == null ? getString(R.string.unknown) : received;

        txtConfirmation.setText(R.string.registration_complete);
        txtName.setText(name);

        // Implicit Intent: share only the status and the name.
        String summary = getString(R.string.registration_summary, name);
        findViewById(R.id.btnShare).setOnClickListener(v -> {
            Intent share = new Intent(Intent.ACTION_SEND);
            share.setType("text/plain");
            share.putExtra(Intent.EXTRA_TEXT, summary);
            startActivity(Intent.createChooser(share, getString(R.string.share_summary)));
        });

        // Return home with a fresh task: Back cannot return to the old screens.
        findViewById(R.id.btnHome).setOnClickListener(v -> {
            Intent home = new Intent(ConfirmationActivity.this, MainActivity.class);
            home.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(home);
            finish();
        });
    }
}
