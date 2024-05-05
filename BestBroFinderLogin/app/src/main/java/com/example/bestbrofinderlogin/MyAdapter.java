package com.example.bestbrofinderlogin;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import java.util.List;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

public class MyAdapter extends RecyclerView.Adapter<MyViewHolder> {


    Context context;
    List<userDataNotificationPage> userDataNotificationPages;

    public MyAdapter(Context context, List<userDataNotificationPage> userDataNotificationPages) {
        this.context = context;
        this.userDataNotificationPages = userDataNotificationPages;
    }

    @NonNull
    @Override
    public MyViewHolder onCreateViewHolder(@NonNull  ViewGroup parent, int viewType) {
        return new MyViewHolder(LayoutInflater.from(context).inflate(R.layout.item_view,parent,false));
    }

    // Updates each individuals first name and phone number in notification screen
    @Override
    public void onBindViewHolder(@NonNull  MyViewHolder holder, int position) {
        holder.firstName.setText(userDataNotificationPages.get(position).getFirstName());
        holder.phoneNumber.setText(userDataNotificationPages.get(position).getPhoneNumber());
    }

    @Override
    public int getItemCount() {
        return userDataNotificationPages.size();
    }
}
