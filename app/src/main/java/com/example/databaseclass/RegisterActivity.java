package com.example.databaseclass;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends Activity {
    EditText edtFirstName, edtLastName, edtPhone,
            edtUsername, edtPassword, edtConfirmPassword;
    Button btnRegisterUser;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        databaseHelper = new DatabaseHelper(this);

        edtFirstName = findViewById(R.id.edtFirstName);
        edtLastName = findViewById(R.id.edtLastName);
        edtPhone = findViewById(R.id.edtPhone);
        edtUsername = findViewById(R.id.edtUsername);
        edtPassword = findViewById(R.id.edtPassword);
        edtConfirmPassword = findViewById(R.id.edtConfirmPassword);

        btnRegisterUser = findViewById(R.id.btnRegisterUser);

        btnRegisterUser.setOnClickListener(v -> {
            String firstname = edtFirstName.getText().toString().trim();
            String lastname = edtLastName.getText().toString().trim();
            String phone = edtPhone.getText().toString().trim();
            String username = edtUsername.getText().toString().trim();
            String password = edtPassword.getText().toString();
            String confirmPassword = edtConfirmPassword.getText().toString();

            // Check empty fields
            if (firstname.isEmpty() ||
                    lastname.isEmpty() ||
                    phone.isEmpty() ||
                    username.isEmpty() ||
                    password.isEmpty() ||
                    confirmPassword.isEmpty()) {
                Toast.makeText(this,
                        "Please fill all fields",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Check password confirmation
            if (!password.equals(confirmPassword)) {
                Toast.makeText(this,
                        "Passwords do not match",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Minimum password length
            if (password.length() < 6) {
                Toast.makeText(this,
                        "Password must contain at least 6 characters",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            // Save user into SQLite database
            boolean result = databaseHelper.registerUser(
                    firstname,
                    lastname,
                    phone,
                    username,
                    password
            );

            if (result) {
                Toast.makeText(this,
                        "Registration Successful!",
                        Toast.LENGTH_LONG).show();

                // Return to home page
                finish();
            } else {
                Toast.makeText(this,
                        "Registration failed! Username may already exist.",
                        Toast.LENGTH_LONG).show();
            }
        });
    }
}