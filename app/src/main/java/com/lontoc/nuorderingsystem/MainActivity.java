package com.lontoc.nuorderingsystem;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Keep the content clear of the status bar, navigation bar and keyboard.
        View root = findViewById(R.id.main);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // findViewById() connects the Java variables to the XML views.
        EditText edtUsername = findViewById(R.id.edtUsername);
        EditText edtPassword = findViewById(R.id.edtPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        Button btnRegisterLink = findViewById(R.id.btnRegisterLink);

        // The click is the event; the listener handles it.
        btnLogin.setOnClickListener(v -> {
            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString();

            // Empty fields never match, so they fall into the else branch as well.
            if (LoginValidator.isValid(username, password)) {
                Toast.makeText(MainActivity.this,
                        R.string.login_success,
                        Toast.LENGTH_SHORT).show();

                // Explicit Intent: names DashboardActivity as the exact destination.
                Intent intent = new Intent(MainActivity.this, DashboardActivity.class);

                // Pass the username (never the password) with putExtra().
                intent.putExtra(DashboardActivity.EXTRA_USERNAME, username);

                startActivity(intent);
            } else {
                Toast.makeText(MainActivity.this,
                        R.string.login_invalid,
                        Toast.LENGTH_SHORT).show();
            }
        });

        // Explicit Intent: open the registration flow.
        btnRegisterLink.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, RegistrationActivity.class)));
    }
}
