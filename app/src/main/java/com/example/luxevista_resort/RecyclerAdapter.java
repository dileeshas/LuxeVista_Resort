package com.example.luxevista_resort;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class RecyclerAdapter extends RecyclerView.Adapter<RecyclerAdapter.RecyclerViewHolder> {

    Context context;
    ArrayList<RecyclerModel> modelArrayList;

    public RecyclerAdapter(Context context, ArrayList<RecyclerModel> modelArrayList) {
        this.context = context;
        this.modelArrayList = modelArrayList;
    }

    @NonNull
    @Override
    public RecyclerViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.recyclerview_item, parent, false);
        return new RecyclerViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RecyclerViewHolder holder, int position) {
        RecyclerModel recyclerModel = modelArrayList.get(position);

        holder.recycler_type.setText(recyclerModel.recycler_type);
        holder.recycler_img.setImageResource(recyclerModel.recycler_img);
        holder.recycler_description.setText(recyclerModel.recycler_description);
        holder.recycler_price.setText(recyclerModel.recycler_price);

        holder.bookingbtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                // Navigate to BookingActivity and pass room details
                Intent intent = new Intent(context, BookingActivity.class);
                intent.putExtra("roomType", recyclerModel.recycler_type);
                intent.putExtra("roomDescription", recyclerModel.recycler_description);
                intent.putExtra("roomPrice", recyclerModel.recycler_price);
                intent.putExtra("roomImage", recyclerModel.recycler_img);
                intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return modelArrayList.size();
    }

    public class RecyclerViewHolder extends RecyclerView.ViewHolder {
        ImageView recycler_img;
        TextView recycler_type;
        TextView recycler_description;
        TextView recycler_price;
        Button bookingbtn;

        public RecyclerViewHolder(@NonNull View itemView) {
            super(itemView);
            recycler_img = itemView.findViewById(R.id.recycler_img);
            recycler_type = itemView.findViewById(R.id.recycler_type);
            recycler_description = itemView.findViewById(R.id.recycler_description);
            recycler_price = itemView.findViewById(R.id.recycler_price);
            bookingbtn = itemView.findViewById(R.id.book);
        }
    }
}