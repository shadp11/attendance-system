package com.example.attendance_monitoring_system.activity.Activity;

import static java.util.Locale.filter;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;
import com.example.attendance_monitoring_system.activity.StudentClass.Students;
import com.example.attendance_monitoring_system.activity.TeacherClass.MyAdapter;
import com.example.attendance_monitoring_system.activity.TeacherClass.Teacher;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class Teacher_List extends AppCompatActivity {

    RecyclerView recyclerView;
    DatabaseReference databaseReference;
    MyAdapter myAdapter;
    ArrayList<Teacher> arrayList;
    SearchView searchView;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.teacher_list);

        recyclerView = findViewById(R.id.teacherList);
        searchView = findViewById(R.id.searchview);
        searchView.clearFocus();

        databaseReference = FirebaseDatabase.getInstance().getReference("Teachers");
        recyclerView.setHasFixedSize(true);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        arrayList = new ArrayList<>();
        myAdapter = new MyAdapter(this, arrayList);
        recyclerView.setAdapter(myAdapter);

        searchView.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String query) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String newText) {
                filter(newText);
                return true;
            }
        });

        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    Teacher teacher = dataSnapshot.getValue(Teacher.class);
                    arrayList.add(teacher);
                }
                myAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });
    }

    private void filter(String newText) {
        ArrayList<Teacher> filteredist = new ArrayList<>();
        for (Teacher item : arrayList){
            if(item.getName().toLowerCase().contains(newText.toLowerCase())){
                filteredist.add(item);
            }
            myAdapter.filterList(filteredist);
        }
    }
}