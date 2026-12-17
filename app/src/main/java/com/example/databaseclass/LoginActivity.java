package com.example.databaseclass;

import android.app.Activity;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class LoginActivity extends Activity {
    EditText edtLoginUsername, edtLoginPassword;
    Button btnLoginUser;
    DatabaseHelper databaseHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        databaseHelper = new DatabaseHelper(this);

        edtLoginUsername = findViewById(R.id.edtLoginUsername);
        edtLoginPassword = findViewById(R.id.edtLoginPassword);
        btnLoginUser = findViewById(R.id.btnLoginUser);

        btnLoginUser.setOnClickListener(v -> {
            String username = edtLoginUsername.getText().toString().trim();
            String password = edtLoginPassword.getText().toString();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(this,
                        "Please enter username and password",
                        Toast.LENGTH_SHORT).show();
                return;
            }

            Cursor cursor = databaseHelper.LoginActivity(username, password);

            if (cursor != null && cursor.moveToFirst()) {
                // Get information of the logged-in user
                int userid = cursor.getInt(
                        cursor.getColumnIndexOrThrow("userid"));
                String firstname = cursor.getString(
                        cursor.getColumnIndexOrThrow("firstname"));
                String lastname = cursor.getString(
                        cursor.getColumnIndexOrThrow("lastname"));
                String phone = cursor.getString(
                        cursor.getColumnIndexOrThrow("phone"));

                cursor.close();

                Toast.makeText(this,
                        "Login Successful!",
                        Toast.LENGTH_SHORT).show();

                // Open user account page
                Intent intent = new Intent(
                        LoginActivity.this,
                        UseraccountActivity.class);

                intent.putExtra("userid", userid);
                intent.putExtra("firstname", firstname);
                intent.putExtra("lastname", lastname);
                intent.putExtra("username", username);
                intent.putExtra("phone", phone);

                startActivity(intent);
                finish();
            } else {
                Toast.makeText(this,
                        "Invalid username or password!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}