package com.example.databaseclass;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import android.widget.TextView;

public class UseraccountActivity extends Activity {
    TextView txtUserid,
            txtFirstName,
            txtLastName,
            txtUsername,
            txtPhone;
    Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_useraccount);

        txtUserid = findViewById(R.id.txtUserid);
        txtFirstName = findViewById(R.id.txtFirstName);
        txtLastName = findViewById(R.id.txtLastName);
        txtUsername = findViewById(R.id.txtUsername);
        txtPhone = findViewById(R.id.txtPhone);

        btnLogout = findViewById(R.id.btnLogout);

        // Receive information from LoginActivity
        Intent intent = getIntent();

        int userid = intent.getIntExtra("userid", -1);
        String firstname = intent.getStringExtra("firstname");
        String lastname = intent.getStringExtra("lastname");
        String username = intent.getStringExtra("username");
        String phone = intent.getStringExtra("phone");

        // Display user information
        txtUserid.setText("User ID: " + userid);
        txtFirstName.setText("First Name: " + firstname);
        txtLastName.setText("Last Name: " + lastname);
        txtUsername.setText("Username: " + username);
        txtPhone.setText("Phone Number: " + phone);

        // Logout
        btnLogout.setOnClickListener(v -> {
            Intent logoutIntent = new Intent(
                    UseraccountActivity.this,
                    MainActivity.class);

            logoutIntent.setFlags(
                    Intent.FLAG_ACTIVITY_CLEAR_TOP |
                            Intent.FLAG_ACTIVITY_SINGLE_TOP);

            startActivity(logoutIntent);
            finish();
        });
    }
}