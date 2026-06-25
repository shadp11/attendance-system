package com.example.attendance_monitoring_system.activity.Activity;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.AutoCompleteTextView;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;
import com.google.android.material.textfield.TextInputEditText;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.Query;
import com.google.firebase.database.ValueEventListener;

import java.util.Objects;

public class Login_Activity extends AppCompatActivity {
    AutoCompleteTextView login_role;
    TextInputEditText login_email, login_pass;
    Button login_btn;
    String item;
    ImageView numoalogo;
    TextView textview;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.login_activity);

        login_role = findViewById(R.id.login_role);
        login_email = findViewById(R.id.login_email);
        login_pass = findViewById(R.id.login_pass);
        login_btn = findViewById(R.id.login_btn);
        numoalogo = findViewById(R.id.numoalogo);
        textview = findViewById(R.id.contact_admin);

        textview.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://national-u.edu.ph/nu-moa/contact-us/"));
                startActivity(intent);
            }
        });

        //Explicit Intent
        numoalogo.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse("https://national-u.edu.ph/nu-moa/"));
                startActivity(intent);
            }
        });

        // Array Adapter for User Role
        String[] item_role = {"Admin", "Teacher"};
        ArrayAdapter<String> adapter_role = new ArrayAdapter<>(this, android.R.layout.simple_dropdown_item_1line, item_role);
        login_role.setAdapter(adapter_role);

        login_btn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (!validateUsername() | !validatePassword()) {
                } else {
                    checkUser();
                }
            }
        });
    }

    //To validate username
    public Boolean validateUsername() {
        String val = login_email.getText().toString();
        if (val.isEmpty()) {
            login_email.setError("username is required");
            return false;
        } else {
            login_email.setError(null);
            return true;
        }
    }

    //To validate password
    public Boolean validatePassword() {
        String val = login_pass.getText().toString();
        if (val.isEmpty()) {
            login_pass.setError("password is required");
            return false;
        } else {
            login_pass.setError(null);
            return true;
        }
    }

    //To check user
    public void checkUser() {
        String userUsername = login_email.getText().toString().trim();
        String userPassword = login_pass.getText().toString().trim();

        item = login_role.getText().toString();

        if (item.equals("Teacher")) {
            DatabaseReference reference = FirebaseDatabase.getInstance().getReference("Teachers");
            Query checkUserDatabase = reference.orderByChild("username").equalTo(userUsername);

            checkUserDatabase.addListenerForSingleValueEvent(new ValueEventListener() {
                @Override
                public void onDataChange(@NonNull DataSnapshot snapshot) {
                    if (snapshot.exists()) {
                        login_email.setError(null);
                        String passwordFromDB = snapshot.child(userUsername).child("pass").getValue(String.class);
                        if (Objects.equals(passwordFromDB, userPassword)) {
                            login_email.setError(null);
                            String nameFromDB = snapshot.child(userUsername).child("name").getValue(String.class);
                            String emailFromFB = snapshot.child(userUsername).child("email").getValue(String.class);
                            String usernameFromDB = snapshot.child(userUsername).child("username").getValue(String.class);
                            String courseFromDB = snapshot.child(userUsername).child("course").getValue(String.class);

                            // To send information to teachers activity
                            Intent intent = new Intent(Login_Activity.this, Teacher_Activity.class);
                            intent.putExtra("name", nameFromDB);
                            intent.putExtra("email", emailFromFB);
                            intent.putExtra("username", usernameFromDB);
                            intent.putExtra("course", courseFromDB);
                            Toast.makeText(Login_Activity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                            startActivity(intent);
                            finish();

                        } else {
                            login_pass.setError("Invalid Credential");
                            login_pass.requestFocus();
                        }
                    } else {
                        login_email.setError("User does not exist");
                        login_email.requestFocus();
                    }
                }

                @Override
                public void onCancelled(@NonNull DatabaseError error) {
                }
            });
        }
        // Default Username and Pass for Admin
        else if (item.equals("Admin")) {
            if (userUsername.equals("Admin") && userPassword.equals("Admin123")) {
                Toast.makeText(Login_Activity.this, "Login Successful!", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(Login_Activity.this, Admin_Activity.class);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(Login_Activity.this, "Invalid Credentials", Toast.LENGTH_SHORT).show();
            }
        } else {
            login_role.setError("Invalid Credential");
            login_role.requestFocus();
        }
    }
}