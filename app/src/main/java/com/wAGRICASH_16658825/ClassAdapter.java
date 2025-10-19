package com.wAGRICASH_16658825;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ClassAdapter extends RecyclerView.Adapter<ClassAdapter.ClassViewHolder> {

    private List<Class> classList;

    public ClassAdapter(List<Class> classList) {
        this.classList = classList;
    }

    @NonNull
    @Override
    public ClassViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.class_item, parent, false);
        return new ClassViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ClassViewHolder holder, int position) {
        Class currentClass = classList.get(position);
        holder.name.setText(currentClass.getName());
        holder.time.setText(currentClass.getTime());
        holder.room.setText(currentClass.getRoom());
    }

    @Override
    public int getItemCount() {
        return classList.size();
    }

    public static class ClassViewHolder extends RecyclerView.ViewHolder {
        TextView name, time, room;

        public ClassViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.class_name);
            time = itemView.findViewById(R.id.class_time);
            room = itemView.findViewById(R.id.class_room);
        }
    }
}
