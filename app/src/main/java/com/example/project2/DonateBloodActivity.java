
package com.example.project2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import java.util.ArrayList;

public class DonateBloodActivity extends Activity {

    EditText etDonorName;
    EditText etDonorCity;
    EditText etDonorPhone;

    Spinner spBloodGroup;
    Spinner spAvailability;

    Button btnSubmitDonor;
    Button btnCancelDonor;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_donate_blood);

        // Connect XML views
        etDonorName = findViewById(R.id.etDonorName);
        etDonorCity = findViewById(R.id.etDonorCity);
        etDonorPhone = findViewById(R.id.etDonorPhone);

        spBloodGroup = findViewById(R.id.spBloodGroup);
        spAvailability = findViewById(R.id.spAvailability);

        btnSubmitDonor = findViewById(R.id.btnSubmitDonor);
        btnCancelDonor = findViewById(R.id.btnCancelDonor);

        // Blood group options
        String[] bloodGroups = {
                "Select Blood Group",
                "A+",
                "A-",
                "B+",
                "B-",
                "AB+",
                "AB-",
                "O+",
                "O-"
        };

        ArrayAdapter<String> bloodAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        bloodGroups
                );

        bloodAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spBloodGroup.setAdapter(bloodAdapter);

        // Availability options
        String[] availabilityOptions = {
                "Select Availability",
                "Available",
                "Unavailable"
        };

        ArrayAdapter<String> availabilityAdapter =
                new ArrayAdapter<>(
                        this,
                        android.R.layout.simple_spinner_item,
                        availabilityOptions
                );

        availabilityAdapter.setDropDownViewResource(
                android.R.layout.simple_spinner_dropdown_item
        );

        spAvailability.setAdapter(availabilityAdapter);

        // Submit Donor Form
        btnSubmitDonor.setOnClickListener(v -> {

            String name = etDonorName.getText().toString().trim();

            String city = etDonorCity.getText().toString().trim();

            String phone = etDonorPhone.getText().toString().trim();

            String bloodGroup =
                    spBloodGroup.getSelectedItem().toString();

            String availability =
                    spAvailability.getSelectedItem().toString();

            // Validate empty fields
            if (name.isEmpty() || city.isEmpty() || phone.isEmpty()) {

                Toast.makeText(
                        this,
                        "Please fill in all fields",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Validate name
            if (!name.matches("[a-zA-Z ]+")) {

                etDonorName.setError("Enter a valid name");
                etDonorName.requestFocus();

                return;
            }

            // Validate phone number
            if (!phone.matches("[0-9]{10,15}")) {

                etDonorPhone.setError(
                        "Enter a valid phone number (10-15 digits)"
                );

                etDonorPhone.requestFocus();

                return;
            }

            // Validate blood group
            if (spBloodGroup.getSelectedItemPosition() == 0) {

                Toast.makeText(
                        this,
                        "Please select your blood group",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Validate availability
            if (spAvailability.getSelectedItemPosition() == 0) {

                Toast.makeText(
                        this,
                        "Please select your availability",
                        Toast.LENGTH_SHORT
                ).show();

                return;
            }

            // Create new donor object
            Donor newDonor = new Donor(
                    name,
                    bloodGroup,
                    city,
                    phone,
                    availability
            );

            // Save donor in shared ArrayList
            DonorData.addDonor(newDonor);

            Toast.makeText(
                    this,
                    "Donor registered successfully!",
                    Toast.LENGTH_LONG
            ).show();

            // Close form
            finish();
        });

        // Cancel Button
        btnCancelDonor.setOnClickListener(v -> finish());
    }
}
