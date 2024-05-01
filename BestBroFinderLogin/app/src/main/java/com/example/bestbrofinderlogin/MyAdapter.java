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

    @Override
    public void onBindViewHolder(@NonNull  MyViewHolder holder, int position) {
        holder.nameView.setText(userDataNotificationPages.get(position).getName());
        holder.emailView.setText(userDataNotificationPages.get(position).getEmail());
        holder.imageView.setImageResource(userDataNotificationPages.get(position).getImage());
    }

    @Override
    public int getItemCount() {
        return userDataNotificationPages.size();
    }
}
