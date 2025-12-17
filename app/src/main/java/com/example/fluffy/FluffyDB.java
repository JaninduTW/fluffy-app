package com.example.fluffy;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.graphics.Bitmap;

import androidx.annotation.Nullable;

import java.io.ByteArrayOutputStream;

public class FluffyDB extends SQLiteOpenHelper {

    //Database Creation

    public static final String DBName="FluffyDB";

    //Tables Creations

    public static  final String TBLAccounts="TBL1Accounts";

    public static  final String TBLPets = "TBL2Pets";

    public static  final String TBLRates = "TBL3Rates";
    public static  final String TBLTasks="TBL4Tasks";


    //Table's columns creations

    //************* TBL1Accounts *************//

    public static final String TBL1USERID = "id";
    public static final String TBL1NAME = "Name";
    public static final String TBL1USERNAME = "Username";
    public static final String TBL1ADDRESS = "Address";
    public static final String TBL1CONTACT = "Contact";
    public static final String TBL1PASSWORD = "Password";
    public static final String TBL1ROLE = "UserRole";
    public static final String TBL1USERIMAGE = "UserImage";

    //************* TBL1Accounts *************//

    //************* TBL2Pets *************//

    private static final String TBL2PETID = "pet_id";
    private static final String TBL2PETNAME = "pet_name";
    private static final String TBL2PETAGE = "pet_age";
    private static final String TBL2PETCOLOR = "pet_color";
    private static final String TBL2PETSEX = "pet_sex";
    private static final String TBL2PETCATEGORY = "pet_category";
    private static final String TBL2PETBREED = "pet_breed";
    private static final String TBL2OWNEREMAIL ="owner_email";
    public static final String TBL2PETIMAGE = "pet_image";

    //*************  TBL2Pets *************//


    //************* TBL3Rates *************//

    private static final String TBL3RATEID = "rate_id";
    private static final String TBL3PETCATEGORY = "pet_category";
    private static final String TBL3PETBREED = "pet_breed";

    private static final String TBL3PETRATE = "pet_rate";
    public static final String TBL3PETIMAGE = "pet_rate_image";

    //************* TBL3Rates *************//

    //*************  TBL4Tasks  *************//

    private static final String TBL4TASK_ID = "Task_id";
    private static final String TBL4PETNAME = "Pet Name";
    private static final String TBL4OWNERNAME = "Owner Name";
    private static final String TBL4CAREGIVERNAME = "Caregiver Name";
    public static final String TBL4PETIMAGE = "PetImage";
    public static final String TBL4STATUS = "Status";

    //*************  TBL4Tasks *************//



    // SQL query to create the TBLPets
    private static final String CREATE_TBLPets =
            "CREATE TABLE " + TBLPets + " (" +
                    TBL2PETID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    TBL2PETNAME + " TEXT, " +
                    TBL2PETAGE + " INTEGER, " +
                    TBL2PETCOLOR + " TEXT, " +
                    TBL2PETSEX + " TEXT, " +
                    TBL2PETBREED + " TEXT, " +
                    TBL2PETCATEGORY + " TEXT, " +
                    TBL2OWNEREMAIL + " TEXT, " +
                    TBL2PETIMAGE + " BLOB" +
                    ")";

    // SQL query to create the TBLAccounts
    private static final String CREATE_TBLAccounts =
            "CREATE TABLE " + TBLAccounts + "(" +
                    TBL1USERID + " INTEGER PRIMARY KEY AUTOINCREMENT," +
                    TBL1NAME + " TEXT," +
                    TBL1USERNAME + " TEXT UNIQUE," +
                    TBL1ADDRESS + " TEXT," +
                    TBL1CONTACT + " TEXT," +
                    TBL1PASSWORD + " TEXT," +
                    TBL1ROLE + " TEXT," +
                    TBL1USERIMAGE + " BLOB" +
                    ")";

    // SQL query to create the TBLRates
    private static final String CREATE_TBLRates=
            "CREATE TABLE " + TBLRates + " (" +
                    TBL3RATEID + " INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    TBL3PETCATEGORY + " TEXT, " +
                    TBL3PETBREED + " TEXT, " +
                    TBL3PETRATE + " TEXT, " +
                    TBL3PETIMAGE + " BLOB" +
                    ")";

