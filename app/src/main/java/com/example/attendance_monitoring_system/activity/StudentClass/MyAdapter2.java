package com.example.attendance_monitoring_system.activity.StudentClass;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.attendance_monitoring_system.R;

import java.util.ArrayList;

public class MyAdapter2 extends RecyclerView.Adapter<MyAdapter2.ViewHolder> {
    Context context;
    private ArrayList<Students> arrayList2 = new ArrayList<>();

    public MyAdapter2(Context context, ArrayList<Students> arrayList2) {
        this.context = context;
        this.arrayList2 = arrayList2;
    }

    public static class ViewHolder extends RecyclerView.ViewHolder{
        TextView name, email, section;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textView1);
            email = itemView.findViewById(R.id.textView2);
            section = itemView.findViewById(R.id.textView3);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.student_item, parent, false);
        MyAdapter2.ViewHolder viewHolder = new MyAdapter2.ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Students student = arrayList2.get(position);
        holder.name.setText(student.getName());
        holder.email.setText(student.getEmail());
        holder.section.setText(student.getSection());

    }

    @Override
    public int getItemCount() {
        return arrayList2.size();
    }
    public void filterList(ArrayList<Students> filteredList){
        arrayList2 = filteredList;
        notifyDataSetChanged();

    }
}
