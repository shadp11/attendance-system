package com.example.attendance_monitoring_system.activity.Activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;

public class Teacher_Activity extends AppCompatActivity implements View.OnClickListener {
    DrawerLayout drawerLayout;
    ImageView menu;
    LinearLayout home, logout;
    private CardView Card1, Card2;
    TextView name, email, username, course;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_teacher);
        drawerLayout = findViewById(R.id.drawer_layout);
        menu = findViewById(R.id.menu);
        home = findViewById(R.id.home);
        logout = findViewById(R.id.logout);
        Card1 = findViewById(R.id.card1);
        Card2 = findViewById(R.id.card2);
        name = findViewById(R.id.name);
        email = findViewById(R.id.email);
        username = findViewById(R.id.username);
        course = findViewById(R.id.course);

        Card1.setOnClickListener((View.OnClickListener) this);
        Card2.setOnClickListener((View.OnClickListener) this);

        showData();

        menu.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openDrawer(drawerLayout);
            }
        });
        home.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                recreate();
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(Teacher_Activity.this);
                builder.setTitle("Logout")
                        .setMessage("Are you sure you want to Logout?").setCancelable(false)
                        .setPositiveButton("YES", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Toast.makeText(Teacher_Activity.this, "Logout", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(Teacher_Activity.this, Login_Activity.class);
                                startActivity(intent);
                                dialog.dismiss();
                            }
                        })
                        .setNegativeButton("NO", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                dialog.dismiss();
                            }
                        })
                        .create()
                        .show();
            }
        });
    }

    public static void openDrawer(DrawerLayout drawerLayout) {
        drawerLayout.openDrawer(GravityCompat.START);
    }

    public static void closeDrawer(DrawerLayout drawerLayout) {
        if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
    }

    @Override
    protected void onPause() {
        super.onPause();
        closeDrawer(drawerLayout);
    }

    @Override
    public void onClick(View v) {
        int viewId = v.getId();
        if (viewId == R.id.card1) {
            Intent coursein = new Intent(Teacher_Activity.this, Teacher_Take_Attendance.class);
            String sendcourse = course.getText().toString();
            coursein.putExtra("getcourse", sendcourse);
            startActivity(coursein);
        } else if (viewId == R.id.card2) {
            Intent coursein = new Intent(Teacher_Activity.this, view_student_attendance.class);
            String sendcourse = course.getText().toString();
            coursein.putExtra("getcourse", sendcourse);
            startActivity(coursein);
            startActivity(coursein);
        }
    }
    public void showData(){
        Intent intent = getIntent();

        String nameUser = intent.getStringExtra("name");
        String emailUser = intent.getStringExtra("email");
        String usernameUser = intent.getStringExtra("username");
        String courseUser = intent.getStringExtra("course");

        name.setText(nameUser);
        email.setText(emailUser);
        username.setText(usernameUser);
        course.setText(courseUser);
    }
}