
package com.example.project2;

import android.app.Activity;
import android.os.Bundle;
import android.content.Intent;
import android.widget.TextView;
import android.widget.Button;

public class ProfileActivity extends Activity {

    TextView tvProfileName;
    TextView tvProfileEmail;
    TextView tvBloodGroup;

    Button btnLogout;
    Button btnBackToDashboard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        // Connect XML views
        tvProfileName = findViewById(R.id.tvProfileName);
        tvProfileEmail = findViewById(R.id.tvProfileEmail);
        tvBloodGroup = findViewById(R.id.tvBloodGroup);

        btnLogout = findViewById(R.id.btnLogout);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);

        // Receive user information from Dashboard
        String name = getIntent().getStringExtra("user_name");
        String email = getIntent().getStringExtra("user_email");

        // Default values
        if (name == null || name.isEmpty()) {
            name = "Donor";
        }

        if (email == null || email.isEmpty()) {
            email = "donor@gmail.com";
        }

        // Display profile information
        tvProfileName.setText("Name: " + name);
        tvProfileEmail.setText("Email: " + email);
        tvBloodGroup.setText("Blood Group: Not provided");

        // Back to Dashboard
        btnBackToDashboard.setOnClickListener(v -> {
            finish();
        });

        // Logout
        btnLogout.setOnClickListener(v -> {

            Intent intent = new Intent(
                    ProfileActivity.this,
                    MainActivity.class
            );

            intent.setFlags(
                    Intent.FLAG_ACTIVITY_NEW_TASK |
                            Intent.FLAG_ACTIVITY_CLEAR_TASK
            );

            startActivity(intent);
            finish();
        });
    }
}
