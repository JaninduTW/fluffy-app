package com.example.fluffy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;

public class customer_homepage extends AppCompatActivity {

    ImageButton btnMypetimg;
    ImageButton btnTasksimg;
    ImageButton btnCusassimg;
    ImageButton btnViewcare;
    ImageButton btnPayment;
    ImageButton btnJobreq;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_customer_homepage);

        btnMypetimg = findViewById(R.id.mypetimgBtn);
        btnTasksimg = findViewById(R.id.tasksimgBtn);
        btnCusassimg = findViewById(R.id.imgcusaccBtn);
        btnViewcare = findViewById(R.id.viewcareBtn);
        btnPayment = findViewById(R.id.paymentBtn);
        btnJobreq = findViewById(R.id.jobreqBtn);


        btnMypetimg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent frmmypets = new Intent(customer_homepage.this,mypets.class);
                startActivity(frmmypets);
            }
        });
        btnTasksimg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent createtasks = new Intent(customer_homepage.this,issue_tasks.class);
                startActivity(createtasks);
            }
        });
        btnCusassimg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent cusacc = new Intent(customer_homepage.this,customer_details.class);
                startActivity(cusacc);
            }
        });
        btnViewcare.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent viewcaregivers = new Intent(customer_homepage.this,caregivers_view.class);
                startActivity(viewcaregivers);
            }
        });
        btnPayment.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent payment = new Intent(customer_homepage.this,customer_payment.class);
                startActivity(payment);
            }
        });
        btnJobreq.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent jobrequest = new Intent(customer_homepage.this,caregiver_job_request.class);
                startActivity(jobrequest);
            }
        });
    }
}