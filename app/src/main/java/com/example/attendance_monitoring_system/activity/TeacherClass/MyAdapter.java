package com.example.attendance_monitoring_system.activity.TeacherClass;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.attendance_monitoring_system.R;
import com.example.attendance_monitoring_system.activity.StudentClass.Students;

import java.util.ArrayList;

public class MyAdapter extends RecyclerView.Adapter<MyAdapter.ViewHolder>{
    Context context;
    ArrayList<Teacher> arrayList = new ArrayList<>();

    public MyAdapter(Context context, ArrayList<Teacher> arrayList) {
        this.context = context;
        this.arrayList = arrayList;
    }
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView name, email, course;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.textView1);
            email = itemView.findViewById(R.id.textView2);
            course = itemView.findViewById(R.id.textView3);
        }
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.teacher_item, parent, false);
        ViewHolder viewHolder = new ViewHolder(view);
        return viewHolder;
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {

        Teacher teacher = arrayList.get(position);
        holder.name.setText(teacher.getName());
        holder.email.setText(teacher.getEmail());
        holder.course.setText(teacher.getCourse());
    }

    @Override
    public int getItemCount() {
        return arrayList.size();
    }
    public void filterList(ArrayList<Teacher> filteredList){
        arrayList = filteredList;
        notifyDataSetChanged();

    }
}
