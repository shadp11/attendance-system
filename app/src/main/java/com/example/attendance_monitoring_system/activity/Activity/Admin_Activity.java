package com.example.attendance_monitoring_system.activity.Activity;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;

import com.example.attendance_monitoring_system.R;

public class Admin_Activity extends AppCompatActivity implements View.OnClickListener {
    DrawerLayout drawerLayout;
    ImageView menu;
    LinearLayout home, profile, settings, logout;
    private CardView Card1, Card2, Card3, Card4, Card5;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.admin_activity);

        drawerLayout = findViewById(R.id.drawer_layout);
        menu = findViewById(R.id.menu);
        home = findViewById(R.id.home);
        profile = findViewById(R.id.profile);
        settings = findViewById(R.id.settings);
        logout = findViewById(R.id.logout);
        settings = findViewById(R.id.settings);
        Card1 = findViewById(R.id.card1);
        Card2 = findViewById(R.id.card2);
        Card3 = findViewById(R.id.card3);
        Card4 = findViewById(R.id.card4);
        Card5 = findViewById(R.id.card5);

        Card1.setOnClickListener((View.OnClickListener) this);
        Card2.setOnClickListener((View.OnClickListener) this);
        Card3.setOnClickListener((View.OnClickListener) this);
        Card4.setOnClickListener((View.OnClickListener) this);
        Card5.setOnClickListener((View.OnClickListener) this);

        // For Navigation Drawer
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
        profile.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                redirectActivity(Admin_Activity.this, AdminProfile.class);
            }
        });
        logout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                AlertDialog.Builder builder = new AlertDialog.Builder(Admin_Activity.this);
                builder.setTitle("Logout")
                        .setMessage("Are you sure you want to Logout?").setCancelable(false)
                        .setPositiveButton("YES", new DialogInterface.OnClickListener() {
                            @Override
                            public void onClick(DialogInterface dialog, int which) {
                                Toast.makeText(Admin_Activity.this, "Logout", Toast.LENGTH_SHORT).show();
                                Intent intent = new Intent(Admin_Activity.this, Login_Activity.class);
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

    public static void redirectActivity(Activity activity, Class secondActivity) {
        Intent intent = new Intent(activity, secondActivity);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        activity.startActivity(intent);
        activity.finish();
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
            Intent intent = new Intent(Admin_Activity.this, Add_Teacher.class);
            startActivity(intent);
        } else if (viewId == R.id.card2) {
            Intent intent = new Intent(Admin_Activity.this, Add_Student.class);
            startActivity(intent);
        } else if (viewId == R.id.card3) {
            Intent intent = new Intent(Admin_Activity.this, Teacher_List.class);
            startActivity(intent);
        } else if (viewId == R.id.card4) {
            Intent intent = new Intent(Admin_Activity.this, Student_List.class);
            startActivity(intent);
        } else if (viewId == R.id.card5) {
            Intent intent = new Intent(Admin_Activity.this, Admin_view_attendance.class);
            startActivity(intent);
        }
    }
}




