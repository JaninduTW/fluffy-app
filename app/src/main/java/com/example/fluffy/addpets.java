package com.example.fluffy;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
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
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import com.google.android.material.bottomnavigation.BottomNavigationView;

public class addpets extends AppCompatActivity {

    EditText petowneremailTxt, petnameTxt, petageTxt, petcolorTxt;

    RadioGroup catRadiogroup, sexRadiogroup;

    Spinner breedSpinner;

    ImageView petImage;

    FluffyDB myDB;

    Bitmap petPicture;

    Button petaddBtn;

//    BottomNavigationView bottomNavigationView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_addpets);

        petowneremailTxt = findViewById(R.id.txtPetowneremail);
        petnameTxt = findViewById(R.id.txtPetname);
        petageTxt = findViewById(R.id.txtPetage);
        petcolorTxt = findViewById(R.id.txtPetcolor);

        catRadiogroup = findViewById(R.id.radiogroupCat);
        sexRadiogroup = findViewById(R.id.radiogroupSex);

        breedSpinner = findViewById(R.id.spinnerBreed);

        petImage = findViewById(R.id.imagePet);

        petaddBtn = findViewById(R.id.btnPetadd);

        myDB=new FluffyDB(this);

        getIntentDatapet();

        // Populate the breed spinner with dummy data (replace with your own data)
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.breed, android.R.layout.simple_spinner_item);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        breedSpinner.setAdapter(adapter);

        petaddBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String petname = petnameTxt.getText().toString().trim();
                String petage = petageTxt.getText().toString().trim();
                String petcolor = petcolorTxt.getText().toString().trim();
                String selectedValue = breedSpinner.getSelectedItem().toString();
                String owneremail = petowneremailTxt.getText().toString();



                // Get the selected account type from the radio group
                int selectedRadioButtonId = sexRadiogroup.getCheckedRadioButtonId();
                RadioButton selectedRadioButton = findViewById(selectedRadioButtonId);
                String petsex = selectedRadioButton.getText().toString();

                int selectedRadioButtonIdnew = catRadiogroup.getCheckedRadioButtonId();
                RadioButton selectedRadioButtonnew = findViewById(selectedRadioButtonIdnew);
                String petcategory = selectedRadioButtonnew.getText().toString();



                boolean success = myDB.addnewpet(petname, petage, petcolor, petsex, selectedValue, petcategory,owneremail, petPicture);


                if (success) {
                    Toast.makeText(addpets.this, "Pet added succesfully", Toast.LENGTH_SHORT).show();
                    // Redirect to login or perform other actions
                } else {
                    Toast.makeText(addpets.this, "Pet added failed", Toast.LENGTH_SHORT).show();
                }
            }
        });

        petImage.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent photoPickerIntent = new Intent(Intent.ACTION_PICK);
                photoPickerIntent.setType("image/*");
                startActivityForResult(photoPickerIntent, 2);
            }
        });


//
//        bottomNavigationView=findViewById(R.id.bottomnavigationview);
//        bottomNavigationView.setSelectedItemId(R.id.info);
//
//        bottomNavigationView.setOnItemSelectedListener(item -> {
//            if (item.getItemId() == R.id.home)
//            {
//                startActivity(new Intent(getApplicationContext(), Petownerhomeactivity.class));
//                return true;
//            }else if(item.getItemId() == R.id.info)
//            {
//
//                return true;
//            }else if(item.getItemId() == R.id.profile)
//            {
//                startActivity(new Intent(getApplicationContext(), Petownerprofileactivity.class));
//                return true;
//            }else {
//                return false;
//            }
//
//        });




    }
    protected void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 2:
                if (resultCode == RESULT_OK) {
                    Uri choosenImage = data.getData();
                    if (choosenImage != null) {
                        petPicture = decodeUri(choosenImage, 400);
                        petImage.setImageBitmap(petPicture);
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



    void getIntentDatapet() {
        // Retrieve data from the intent


        String petName = getIntent().getStringExtra("petname");
        String petAge = getIntent().getStringExtra("petage");
        String petColor = getIntent().getStringExtra("petcolor");
        String petEmail = getIntent().getStringExtra("owneremail");


        // Set the data to the corresponding views or fields
        // For example:
        petnameTxt.setText(petName);
        petageTxt.setText(petAge);
        petcolorTxt.setText(petColor);
        petowneremailTxt.setText(petEmail);

    }

}