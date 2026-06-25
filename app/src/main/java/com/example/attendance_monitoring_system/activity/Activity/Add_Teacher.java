package com.example.attendance_monitoring_system.activity.Activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;
import com.example.attendance_monitoring_system.activity.TeacherClass.HelperClass;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

public class Add_Teacher extends AppCompatActivity {
    TextInputEditText teacher_name, teacher_email, teacher_username, teacher_pass;
    AutoCompleteTextView teacher_course;
    Button add_btn;
    FirebaseDatabase database, database2;
    DatabaseReference reference, reference2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_teacher);
        teacher_name = findViewById(R.id.teacher_name);
        teacher_email = findViewById(R.id.teacher_email);
        teacher_username = findViewById(R.id.teacher_username);
        teacher_pass = findViewById(R.id.teacher_pass);
        teacher_course = findViewById(R.id.teacher_course);
        add_btn = findViewById(R.id.add_btn);

        String[] item_course = {"PHYSED11", "GERPH01X", "GEUTS01X", "GEPCM01X", "CCINCOML", "CCPRGG1L", "CCOBJPGL", "CCDISTR1", "CTHASOPL", "CCPRGG2L"};
        ArrayAdapter<String> adapter_course = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, item_course);
        teacher_course.setAdapter(adapter_course);

        add_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                database = FirebaseDatabase.getInstance();
                reference = database.getReference("Teachers");
                database2 = FirebaseDatabase.getInstance();
                reference2 = database2.getReference("Course");
                String name = teacher_name.getText().toString();
                String email = teacher_email.getText().toString();
                String username = teacher_username.getText().toString();
                String pass = teacher_pass.getText().toString();
                String course = teacher_course.getText().toString();
                Query checkCourseFromDB = reference2.orderByKey().equalTo(course);

                if (name.equals("") || email.equals("") || username.equals("") || pass.equals("") || course.equals("")) {
                    Toast.makeText(getApplicationContext(), "Enter all fields!", Toast.LENGTH_SHORT).show();
                } else if(name.length() <= 10){
                    Toast.makeText(Add_Teacher.this, "Name must be more than 10 characters", Toast.LENGTH_SHORT).show();
                } else if(username.length() <= 5){
                    Toast.makeText(Add_Teacher.this, "Username must be more than 5 characters", Toast.LENGTH_SHORT).show();
                } else if(pass.length() <= 5){
                    Toast.makeText(Add_Teacher.this, "Password must be more than 5 characters", Toast.LENGTH_SHORT).show();
                } else if(!email.contains("faculty.nu-moa.edu.ph")){
                    Toast.makeText(getApplicationContext(), "Invalid Email!", Toast.LENGTH_SHORT).show();
                }else {
                    checkCourseFromDB.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists()) {
                                Toast.makeText(getApplicationContext(), "There is already a teacher allotted for this course", Toast.LENGTH_SHORT).show();
                            } else {
                                HelperClass helperClass = new HelperClass(name, email, username, pass, course);
                                reference.child(username).setValue(helperClass);
                                reference2.child(course).setValue(true);
                                Toast.makeText(Add_Teacher.this, "Teacher Successfully Added!", Toast.LENGTH_SHORT).show();
                                teacher_name.setText("");
                                teacher_email.setText("");
                                teacher_username.setText("");
                                teacher_pass.setText("");
                                teacher_course.setText("");
                            }
                        }
                        @Override
                        public void onCancelled(@NonNull DatabaseError databaseError) {
                            // Handle errors
                        }
                    });
                }
            }
        });
    }
}


