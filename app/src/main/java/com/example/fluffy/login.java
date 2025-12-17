package com.example.fluffy;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class login extends AppCompatActivity {

    EditText usernameTxt;
    EditText passwordTxt;

    Button loginBtn;

    TextView linkReg;


    FluffyDB myDB;


    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_login);

        usernameTxt = findViewById(R.id.txtUsername);
        passwordTxt = findViewById(R.id.txtPassword);
        loginBtn = findViewById(R.id.btnLogin);
        linkReg = findViewById(R.id.regLink);

        myDB = new FluffyDB(this);

        linkReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent pathselect = new Intent(login.this,selectionpath.class);
                startActivity(pathselect);
            }
        });
        loginBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String email = usernameTxt.getText().toString().trim();
                String password = passwordTxt.getText().toString().trim();

                if (myDB.checkAdminCredentials(email, password)) {
                    // Redirect to AdminActivity or perform admin-specific tasks
                    Intent intent = new Intent(login.this, admin_homepage.class);
                    startActivity(intent);
                    finish();  // Close the login activity
                } else
                    // Check if the user exists and login
                    if (myDB.loginUser(email, password)) {
                        // Get the account type of the logged-in user
                        String accountType = myDB.getAccountType(email);

                        // Redirect to the appropriate activity based on account type
                        if ("Pet Caregiver".equalsIgnoreCase(accountType)) {
                            Intent intent = new Intent(login.this, caregiver_homepage.class);
                            startActivity(intent);
                        } else if ("Pet Owner".equalsIgnoreCase(accountType)) {
                            Intent intent = new Intent(login.this, customer_homepage.class);
                            startActivity(intent);
                        } else {
                            Toast.makeText(login.this, "Unknown account type", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(login.this, "Invalid credentials", Toast.LENGTH_SHORT).show();
                    }
                    }

                });
}
}