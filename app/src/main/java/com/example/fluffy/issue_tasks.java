package com.example.fluffy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

public class issue_tasks extends AppCompatActivity {

    FloatingActionButton btnCusaddtasks;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_issue_tasks);

        btnCusaddtasks = findViewById(R.id.cusaddtasksBtn);

        btnCusaddtasks.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent addtasks = new Intent(issue_tasks.this,Customer_add_tasks.class);
                startActivity(addtasks);
            }
        });
    }
}