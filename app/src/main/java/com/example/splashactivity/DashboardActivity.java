package com.example.splashactivity;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;
import android.widget.AdapterView;

import androidx.drawerlayout.widget.DrawerLayout;

import java.util.ArrayList;

public class DashboardActivity extends Activity {

    TextView greeting;

    Button profileButton, logoutButton;
    Button menuButton, optionsButton;
    Button tabHome, tabCourses, tabProfile;
    Button drawerHome, drawerCourses, drawerProfile, drawerLogout;

    DrawerLayout drawerLayout;
    ListView dataList;

    ArrayList<String> courses;
    CourseAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        greeting = findViewById(R.id.greeting);
        profileButton = findViewById(R.id.profileButton);
        logoutButton = findViewById(R.id.logoutButton);

        menuButton = findViewById(R.id.menuButton);
        optionsButton = findViewById(R.id.optionsButton);

        tabHome = findViewById(R.id.tabHome);
        tabCourses = findViewById(R.id.tabCourses);
        tabProfile = findViewById(R.id.tabProfile);

        drawerHome = findViewById(R.id.drawerHome);
        drawerCourses = findViewById(R.id.drawerCourses);
        drawerProfile = findViewById(R.id.drawerProfile);
        drawerLogout = findViewById(R.id.drawerLogout);

        drawerLayout = findViewById(R.id.drawerLayout);
        dataList = findViewById(R.id.dataList);

        String name = getSharedPreferences(
                "UserData", MODE_PRIVATE
        ).getString("name", "Demo User");

        greeting.setText("Welcome, " + name);

        // Local Data Source
        courses = new ArrayList<>();
        courses.add("Java Programming");
        courses.add("Android Development");
        courses.add("Database Systems");
        courses.add("Software Engineering");
        courses.add("Web Development");
        courses.add("Operating Systems");

        // Custom Adapter
        adapter = new CourseAdapter(this, courses);
        dataList.setAdapter(adapter);

        // Context Menu
        registerForContextMenu(dataList);

        dataList.setOnItemClickListener((parent, view, position, id) -> {
            showPopupMenu(view, position);
        });

        // Navigation Drawer
        menuButton.setOnClickListener(v -> {
            drawerLayout.openDrawer(android.view.Gravity.LEFT);
        });

        drawerHome.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
            Toast.makeText(this, "Home Selected", Toast.LENGTH_SHORT).show();
        });

        drawerCourses.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
            Toast.makeText(this, "Courses Selected", Toast.LENGTH_SHORT).show();
        });

        drawerProfile.setOnClickListener(v -> {
            drawerLayout.closeDrawers();
            openProfile();
        });

        drawerLogout.setOnClickListener(v -> logout());

        // Tab Navigation
        tabHome.setOnClickListener(v -> {
            dataList.setVisibility(View.VISIBLE);
            greeting.setVisibility(View.VISIBLE);
            Toast.makeText(this, "Home Tab", Toast.LENGTH_SHORT).show();
        });

        tabCourses.setOnClickListener(v -> {
            dataList.setVisibility(View.VISIBLE);
            greeting.setVisibility(View.GONE);
            Toast.makeText(this, "Courses Tab", Toast.LENGTH_SHORT).show();
        });

        tabProfile.setOnClickListener(v -> openProfile());

        profileButton.setOnClickListener(v -> openProfile());

        logoutButton.setOnClickListener(v -> logout());

        // Options Button (Three Dots)
        optionsButton.setOnClickListener(v -> {

            PopupMenu popup = new PopupMenu(this, optionsButton);

            popup.getMenu().add("Home");
            popup.getMenu().add("Profile");
            popup.getMenu().add("Logout");

            popup.setOnMenuItemClickListener(item -> {

                if (item.getTitle().equals("Home")) {
                    dataList.setVisibility(View.VISIBLE);
                    greeting.setVisibility(View.VISIBLE);
                    Toast.makeText(this, "Home Selected",
                            Toast.LENGTH_SHORT).show();

                } else if (item.getTitle().equals("Profile")) {
                    openProfile();

                } else if (item.getTitle().equals("Logout")) {
                    logout();
                }

                return true;
            });

            popup.show();
        });
    }

    // Options Menu
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        menu.add(0, 1, 0, "Home");
        menu.add(0, 2, 1, "Profile");
        menu.add(0, 3, 2, "Logout");
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        if (item.getItemId() == 1) {
            Toast.makeText(this, "Home Selected", Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == 2) {
            openProfile();
            return true;
        }

        if (item.getItemId() == 3) {
            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // Context Menu

    @Override
    public void onCreateContextMenu(android.view.ContextMenu menu, View v,
                                    android.view.ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, v, menuInfo);

        menu.setHeaderTitle("Course Options");
        menu.add(0, 10, 0, "View");
        menu.add(0, 11, 1, "Delete");
    }


    @Override
    public boolean onContextItemSelected(MenuItem item) {

        AdapterView.AdapterContextMenuInfo info =
                (AdapterView.AdapterContextMenuInfo) item.getMenuInfo();

        if (item.getItemId() == 10) {
            Toast.makeText(this,
                    courses.get(info.position),
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        if (item.getItemId() == 11) {
            courses.remove(info.position);
            adapter.notifyDataSetChanged();
            Toast.makeText(this, "Course Deleted",
                    Toast.LENGTH_SHORT).show();
            return true;
        }

        return super.onContextItemSelected(item);
    }

    // Popup Menu for Courses
    private void showPopupMenu(View view, int position) {

        PopupMenu popup = new PopupMenu(this, view);

        popup.getMenu().add("View Course");
        popup.getMenu().add("Delete Course");

        popup.setOnMenuItemClickListener(item -> {

            if (item.getTitle().equals("View Course")) {
                Toast.makeText(this,
                        courses.get(position),
                        Toast.LENGTH_SHORT).show();

            } else if (item.getTitle().equals("Delete Course")) {
                courses.remove(position);
                adapter.notifyDataSetChanged();
            }

            return true;
        });

        popup.show();
    }

    private void openProfile() {
        Intent intent = new Intent(
                DashboardActivity.this,
                ProfileActivity.class
        );
        startActivity(intent);
    }

    private void logout() {
        Intent intent = new Intent(
                DashboardActivity.this,
                LoginActivity.class
        );

        intent.setFlags(
                Intent.FLAG_ACTIVITY_NEW_TASK |
                        Intent.FLAG_ACTIVITY_CLEAR_TASK
        );

        startActivity(intent);
    }
}
