package com.example.attendance_monitoring_system.activity.Activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.app.DatePickerDialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Calendar;

public class view_student_attendance extends AppCompatActivity {
    Button button;
    DatabaseReference databaseReference;
    ListView listView;
    TextInputEditText textInputEditText, textInputEditText2;
    DatePickerDialog datePickerDialog;
    ImageView calendar;
    AutoCompleteTextView autoCompleteTextView;
    ArrayList<String> arrayList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_student_attendance);
        button = findViewById(R.id.submit);
        calendar = findViewById(R.id.calendar);
        textInputEditText = findViewById(R.id.date);
        textInputEditText2 = findViewById(R.id.course);
        autoCompleteTextView = findViewById(R.id.student_class);
        listView = findViewById(R.id.viewListView);

        ArrayAdapter<String> adapter_class = new ArrayAdapter<String>(view_student_attendance.this, android.R.layout.simple_dropdown_item_1line, arrayList);
        listView.setAdapter(adapter_class);

        // for autocomplete section
        String[] item_class = {"INF221", "INF222", "INF223", "INF224", "INF225"};
        ArrayAdapter<String> adapter_class2 = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, item_class);
        autoCompleteTextView.setAdapter(adapter_class2);

        showData();

        final Calendar date = Calendar.getInstance();
        datePickerDialog = new DatePickerDialog(view_student_attendance.this, new DatePickerDialog.OnDateSetListener() {
            @Override
            public void onDateSet(DatePicker view, int year, int month, int dayOfMonth) {
                Calendar updateDate = Calendar.getInstance();
                updateDate.set(year, month, dayOfMonth);
                textInputEditText.setText(year + "-" + (month + 1) + "-" + dayOfMonth);
            }
        }, date.get(Calendar.YEAR), date.get(Calendar.MONTH), date.get(Calendar.DAY_OF_MONTH));

        calendar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                datePickerDialog.show();
                Toast.makeText(view_student_attendance.this, "Choose Date", Toast.LENGTH_SHORT).show();
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String getDate = textInputEditText.getText().toString();
                String getCourse = textInputEditText2.getText().toString();
                String getSection = autoCompleteTextView.getText().toString();

                databaseReference = FirebaseDatabase.getInstance().getReference("Attendance");
                Query checkAttendanceFromDB = databaseReference.child(getDate).child(getCourse).child(getSection);

                if (getDate.equals("") || getCourse.equals("") || getSection.equals("")) {
                    Toast.makeText(view_student_attendance.this, "Enter all fields!", Toast.LENGTH_SHORT).show();
                } else {
                    checkAttendanceFromDB.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            arrayList.clear();
                            if (dataSnapshot.exists()) {
                                for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                                    String key = snapshot.getKey();
                                    arrayList.add(key);
                                }
                                adapter_class.notifyDataSetChanged();
                            } else {
                                Toast.makeText(view_student_attendance.this, "Attendance does not exist", Toast.LENGTH_SHORT).show();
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

    public void showData() {
        Intent coursein = getIntent();
        String sendcourse = coursein.getStringExtra("getcourse");
        textInputEditText2.setText(sendcourse);
    }
}