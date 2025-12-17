package com.example.fluffy;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.database.Cursor;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;

public class mypets extends AppCompatActivity {

    FloatingActionButton btnFloat;

    ArrayList<String> petcategory,petbreed,petrate;
    ArrayList<byte[]> petpic;
    RecyclerView viewMypets;
    FluffyDB myDB;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_mypets);

        petcategory=new ArrayList<>();
        petbreed=new ArrayList<>();
        petrate=new ArrayList<>();
        petpic = new ArrayList<>();
        viewMypets = findViewById(R.id.mypetsView);
        myDB=new FluffyDB(this);

        btnFloat = findViewById(R.id.floatBtn);

        Petrateadapterclass rateadapter = new Petrateadapterclass(this, petcategory, petbreed, petrate, petpic);
        viewMypets.setAdapter(rateadapter);
        viewMypets.setLayoutManager(new LinearLayoutManager(this));
        displaypetratedata();

        btnFloat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent addpet = new Intent(mypets.this,addpets.class);
                startActivity(addpet);
            }
        });
    }
    private void displaypetratedata() {
        Cursor cursor=myDB.getpetratedata();
        if(cursor.getCount()==0)
        {
            Toast.makeText(mypets.this, "No Entry Exists", Toast.LENGTH_SHORT).show();
            return;
        }else
        {
            while(cursor.moveToNext())
            {
                petcategory.add(cursor.getString(1));
                petbreed.add(cursor.getString(2));
                petrate.add(cursor.getString(3));
                petpic.add(cursor.getBlob(4));
            }
        }
    }
}