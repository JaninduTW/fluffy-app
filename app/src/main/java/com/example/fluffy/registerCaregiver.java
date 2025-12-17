package com.example.fluffy;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

public class registerCaregiver extends AppCompatActivity {

    //Declaring Variables
    FluffyDB myDB;
//    PublicVars Pvars;
    TextView back2Login;

    EditText name2Txt;
    EditText email2Txt;
    EditText contact2Txt;
    EditText address2Txt;
    EditText password3Txt;
    EditText passwordcon2Txt;

    Button btnReg2;

    ImageView btnaddprofilepic2;

    Bitmap carepropic2;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_register_caregiver);

        myDB=new FluffyDB(this);

        //Casting Variables
        back2Login = findViewById(R.id.loginBack2);

        name2Txt = findViewById(R.id.txtName2);
        email2Txt = findViewById(R.id.txtEmail2);
        contact2Txt = findViewById(R.id.txtContact2);
        address2Txt = findViewById(R.id.txtAddress2);
        password3Txt = findViewById(R.id.txtPassword3);
        passwordcon2Txt = findViewById(R.id.txtPasswordcon2);

        btnReg2 = findViewById(R.id.regBtn2);

        btnaddprofilepic2 = findViewById(R.id.addprofilepic2btn);

        //Operations
        back2Login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent frmloginback = new Intent(registerCaregiver.this,login.class);
                startActivity(frmloginback);
            }
        });

        btnReg2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = name2Txt.getText().toString().trim();
                String email = email2Txt.getText().toString().trim();
                String address = address2Txt.getText().toString().trim();
                String contact = contact2Txt.getText().toString().trim();
                String password = password3Txt.getText().toString().trim();

                if (name2Txt.getText().toString().isEmpty() || email2Txt.getText().toString().isEmpty() || contact2Txt.getText().toString().isEmpty() || address2Txt.getText().toString().isEmpty() || password3Txt.getText().toString().isEmpty() || passwordcon2Txt.getText().toString().isEmpty()) {
                    Toast.makeText(registerCaregiver.this, "Please fill all fields to register", Toast.LENGTH_SHORT).show();
                } else {
                    //Checking whether password equals confirm password
                    if (password3Txt.getText().toString().equals(passwordcon2Txt.getText().toString())) {
                         if(myDB.checkUserEmail(email)){
                             Toast.makeText(registerCaregiver.this, "Sorry! This email is already registered.", Toast.LENGTH_SHORT).show();
                         }
                         else {
                             //Feeding database
                             boolean iscaregiverAdd = myDB.registerUser(name2Txt.getText().toString(), email2Txt.getText().toString(), contact2Txt.getText().toString(), address2Txt.getText().toString(), password3Txt.getText().toString(), "Pet Caregiver", carepropic2 );
                             //Checking whether the feeding is successful
                             if (iscaregiverAdd) {
                                 showWelcomeMessage("Hello " + name2Txt.getText().toString() + " !", "Welcome " + name2Txt.getText().toString() + " Welcome to Fluffy!");
                                 clearAll();
                                 Intent backtologin = new Intent(registerCaregiver.this, login.class);
                                 startActivity(backtologin);
                             } else {
                                 Toast.makeText(registerCaregiver.this, "Sorry Your account not successfully created!\nTry Again.", Toast.LENGTH_LONG).show();
                             }
                         }
                    } else {
                        Toast.makeText(registerCaregiver.this, "Please check your password again!", Toast.LENGTH_LONG).show();
                    }
                }
            }
        });

        btnaddprofilepic2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent photoPickerIntent = new Intent(Intent.ACTION_PICK);
                photoPickerIntent.setType("image/*");
                startActivityForResult(photoPickerIntent, 2);
            }
        });

    }
    public void clearAll()
    {
        name2Txt.setText("");
        email2Txt.setText("");
        contact2Txt.setText("");
        address2Txt.setText("");
        password3Txt.setText("");
        passwordcon2Txt.setText("");
    }
    public void showWelcomeMessage(String title,String msg)
    {
        AlertDialog.Builder builder=new AlertDialog.Builder(this);
        builder.setCancelable(true);
        builder.setTitle(title);
        builder.setMessage(msg);
        builder.show();
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data)
    {
        super.onActivityResult(requestCode, resultCode, data);
        switch (requestCode) {
            case 2:
                if (resultCode == RESULT_OK) {
                    Uri choosenImage = data.getData();
                    if (choosenImage != null) {
                        carepropic2 = decodeUri(choosenImage, 400);
                        btnaddprofilepic2.setImageBitmap(carepropic2);
                    }
                }
        }
    }
    public Bitmap decodeUri(Uri selectedImage, int REQUIRED_SIZE) {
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