    //TBL4Tasks
    private static final String CREATE_TBLTasks =
            "CREATE TABLE " + TBLTasks + " ( " +
                    TBL4TASK_ID + "INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    TBL4PETNAME + "TEXT," +
                    TBL4OWNERNAME + "TEXT, " +
                    TBL4CAREGIVERNAME + "TEXT, " +
                    TBL4STATUS + "TEXT, " +
                    TBL4PETIMAGE + "BLOB" +
                    ")";


    public FluffyDB(@Nullable Context context) {
        super(context, DBName, null, 1);
        SQLiteDatabase db=this.getWritableDatabase();
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_TBLAccounts);
        db.execSQL(CREATE_TBLPets);
        db.execSQL(CREATE_TBLRates);
        db.execSQL(CREATE_TBLTasks);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS "+TBLAccounts);
        db.execSQL("DROP TABLE IF EXISTS "+TBLPets);
        db.execSQL("DROP TABLE IF EXISTS "+TBLRates);
        db.execSQL("DROP TABLE IF EXISTS "+TBLTasks);
        onCreate(db);
    }

    //Users functions

    //Add User
    public boolean registerUser(String name, String email, String address, String contact, String password, String accountType, Bitmap userpropic) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL1NAME, name);
        values.put(TBL1USERNAME, email);
        values.put(TBL1ADDRESS, address);
        values.put(TBL1CONTACT, contact);
        values.put(TBL1PASSWORD, password);
        values.put(TBL1ROLE, accountType);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        userpropic.compress(Bitmap.CompressFormat.PNG, 100, baos);
        byte[] buffer = baos.toByteArray();
        values.put(TBL1USERIMAGE, buffer);


        long result = db.insert(TBLAccounts, null, values);
        return result != -1;
    }

    //Check User
    public boolean checkUserEmail(String email) {
        SQLiteDatabase db = this.getWritableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TBLAccounts + " WHERE " + TBL1USERNAME + " = ?", new String[]{email});

        int cursorCount = cursor.getCount();
        cursor.close();
        return cursorCount > 0;
    }

    //Login User
    public boolean loginUser(String email, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {TBL1USERID, TBL1ROLE};
        String selection = TBL1USERNAME + " = ? AND " + TBL1PASSWORD + " = ?";
        String[] selectionArgs = {email, password};

        Cursor cursor = db.query(
                TBLAccounts,
                columns,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        boolean result = cursor.getCount() > 0;
        cursor.close();
        return result;
    }

    //Admin Check
    public boolean checkAdminCredentials(String email, String password) {
        String adminEmail = "admin";
        String adminPassword = "123";

        return email.equals(adminEmail) && password.equals(adminPassword);
    }


    //Get User Role
    @SuppressLint("Range")
    public String getAccountType(String email) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {TBL1ROLE};
        String selection = TBL1USERNAME + " = ?";
        String[] selectionArgs = {email};

        Cursor cursor = db.query(
                TBLAccounts,
                columns,
                selection,
                selectionArgs,
                null,
                null,
                null
        );

        String accountType = "";
        if (cursor != null && cursor.moveToFirst()) {
            accountType = cursor.getString(cursor.getColumnIndex(TBL1ROLE));
            cursor.close();
        }

        return accountType;
    }

    //Pet functions

    //Add Pets
    public boolean addnewpet(String petname, String petage, String petcolor, String petsex, String petbreed, String petcategory, String owneremail, Bitmap petpic) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL2PETNAME, petname);
        values.put(TBL2PETAGE, petage);
        values.put(TBL2PETCOLOR, petcolor);
        values.put(TBL2PETSEX,petsex);
        values.put(TBL2PETCATEGORY,petcategory);
        values.put(TBL2PETBREED, petbreed);
        values.put(TBL2OWNEREMAIL, owneremail);



        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        petpic.compress(Bitmap.CompressFormat.PNG, 100, baos);
        byte[] buffer = baos.toByteArray();
        values.put(TBL2PETIMAGE, buffer);



        long result = db.insert(TBLPets, null, values);
        if (result == -1) {
            return false;
        } else {
            return true;
        }
    }

    // Get Pet Data
    public Cursor getdata(){
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "SELECT * FROM " + TBLPets ;
        return db.rawQuery(query, null);

    }

    public Cursor getAllPetsByName(String petName) {
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "SELECT * FROM " + TBLPets ;
        return db.rawQuery(query, null);
    }

    //Update Pets
    public boolean updatepet(String petname, String petage, String petcolor, String petsex, String petbreed, String petcategory, String owneremail, Bitmap petpic) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL2PETNAME, petname);
        values.put(TBL2PETAGE, petage);
        values.put(TBL2PETCOLOR, petcolor);
        values.put(TBL2PETSEX,  petsex);
        values.put(TBL2PETCATEGORY,petcategory);
        values.put(TBL2PETBREED, petbreed);
        values.put(TBL2OWNEREMAIL, owneremail);


        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        petpic.compress(Bitmap.CompressFormat.PNG, 100, baos);
        byte[] buffer = baos.toByteArray();
        values.put(TBL2PETIMAGE, buffer);


        String whereClause = TBL2OWNEREMAIL + "=?";
        String[] whereArgs = {String.valueOf(owneremail)};

        int rowsAffected = db.update(TBLPets, values, whereClause, whereArgs);

        return rowsAffected > 0;
    }


    //Delete Pets
    public boolean deletePet(String owneremail) {
        SQLiteDatabase db = this.getWritableDatabase();
        String whereClause = TBL2OWNEREMAIL + "=?";
        String[] whereArgs = {String.valueOf(owneremail)};

        int rowsDeleted = db.delete(TBLPets, whereClause, whereArgs);

        return rowsDeleted > 0;
    }


    //Pet_rate functions

    //Add Pet Rates
    public boolean addpetrate(String pcategory, String pbreed, String pprice,  Bitmap ppic) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL3PETCATEGORY, pcategory);
        values.put(TBL3PETBREED, pbreed);
        values.put(TBL3PETRATE, pprice);



        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ppic.compress(Bitmap.CompressFormat.PNG, 100, baos);
        byte[] buffer = baos.toByteArray();
        values.put( TBL3PETIMAGE, buffer);



        long insertrate = db.insert(TBLRates, null, values);
        if (insertrate == -1) {
            return false;
        } else {
            return true;
        }
    }

    //Get Pet Rate
    public Cursor getpetratedata(){
        SQLiteDatabase db = this.getWritableDatabase();
        String query = "SELECT * FROM " + TBLRates;
        return db.rawQuery(query, null);
    }

    //Update Pet Rates
    public boolean updatePetRate(String petCategory, String petBreed, String petRate, Bitmap petImage) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL3PETCATEGORY, petCategory);
        values.put(TBL3PETBREED, petBreed);
        values.put(TBL3PETRATE, petRate);

        if (petImage != null) {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            petImage.compress(Bitmap.CompressFormat.PNG, 100, baos);
            byte[] buffer = baos.toByteArray();
            values.put(TBL3PETIMAGE, buffer);
        }

        String whereClause = TBL3PETBREED + "=?";
        String[] whereArgs = {String.valueOf(petBreed)};

        int rowsAffected = db.update(TBLRates, values, whereClause, whereArgs);

        return rowsAffected > 0;
    }

    //Delete Pet Rates
    public boolean deleteRate(String rate) {
        SQLiteDatabase db = this.getWritableDatabase();
        String whereClause = TBL3PETRATE + "=?";
        String[] whereArgs = {String.valueOf(rate)};

        int rowsDeleted = db.delete(TBLRates, whereClause, whereArgs);

        return rowsDeleted > 0;
    }


    //Task functions

    //create task
    public boolean createTask(String petname, String ownername, String caregivername, String status, Bitmap petpropic) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL4PETNAME, petname);
        values.put(TBL4OWNERNAME, ownername);
        values.put(TBL4CAREGIVERNAME, caregivername);
        values.put(TBL4STATUS, status);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        petpropic.compress(Bitmap.CompressFormat.PNG, 100, baos);
        byte[] buffer = baos.toByteArray();
        values.put(TBL4PETIMAGE, buffer);


        long result = db.insert(TBLTasks, null, values);
        return result != -1;
    }

    //approve task
    public boolean approveTask(String approve){
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(TBL4STATUS,approve);

        long result = db.insert(TBLTasks,null,values);
        return  result!=-1;
    }


}
