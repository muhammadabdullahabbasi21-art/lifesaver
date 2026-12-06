
package com.example.project2;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;

import androidx.drawerlayout.widget.DrawerLayout;

import com.google.android.material.navigation.NavigationView;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.tabs.TabLayout;

public class DashboardActivity extends Activity {

    TextView tvWelcome;
    TextView tvFindDonors;
    TextView tvDonateBlood;
    TextView tvBloodRequests;
    TextView tvMyProfile;
    TextView tvOpenDrawer;

    DrawerLayout drawerLayout;
    NavigationView navigationView;
    BottomNavigationView bottomNavigation;
    TabLayout dashboardTabs;

    String userName;
    String userEmail;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // Connect XML views
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        bottomNavigation = findViewById(R.id.bottomNavigation);
        dashboardTabs = findViewById(R.id.dashboardTabs);

        tvWelcome = findViewById(R.id.tvWelcome);
        tvFindDonors = findViewById(R.id.tvFindDonors);
        tvDonateBlood = findViewById(R.id.tvDonateBlood);
        tvBloodRequests = findViewById(R.id.tvBloodRequests);
        tvMyProfile = findViewById(R.id.tvMyProfile);
        tvOpenDrawer = findViewById(R.id.tvOpenDrawer);

        // Get user information
        userName = getIntent().getStringExtra("user_name");
        userEmail = getIntent().getStringExtra("user_email");

        if (userName == null || userName.isEmpty()) {
            userName = "Donor";
        }

        if (userEmail == null || userEmail.isEmpty()) {
            userEmail = "donor@gmail.com";
        }

        tvWelcome.setText("Welcome, " + userName + "!");

        // TAB NAVIGATION
        dashboardTabs.addTab(dashboardTabs.newTab().setText("Home"));
        dashboardTabs.addTab(dashboardTabs.newTab().setText("Donors"));
        dashboardTabs.addTab(dashboardTabs.newTab().setText("Requests"));
        dashboardTabs.addTab(dashboardTabs.newTab().setText("Profile"));

        dashboardTabs.addOnTabSelectedListener(
                new TabLayout.OnTabSelectedListener() {

                    @Override
                    public void onTabSelected(TabLayout.Tab tab) {

                        int position = tab.getPosition();

                        if (position == 1) {
                            openFindDonors();
                        } else if (position == 2) {
                            openBloodRequests();
                        } else if (position == 3) {
                            openProfile();
                        }
                    }

                    @Override
                    public void onTabUnselected(TabLayout.Tab tab) {
                    }

                    @Override
                    public void onTabReselected(TabLayout.Tab tab) {
                    }
                }
        );

        // OPEN DRAWER
        tvOpenDrawer.setOnClickListener(v ->
                drawerLayout.openDrawer(navigationView)
        );

        // DASHBOARD CARDS
        tvFindDonors.setOnClickListener(v -> openFindDonors());

        tvDonateBlood.setOnClickListener(v -> openDonateBlood());

        tvBloodRequests.setOnClickListener(v -> openBloodRequests());

        tvMyProfile.setOnClickListener(v -> openProfile());

        // NAVIGATION DRAWER
        navigationView.setNavigationItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.navDashboard) {

                navigationView.setCheckedItem(R.id.navDashboard);

            } else if (id == R.id.navFindDonors) {

                openFindDonors();

            } else if (id == R.id.navDonateBlood) {

                openDonateBlood();

            } else if (id == R.id.navBloodRequests) {

                openBloodRequests();

            } else if (id == R.id.navProfile) {

                openProfile();

            } else if (id == R.id.navSettings) {

                showSettingsDialog();

            } else if (id == R.id.navLogout) {

                logout();
            }

            drawerLayout.closeDrawers();
            return true;
        });

        navigationView.setCheckedItem(R.id.navDashboard);

        // BOTTOM NAVIGATION
        bottomNavigation.setSelectedItemId(R.id.navBottomHome);

        bottomNavigation.setOnItemSelectedListener(item -> {

            int id = item.getItemId();

            if (id == R.id.navBottomHome) {

                return true;

            } else if (id == R.id.navBottomDonors) {

                openFindDonors();
                return true;

            } else if (id == R.id.navBottomRequests) {

                openBloodRequests();
                return true;

            } else if (id == R.id.navBottomProfile) {

                openProfile();
                return true;
            }

            return false;
        });
    }

    // OPTIONS MENU
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {

        getMenuInflater().inflate(R.menu.options_menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {

        int id = item.getItemId();

        if (id == R.id.menuHome) {

            return true;

        } else if (id == R.id.menuSettings) {

            showSettingsDialog();
            return true;

        } else if (id == R.id.menuAbout) {

            showAboutDialog();
            return true;

        } else if (id == R.id.menuLogout) {

            logout();
            return true;
        }

        return super.onOptionsItemSelected(item);
    }

    // SETTINGS
    private void showSettingsDialog() {

        SharedPreferences preferences =
                getSharedPreferences("LifeSaverSettings", MODE_PRIVATE);

        boolean notifications =
                preferences.getBoolean("notifications", true);

        String[] options = {"Enabled", "Disabled"};

        int selected = notifications ? 0 : 1;

        new AlertDialog.Builder(this)
                .setTitle("Notification Settings")
                .setSingleChoiceItems(options, selected, (dialog, which) -> {

                    boolean enabled = (which == 0);

                    preferences.edit()
                            .putBoolean("notifications", enabled)
                            .apply();

                    dialog.dismiss();
                })
                .setNegativeButton("Close", null)
                .show();
    }

    // ABOUT
    private void showAboutDialog() {

        new AlertDialog.Builder(this)
                .setTitle("About LifeSaver")
                .setMessage(
                        "LifeSaver Blood Donation App\n\n" +
                                "LifeSaver connects blood donors " +
                                "with people who need blood.\n\n" +
                                "Donate Blood. Share Life.\n\n" +
                                "Version 1.0"
                )
                .setPositiveButton("OK", null)
                .show();
    }

    // FIND DONORS
    private void openFindDonors() {

        Intent intent = new Intent(
                DashboardActivity.this,
                FindDonorsActivity.class
        );

        startActivity(intent);
    }

    // DONATE BLOOD
    private void openDonateBlood() {

        Intent intent = new Intent(
                DashboardActivity.this,
                DonateBloodActivity.class
        );

        intent.putExtra("user_name", userName);
        intent.putExtra("user_email", userEmail);

        startActivity(intent);
    }

    // BLOOD REQUESTS
    private void openBloodRequests() {

        Intent intent = new Intent(
                DashboardActivity.this,
                BloodRequestsActivity.class
        );

        startActivity(intent);
    }

    // PROFILE
    private void openProfile() {

        Intent intent = new Intent(
                DashboardActivity.this,
                ProfileActivity.class
        );

        intent.putExtra("user_name", userName);
        intent.putExtra("user_email", userEmail);

        startActivity(intent);
    }

    // LOGOUT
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
        finish();
    }
}
