package com.lontoc.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

/** Screen 2: shows the registration details received in the Intent's Bundle. */
public class ProfileActivity extends AppCompatActivity {

    // Sender and receiver must use the same keys.
    public static final String EXTRA_NAME = "name";
    public static final String EXTRA_ADDRESS = "address";
    public static final String EXTRA_EMAIL = "email";
    public static final String EXTRA_CONTACT = "contact";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        View root = findViewById(R.id.profileRoot);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        Button btnConfirm = findViewById(R.id.btnConfirm);

        // Check that the Bundle exists; without data there is nothing to show.
        Bundle data = getIntent().getExtras();
        if (data == null) {
            finish();
            return;
        }

        // Use matching keys and types, with empty-string fallbacks.
        String name = data.getString(EXTRA_NAME, "");
        String address = data.getString(EXTRA_ADDRESS, "");
        String email = data.getString(EXTRA_EMAIL, "");
        String contact = data.getString(EXTRA_CONTACT, "");

        // Display each value separately.
        ((TextView) findViewById(R.id.txtName)).setText(name);
        ((TextView) findViewById(R.id.txtAddress)).setText(address);
        ((TextView) findViewById(R.id.txtEmail)).setText(email);
        ((TextView) findViewById(R.id.txtContact)).setText(contact);

        // Send only the name to screen 3.
        btnConfirm.setOnClickListener(v -> {
            Intent intent = new Intent(ProfileActivity.this, ConfirmationActivity.class);
            intent.putExtra(EXTRA_NAME, name);
            startActivity(intent);
        });
    }
}
