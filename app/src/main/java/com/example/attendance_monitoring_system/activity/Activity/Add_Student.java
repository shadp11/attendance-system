package com.example.attendance_monitoring_system.activity.Activity;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import com.example.attendance_monitoring_system.activity.StudentClass.HelperClass2;

public class Add_Student extends AppCompatActivity {
    TextInputEditText student_name, student_email, student_pass;
    AutoCompleteTextView student_class;
    FirebaseDatabase database;
    DatabaseReference reference;
    Button add_btn;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        student_name = findViewById(R.id.student_name);
        student_email = findViewById(R.id.student_email);
        student_pass = findViewById(R.id.student_pass);
        student_class = findViewById(R.id.student_class);
        add_btn = findViewById(R.id.add_btn);

        String[] item_class = {"INF221", "INF222", "INF223", "INF224", "INF225"};
        ArrayAdapter<String> adapter_role = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, item_class);
        student_class.setAdapter(adapter_role);

        add_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                database = FirebaseDatabase.getInstance();
                reference = database.getReference("Students");
                String name = student_name.getText().toString();
                String email = student_email.getText().toString();
                String pass = student_pass.getText().toString();
                String section = student_class.getText().toString();


                if (name.equals("") || email.equals("") || pass.equals("") || section.equals("")) {
                    Toast.makeText(getApplicationContext(), "Enter all fields!", Toast.LENGTH_SHORT).show();
                } else if(name.length() <= 10){
                    Toast.makeText(Add_Student.this, "Name must be more than 10 characters", Toast.LENGTH_SHORT).show();
                } else if(pass.length() <= 5){
                    Toast.makeText(Add_Student.this, "Password must be more than 5 characters", Toast.LENGTH_SHORT).show();
                } else if(!email.contains("students.nu-moa.edu.ph")){
                    Toast.makeText(getApplicationContext(), "Invalid Email!", Toast.LENGTH_SHORT).show();
                } else {
                    HelperClass2 helperClass = new HelperClass2(name, email, pass, section);
                    reference.child(name).setValue(helperClass);
                    Toast.makeText(getApplicationContext(), "Student Successfully Added!", Toast.LENGTH_SHORT).show();

                    // To add the students in Class collection in realtime database
                    if(student_class.getText().toString().equals("INF221")){
                        String students = student_name.getText().toString();
                        database = FirebaseDatabase.getInstance();
                        reference = database.getReference("Class").child("INF221");
                        reference.child(students).setValue(true);
                    }else if (student_class.getText().toString().equals("INF222")){
                        String students = student_name.getText().toString();
                        database = FirebaseDatabase.getInstance();
                        reference = database.getReference("Class").child("INF222");
                        reference.child(students).setValue(true);
                    } else if (student_class.getText().toString().equals("INF223")){
                        String students = student_name.getText().toString();
                        database = FirebaseDatabase.getInstance();
                        reference = database.getReference("Class").child("INF223");
                        reference.child(students).setValue(true);
                    } else if (student_class.getText().toString().equals("INF224")){
                        String students = student_name.getText().toString();
                        database = FirebaseDatabase.getInstance();
                        reference = database.getReference("Class").child("INF224");
                        reference.child(students).setValue(true);
                    } else if (student_class.getText().toString().equals("INF225")){
                        String students = student_name.getText().toString();
                        database = FirebaseDatabase.getInstance();
                        reference = database.getReference("Class").child("INF225");
                        reference.child(students).setValue(true);
                    }
                    student_name.setText("");
                    student_email.setText("");
                    student_class.setText("");
                    student_pass.setText("");
            }
            }
        });
    }}