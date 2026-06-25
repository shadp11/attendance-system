package com.example.attendance_monitoring_system.activity.Activity;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.NotificationCompat;

import android.app.DatePickerDialog;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.util.SparseBooleanArray;
import android.view.Menu;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.DatePicker;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.ChildEventListener;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Calendar;

public class Teacher_Take_Attendance extends AppCompatActivity {
    Button button;
    DatabaseReference databaseReference, databaseReference2, databaseReference3, databaseReference4, databaseReference5;
    ListView listView;
    TextInputEditText textInputEditText, textInputEditText2;
    DatePickerDialog datePickerDialog;
    ImageView calendar;
    AutoCompleteTextView autoCompleteTextView;
    ArrayList<String> arrayList = new ArrayList<>();
    ArrayList<String> arrayList2 = new ArrayList<>();
    ArrayList<String> arrayList3 = new ArrayList<>();
    ArrayList<String> arrayList4 = new ArrayList<>();
    ArrayList<String> arrayList5 = new ArrayList<>();

    FirebaseDatabase database;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher_take_attendance);
        button = findViewById(R.id.submit_attendance);
        calendar = findViewById(R.id.calendar);
        textInputEditText = findViewById(R.id.date);
        autoCompleteTextView = findViewById(R.id.student_class);
        textInputEditText2 = findViewById(R.id.course);
        listView = findViewById(R.id.listView);

        //to automatically show course
        showData();

        // for autocomplete section
        String[] item_class = {"INF221", "INF222", "INF223", "INF224", "INF225"};
        ArrayAdapter<String> adapter_class2 = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, item_class);
        autoCompleteTextView.setAdapter(adapter_class2);

        final Calendar date = Calendar.getInstance();
        datePickerDialog = new DatePickerDialog(Teacher_Take_Attendance.this, new DatePickerDialog.OnDateSetListener() {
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
                Toast.makeText(Teacher_Take_Attendance.this, "Choose Date", Toast.LENGTH_SHORT).show();
            }
        });

        databaseReference = FirebaseDatabase.getInstance().getReference("Class").child("INF221");
        databaseReference2 = FirebaseDatabase.getInstance().getReference("Class").child("INF222");
        databaseReference3 = FirebaseDatabase.getInstance().getReference("Class").child("INF223");
        databaseReference4 = FirebaseDatabase.getInstance().getReference("Class").child("INF224");
        databaseReference5 = FirebaseDatabase.getInstance().getReference("Class").child("INF225");

        autoCompleteTextView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = (String) parent.getItemAtPosition(position);
                if (selectedItem.equals("INF221")) {
                    arrayList.clear();
                    databaseReference.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists() && dataSnapshot.getChildrenCount() > 0) {
                                dataSnapshot.getChildren().forEach(childSnapshot -> {
                                    String value = childSnapshot.getKey();
                                    if (!arrayList.contains(value)) {
                                        arrayList.add(value);
                                    }
                                });
                                ArrayAdapter<String> adapter_class = new ArrayAdapter<String>(Teacher_Take_Attendance.this, android.R.layout.simple_list_item_multiple_choice, arrayList);
                                listView.setAdapter(adapter_class);
                                adapter_class.notifyDataSetChanged();
                            } else {
                                // No data available for the selected section
                                Toast.makeText(Teacher_Take_Attendance.this, "No currently registered students for section INF221", Toast.LENGTH_SHORT).show();
                            }
                        }


                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            // Handle error
                            Toast.makeText(Teacher_Take_Attendance.this, "Error retrieving data", Toast.LENGTH_SHORT).show();
                        }
                    });
                }else if (selectedItem.equals("INF222")) {
                    arrayList2.clear();
                    databaseReference2.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists() && dataSnapshot.getChildrenCount() > 0) {
                                dataSnapshot.getChildren().forEach(childSnapshot -> {
                                    String value = childSnapshot.getKey();
                                    if (!arrayList2.contains(value)) {
                                        arrayList2.add(value);
                                    }
                                });
                                ArrayAdapter<String> adapter_class1 = new ArrayAdapter<String>(Teacher_Take_Attendance.this, android.R.layout.simple_list_item_multiple_choice, arrayList2);
                                listView.setAdapter(adapter_class1);
                                adapter_class1.notifyDataSetChanged();
                            } else {
                                // No data available for the selected section
                                Toast.makeText(Teacher_Take_Attendance.this, "No currently registered students for section INF222", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            // Handle error
                            Toast.makeText(Teacher_Take_Attendance.this, "Error retrieving data", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else if (selectedItem.equals("INF223")) {
                    arrayList3.clear();
                    databaseReference3.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists() && dataSnapshot.getChildrenCount() > 0) {
                                dataSnapshot.getChildren().forEach(childSnapshot -> {
                                    String value = childSnapshot.getKey();
                                    if (!arrayList3.contains(value)) {
                                        arrayList3.add(value);
                                    }
                                });
                                ArrayAdapter<String> adapter_class3 = new ArrayAdapter<String>(Teacher_Take_Attendance.this, android.R.layout.simple_list_item_multiple_choice, arrayList3);
                                listView.setAdapter(adapter_class3);
                                adapter_class3.notifyDataSetChanged();
                            } else {
                                // No data available for the selected section
                                Toast.makeText(Teacher_Take_Attendance.this, "No currently registered students for section INF223", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            // Handle error
                            Toast.makeText(Teacher_Take_Attendance.this, "Error retrieving data", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else if (selectedItem.equals("INF224")) {
                    arrayList4.clear();
                    databaseReference4.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists() && dataSnapshot.getChildrenCount() > 0) {
                                dataSnapshot.getChildren().forEach(childSnapshot -> {
                                    String value = childSnapshot.getKey();
                                    if (!arrayList4.contains(value)) {
                                        arrayList4.add(value);
                                    }
                                });
                                ArrayAdapter<String> adapter_class4 = new ArrayAdapter<String>(Teacher_Take_Attendance.this, android.R.layout.simple_list_item_multiple_choice, arrayList4);
                                listView.setAdapter(adapter_class4);
                                adapter_class4.notifyDataSetChanged();
                            } else {
                                // No data available for the selected section
                                Toast.makeText(Teacher_Take_Attendance.this, "No currently registered students for section INF224", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            // Handle error
                            Toast.makeText(Teacher_Take_Attendance.this, "Error retrieving data", Toast.LENGTH_SHORT).show();
                        }
                    });
                } else if (selectedItem.equals("INF225")) {
                    arrayList5.clear();
                    databaseReference5.addListenerForSingleValueEvent(new ValueEventListener() {
                        @Override
                        public void onDataChange(@NonNull DataSnapshot dataSnapshot) {
                            if (dataSnapshot.exists() && dataSnapshot.getChildrenCount() > 0) {
                                dataSnapshot.getChildren().forEach(childSnapshot -> {
                                    String value = childSnapshot.getKey();
                                    if (!arrayList5.contains(value)) {
                                        arrayList5.add(value);
                                    }
                                });
                                ArrayAdapter<String> adapter_class5 = new ArrayAdapter<String>(Teacher_Take_Attendance.this, android.R.layout.simple_list_item_multiple_choice, arrayList5);
                                listView.setAdapter(adapter_class5);
                                adapter_class5.notifyDataSetChanged();
                            } else {
                                // No data available for the selected section
                                Toast.makeText(Teacher_Take_Attendance.this, "No currently registered students for section INF225", Toast.LENGTH_SHORT).show();
                            }
                        }

                        @Override
                        public void onCancelled(@NonNull DatabaseError error) {
                            // Handle error
                            Toast.makeText(Teacher_Take_Attendance.this, "Error retrieving data", Toast.LENGTH_SHORT).show();
                        }
                    });
                }
            }
        });

        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (textInputEditText.getText().toString().equals("") || textInputEditText2.getText().toString().equals("") || autoCompleteTextView.getText().toString().equals("")) {
                    Toast.makeText(Teacher_Take_Attendance.this, "Enter all fields!", Toast.LENGTH_SHORT).show();
                    return; // exit the method if any field is empty
                }
                // Check if any item is checked
                boolean anyChecked = false;
                for (int i = 0; i < listView.getCount(); i++) {
                    if (listView.isItemChecked(i)) {
                        anyChecked = true;
                        break;
                    }
                }

                if (!anyChecked) {
                    // If no item is checked, show toast and return
                    Toast.makeText(Teacher_Take_Attendance.this, "Take Attendance", Toast.LENGTH_SHORT).show();
                    return;
                }

                // If at least one item is checked, proceed with saving data
                int totalChecked = 0;
                for (int i = 0; i < listView.getCount(); i++) {
                    if (listView.isItemChecked(i)) {
                        totalChecked++;
                        database = FirebaseDatabase.getInstance();
                        reference = database.getReference("Attendance");

                        String dates = textInputEditText.getText().toString();
                        String course = textInputEditText2.getText().toString();
                        String sectiontxt = autoCompleteTextView.getText().toString();

                        // to store checked items to database
                        String item = (String) listView.getItemAtPosition(i);

                        reference.child(dates).child(course).child(sectiontxt).child(item).setValue("Present");
                    }
                }

                String message = "Total Present: " + totalChecked;
                AlertDialog.Builder builder = new AlertDialog.Builder(Teacher_Take_Attendance.this);
                builder.setTitle("Attendance")
                        .setMessage(message)
                        .setPositiveButton("OK", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        })
                        .create()
                        .show();


                NotificationCompat.Builder builder1 = new NotificationCompat.Builder(Teacher_Take_Attendance.this, "Attendance")
                        .setSmallIcon(R.drawable.nulogo)
                        .setAutoCancel(true)
                        .setContentTitle("Online Attendance Monitoring System")
                        .setContentText("Successful Attendance")
                        .setStyle(new NotificationCompat.BigTextStyle()
                                .bigText("Attendance Created"))
                        .setPriority(NotificationCompat.PRIORITY_DEFAULT);

                NotificationManager notificationManager = getSystemService(NotificationManager.class);
                if(Build.VERSION.SDK_INT >= Build.VERSION_CODES.O){
                    NotificationChannel channel = new NotificationChannel("Attendance", "Attendance Monitoring System", NotificationManager.IMPORTANCE_DEFAULT);
                    notificationManager.createNotificationChannel(channel);
                    notificationManager.notify(1, builder1.build());
                }
            }
        });
    }
    public void showData(){
        Intent coursein = getIntent();
        String sendcourse = coursein.getStringExtra("getcourse");
        textInputEditText2.setText(sendcourse);
    }
}
