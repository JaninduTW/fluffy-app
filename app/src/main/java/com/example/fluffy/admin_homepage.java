package com.example.fluffy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageButton;

public class admin_homepage extends AppCompatActivity {

    ImageButton pricerateImgbtn, cusreqImgbtn, useraccImgbtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_admin_homepage);

        pricerateImgbtn = findViewById(R.id.imgbtnPricerate);
        cusreqImgbtn = findViewById(R.id.imgbtnCusreq);
        useraccImgbtn = findViewById(R.id.imgbtnUseracc);

        pricerateImgbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(admin_homepage.this, Petpricemakeactivity.class);
                startActivity(intent);
            }
        });

    }
}