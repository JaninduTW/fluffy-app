package com.example.fluffy;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Petpricemakeactivity extends AppCompatActivity {
     EditText petpricebox;
     RadioGroup chosepetcategory;
     Spinner chosebreed;
     ImageView btnpetpicrate;
    Bitmap ratepic;
    FluffyDB myDB;
    Button btnupdaterate,btndeleterate,btnaddrate;
    ArrayList<String> petcategory,petbreed,petrate;
    ArrayList<byte[]> petpic;
    RecyclerView viewpetrate;



    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_petpricemakeactivity);

        chosepetcategory =findViewById(R.id.pcchoise);
        chosebreed =findViewById(R.id.breedrate);
        btnpetpicrate = findViewById(R.id.picrate);
        myDB=new FluffyDB(this);
        btnaddrate = findViewById(R.id.addratebtn);
        petpricebox=findViewById(R.id.ratebox);
        btnupdaterate = findViewById(R.id.rateupdatebtn);
        btndeleterate = findViewById(R.id.ratedeletebtn);
        viewpetrate = findViewById(R.id.petrateview);
        petcategory=new ArrayList<>();
        petbreed=new ArrayList<>();
        petrate=new ArrayList<>();
        petpic = new ArrayList<>();
        getIntentData();

        Petrateadapterclass rateadapter = new Petrateadapterclass(this, petcategory, petbreed, petrate, petpic);
        viewpetrate.setAdapter(rateadapter);
        viewpetrate.setLayoutManager(new LinearLayoutManager(this));
        displaypetratedata();




        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.ratebreed, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        chosebreed.setAdapter(adapter);

        btnaddrate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String petprice = petpricebox.getText().toString().trim();
                String petbreedselect = chosebreed.getSelectedItem().toString();


                // Get the selected account type from the radio group
                int selectedRadioButtonId = chosepetcategory.getCheckedRadioButtonId();
                RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
                String petcategory = selectedRadioButton.getText().toString();


                boolean successinsert = myDB.addpetrate(petcategory,petbreedselect,petprice, ratepic);


                if (successinsert) {
                    Toast.makeText(Petpricemakeactivity.this, "Pet added succesfully", Toast.LENGTH_SHORT).show();
                    // Redirect to login or perform other actions
                } else {
                    Toast.makeText(Petpricemakeactivity.this, "Pet added failed", Toast.LENGTH_SHORT).show();
                }
            }
        });
        btnpetpicrate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent photoPickerIntent = new Intent(Intent.ACTION_PICK);
                photoPickerIntent.setType("image/*");
                startActivityForResult(photoPickerIntent, 2);
            }
        });

        btnupdaterate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String petprice = petpricebox.getText().toString().trim();
                String petbreedselect = chosebreed.getSelectedItem().toString();


                // Get the selected account type from the radio group
                int selectedRadioButtonId = chosepetcategory.getCheckedRadioButtonId();
                RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
                String petcategory = selectedRadioButton.getText().toString();



                boolean successupdate = myDB.updatePetRate(petcategory,petbreedselect,petprice, ratepic);
//                Toast.makeText(Petpricemakeactivity.this, "hi", Toast.LENGTH_SHORT).show();


                if (successupdate) {
                    Toast.makeText(Petpricemakeactivity.this, "Pet update succsesfully", Toast.LENGTH_SHORT).show();
                    // Redirect to login or perform other actions
                } else {
                    Toast.makeText(Petpricemakeactivity.this, "Pet update failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        btndeleterate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String petbreed=petpricebox.getText().toString();


                boolean successdelete=myDB.deleteRate(petbreed);
                if(successdelete==true)
                {
                    Toast.makeText(Petpricemakeactivity.this, "Delete success", Toast.LENGTH_SHORT).show();
                }else
                {
                    Toast.makeText(Petpricemakeactivity.this, "Delete faild", Toast.LENGTH_SHORT).show();
                }
            }
        });




    }
    void getIntentData() {
        // Retrieve data from the intent
        String petCategory = getIntent().getStringExtra("petCategory");
        String petBreed = getIntent().getStringExtra("petBreed");
        String petRate = getIntent().getStringExtra("petRate");
        byte[] petPic = getIntent().getByteArrayExtra("petPic");

        // Set the data to the corresponding views or fields
        // For example:
        petpricebox.setText(petRate);

    }
    private void displaypetratedata() {
        Cursor cursor=myDB.getpetratedata();
        if(cursor.getCount()==0)
        {
            Toast.makeText(Petpricemakeactivity.this, "No Entry Exists", Toast.LENGTH_SHORT).show();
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


    protected void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 2:
                if (resultCode == RESULT_OK) {
                    Uri choosenImage = data.getData();
                    if (choosenImage != null) {
                        ratepic = decodeUri(choosenImage, 400);
                        btnpetpicrate.setImageBitmap(ratepic);
                    }
                }
        }
    }
    protected Bitmap decodeUri(Uri selectedImage, int REQUIRED_SIZE) {
        try {
            // Decode image size
            BitmapFactory.Options o = new BitmapFactory.Options();
            o.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(getContentResolver().openInputStream(selectedImage), null, o);
            // The new size we want to scale to
            // final int REQUIRED_SIZE =  size;
            // Find the correct scale value. It should be the power of 2.
            int width_tmp = o.outWidth, height_tmp = o.outHeight;
            int scale = 1;
            while (true) {
                if (width_tmp / 2 < REQUIRED_SIZE
                        || height_tmp / 2 < REQUIRED_SIZE) {
                    break;
                }
                width_tmp /= 2;
                height_tmp /= 2;
                scale *= 2;
            }
            // Decode with inSampleSize
            BitmapFactory.Options o2 = new BitmapFactory.Options();
            o2.inSampleSize = scale;
            return BitmapFactory.decodeStream(getContentResolver().openInputStream(selectedImage), null, o2);
        }
        catch (Exception e){
            e.printStackTrace();
        }
        return null;
    }

}