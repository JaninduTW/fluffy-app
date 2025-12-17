package com.example.fluffy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;

public class selectionpath extends AppCompatActivity {

    ImageButton btnCus;
    ImageButton btnCare;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_selectionpath);

        btnCus = findViewById(R.id.cusBtn);
        btnCare = findViewById(R.id.careBtn);

        btnCus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent register = new Intent(selectionpath.this, register.class);
                startActivity(register);
            }
        });
        btnCare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent registerCare = new Intent(selectionpath.this, registerCaregiver.class);
                startActivity(registerCare);
            }
        });
    }
}