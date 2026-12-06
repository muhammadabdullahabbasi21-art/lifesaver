
package com.example.project2;

import android.app.Activity;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BloodRequestsActivity extends Activity {

    RecyclerView recyclerBloodRequests;

    TextView tvRequestCount;

    ImageView btnBack;

    BloodRequestAdapter requestAdapter;

    ArrayList<BloodRequest> requestList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_blood_requests);

        // Connect XML views
        recyclerBloodRequests = findViewById(R.id.recyclerBloodRequests);
        tvRequestCount = findViewById(R.id.tvRequestCount);
        btnBack = findViewById(R.id.btnBackRequests);

        // Set RecyclerView layout
        recyclerBloodRequests.setLayoutManager(
                new LinearLayoutManager(this)
        );

        // Get blood requests from local data source
        requestList = BloodRequestData.getRequests();

        // Handle empty list safely
        if (requestList == null) {
            requestList = new ArrayList<>();
        }

        // Display request count
        tvRequestCount.setText(
                "Available Blood Requests: " + requestList.size()
        );

        // Create adapter
        requestAdapter = new BloodRequestAdapter(requestList);

        // Attach adapter
        recyclerBloodRequests.setAdapter(requestAdapter);

        // Back button
        btnBack.setOnClickListener(v -> finish());
    }
}
