package com.example.fluffy;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class Petrateadapterclass extends RecyclerView.Adapter<Petrateadapterclass.Myviewholder2> {
    Context context;
     ArrayList petcategory,petbreed,petrate;
     ArrayList<byte[]> petpic;
    int position;


    public Petrateadapterclass(Context context, ArrayList petcategory, ArrayList petbreed, ArrayList petrate, ArrayList<byte[]> petpic) {
        this.context = context;
        this.petcategory = petcategory;
        this.petbreed = petbreed;
        this.petrate = petrate;
        this.petpic = petpic;

    }

    @NonNull
    @Override

    public Myviewholder2 onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v= LayoutInflater.from(context).inflate(R.layout.petratedata,parent,false);
        return new Myviewholder2(v);
    }

    @Override
    public void onBindViewHolder(@NonNull Myviewholder2 holder, @SuppressLint("RecyclerView") int position) {
        this.position=position;
        holder.petcategory.setText(String.valueOf(petcategory.get(position)));
        holder.petbreed.setText(String.valueOf(petbreed.get(position)));
        holder.petrate.setText(String.valueOf(petrate.get(position)));

        byte[] imageData = petpic.get(position);
        Bitmap bitmap = BitmapFactory.decodeByteArray(imageData, 0, imageData.length);
        holder.petpic.setImageBitmap(bitmap);

        holder.linearLayoutrate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Handle click event here, you can pass the data to the activity

                String selectedPetRate = (String) petrate.get(position);


                // Example: You can start a new activity and pass the data using Intent
                Intent intent = new Intent(context, Petpricemakeactivity.class);
                intent.putExtra("petRate", selectedPetRate);
                context.startActivity(intent);
            }
        });



    }

    @Override
    public int getItemCount() {

       return petcategory.size();
    }

    public class Myviewholder2 extends RecyclerView.ViewHolder {
        TextView petcategory,petbreed,petrate;
        ImageView petpic;
        LinearLayout linearLayoutrate;
        public Myviewholder2(@NonNull View itemView) {
            super(itemView);
            petcategory=itemView.findViewById(R.id.petcategoryview);
            petbreed=itemView.findViewById(R.id.petbreedview);
            petrate=itemView.findViewById(R.id.petrateview);
            petpic = itemView.findViewById(R.id.imgpet);
            linearLayoutrate= itemView.findViewById(R.id.ratelid);
        }
    }
}
