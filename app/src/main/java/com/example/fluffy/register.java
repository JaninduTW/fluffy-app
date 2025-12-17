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

public class register extends AppCompatActivity {

    //Declaring Variables
    FluffyDB myDB;
//    PublicVars Pvars;
    Button btnReg;

    EditText nameTxt;
    EditText emailTxt;
    EditText contactTxt;
    EditText addressTxt;
    EditText password2Txt;
    EditText passwordconTxt;

    TextView backLogin;
    ImageView btnaddprofilepic;
    Bitmap userpropic;

    @SuppressLint({"WrongViewCast", "MissingInflatedId"})
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        requestWindowFeature(Window.FEATURE_NO_TITLE);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        setContentView(R.layout.activity_register);

        myDB=new FluffyDB(this);


        //Casting Variables
        nameTxt = findViewById(R.id.txtName);
        emailTxt = findViewById(R.id.txtEmail);
        contactTxt = findViewById(R.id.txtContact);
        addressTxt = findViewById(R.id.txtAddress);
        password2Txt = findViewById(R.id.txtPassword2);
        passwordconTxt = findViewById(R.id.txtPasswordcon);
        btnReg = findViewById(R.id.regBtn);
        backLogin = findViewById(R.id.loginBack2);

        btnaddprofilepic = findViewById(R.id.addprofilepicbtn);

        //Operations
        backLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent frmloginback = new Intent(register.this,login.class);
                startActivity(frmloginback);
            }
        });
        btnReg.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String name = nameTxt.getText().toString().trim();
                String email = emailTxt.getText().toString().trim();
                String address = addressTxt.getText().toString().trim();
                String contact = contactTxt.getText().toString().trim();
                String password = password2Txt.getText().toString().trim();
                String passwordcon = passwordconTxt.getText().toString().trim();



                if(nameTxt.getText().toString().isEmpty() || emailTxt.getText().toString().isEmpty() || contactTxt.getText().toString().isEmpty() || addressTxt.getText().toString().isEmpty() || password2Txt.getText().toString().isEmpty() || passwordconTxt.getText().toString().isEmpty())
                {
                    Toast.makeText(register.this, "Please fill all fields to register", Toast.LENGTH_SHORT).show();
                }
                else {
                    //Checking whether password equals confirm password
                    if (password2Txt.getText().toString().equals(passwordconTxt.getText().toString())) {

                        if(myDB.checkUserEmail(email)) {
                            Toast.makeText(register.this, "Sorry! This email is already registered.", Toast.LENGTH_SHORT).show();
                        }
                        else {

                            //Feeding database

                            boolean iscustomerAdd = myDB.registerUser(name, email, address, contact, password, "Pet Owner",userpropic);

                            //Checking whether the feeding is successful
                            if (iscustomerAdd) {
                                showWelcomeMessage("Hello " + nameTxt.getText().toString() + " !", "Welcome " + nameTxt.getText().toString() + " Welcome to Fluffy!");
                                clearAll();
                                Intent backtologin = new Intent(register.this, login.class);
                                startActivity(backtologin);
                            } else {
                                Toast.makeText(register.this, "Sorry Your account not successfully created!\nTry Again.", Toast.LENGTH_LONG).show();
                            }
                        }
                    } else {
                        Toast.makeText(register.this, "Please check the password you have entered!", Toast.LENGTH_LONG).show();
                    }
                }

            }
        });

        btnaddprofilepic.setOnClickListener(new View.OnClickListener() {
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
        nameTxt.setText("");
        emailTxt.setText("");
        contactTxt.setText("");
        addressTxt.setText("");
        password2Txt.setText("");
        passwordconTxt.setText("");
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
                        userpropic = decodeUri(choosenImage, 400);
                        btnaddprofilepic.setImageBitmap(userpropic);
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