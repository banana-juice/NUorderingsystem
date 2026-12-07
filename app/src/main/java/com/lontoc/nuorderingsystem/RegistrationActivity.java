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

/** Screen 1: collects the registration details, validates them and opens the profile. */
public class RegistrationActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registration);

        // Keep the content clear of the status bar, navigation bar and keyboard.
        View root = findViewById(R.id.registrationRoot);
        ViewCompat.setOnApplyWindowInsetsListener(root, (view, insets) -> {
            Insets bars = insets.getInsets(
                    WindowInsetsCompat.Type.systemBars() | WindowInsetsCompat.Type.ime());
            view.setPadding(bars.left, bars.top, bars.right, bars.bottom);
            return insets;
        });

        // Bind the views. The IDs must match activity_registration.xml.
        EditText edtName = findViewById(R.id.edtName);
        EditText edtAddress = findViewById(R.id.edtAddress);
        EditText edtEmail = findViewById(R.id.edtEmail);
        EditText edtContact = findViewById(R.id.edtContact);
        EditText edtPassword = findViewById(R.id.edtPassword);
        EditText edtConfirmPassword = findViewById(R.id.edtConfirmPassword);
        Button btnRegister = findViewById(R.id.btnRegister);

        btnRegister.setOnClickListener(v -> {
            String name = edtName.getText().toString().trim();
            String address = edtAddress.getText().toString().trim();
            String email = edtEmail.getText().toString().trim();
            String contact = edtContact.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirm = edtConfirmPassword.getText().toString();

            // Check every field so each problem is shown next to its field.
            boolean valid = true;
            if (!RegistrationValidator.isNotBlank(name)) {
                edtName.setError(getString(R.string.error_name));
                valid = false;
            }
            if (!RegistrationValidator.isNotBlank(address)) {
                edtAddress.setError(getString(R.string.error_address));
                valid = false;
            }
            if (!RegistrationValidator.isValidEmail(email)) {
                edtEmail.setError(getString(R.string.error_email));
                valid = false;
            }
            if (!RegistrationValidator.isValidContact(contact)) {
                edtContact.setError(getString(R.string.error_contact));
                valid = false;
            }
            if (!RegistrationValidator.isValidPassword(password)) {
                edtPassword.setError(getString(R.string.error_password,
                        RegistrationValidator.MIN_PASSWORD_LENGTH));
                valid = false;
            }
            if (!RegistrationValidator.passwordsMatch(password, confirm)) {
                edtConfirmPassword.setError(getString(R.string.error_confirm));
                valid = false;
            }

            // return stops the listener before navigation.
            if (!valid) {
                Toast.makeText(this, R.string.check_all_fields, Toast.LENGTH_SHORT).show();
                return;
            }

            // Group the four profile values in a Bundle. The password is never passed.
            Bundle data = new Bundle();
            data.putString(ProfileActivity.EXTRA_NAME, name);
            data.putString(ProfileActivity.EXTRA_ADDRESS, address);
            data.putString(ProfileActivity.EXTRA_EMAIL, email);
            data.putString(ProfileActivity.EXTRA_CONTACT, contact);

            // Explicit Intent: putExtras(bundle) attaches the grouped values.
            Intent intent = new Intent(RegistrationActivity.this, ProfileActivity.class);
            intent.putExtras(data);
            startActivity(intent);
        });
    }
}
