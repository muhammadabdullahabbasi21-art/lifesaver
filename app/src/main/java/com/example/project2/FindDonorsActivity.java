
package com.example.project2;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class FindDonorsActivity extends AppCompatActivity {

    RecyclerView recyclerDonors;
    DonorAdapter donorAdapter;
    Donor selectedDonor;

    private static final int MENU_CALL = 1;
    private static final int MENU_COPY = 2;
    private static final int MENU_DETAILS = 3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_find_donors);

        recyclerDonors = findViewById(R.id.recyclerDonors);

        recyclerDonors.setLayoutManager(
                new LinearLayoutManager(this)
        );

        donorAdapter = new DonorAdapter(
                DonorData.getDonors(),
                this
        );

        recyclerDonors.setAdapter(donorAdapter);
    }

    @Override
    protected void onResume() {
        super.onResume();

        if (donorAdapter != null) {
            donorAdapter.notifyDataSetChanged();
        }
    }

    // Create Context Menu
    @Override
    public void onCreateContextMenu(
            ContextMenu menu,
            View view,
            ContextMenu.ContextMenuInfo menuInfo) {

        super.onCreateContextMenu(menu, view, menuInfo);

        Object tag = view.getTag();

        if (tag instanceof Donor) {

            selectedDonor = (Donor) tag;

            menu.setHeaderTitle(selectedDonor.getName());

            menu.add(0, MENU_CALL, 0, "Call Donor");
            menu.add(0, MENU_COPY, 1, "Copy Phone Number");
            menu.add(0, MENU_DETAILS, 2, "View Donor Details");
        }
    }

    // Handle Context Menu Selection
    @Override
    public boolean onContextItemSelected(MenuItem item) {

        if (selectedDonor == null) {
            return super.onContextItemSelected(item);
        }

        int itemId = item.getItemId();

        if (itemId == MENU_CALL) {

            String phone = selectedDonor.getPhone();

            if (phone != null && !phone.trim().isEmpty()) {

                Intent intent = new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:" + phone)
                );

                startActivity(intent);

            } else {
                Toast.makeText(
                        this,
                        "Phone number not available",
                        Toast.LENGTH_SHORT
                ).show();
            }

            selectedDonor = null;
            return true;

        } else if (itemId == MENU_COPY) {

            String phone = selectedDonor.getPhone();

            if (phone != null && !phone.trim().isEmpty()) {

                ClipboardManager clipboard =
                        (ClipboardManager) getSystemService(
                                Context.CLIPBOARD_SERVICE
                        );

                if (clipboard != null) {

                    ClipData clip = ClipData.newPlainText(
                            "Phone Number",
                            phone
                    );

                    clipboard.setPrimaryClip(clip);

                    Toast.makeText(
                            this,
                            "Phone number copied",
                            Toast.LENGTH_SHORT
                    ).show();
                }

            } else {
                Toast.makeText(
                        this,
                        "Phone number not available",
                        Toast.LENGTH_SHORT
                ).show();
            }

            selectedDonor = null;
            return true;

        } else if (itemId == MENU_DETAILS) {

            new AlertDialog.Builder(this)
                    .setTitle("Donor Details")
                    .setMessage(
                            "Name: " + selectedDonor.getName() +
                                    "\nBlood Group: " + selectedDonor.getBloodGroup() +
                                    "\nCity: " + selectedDonor.getCity() +
                                    "\nPhone: " + selectedDonor.getPhone() +
                                    "\nAvailability: " + selectedDonor.getAvailability()
                    )
                    .setPositiveButton("OK", null)
                    .show();

            selectedDonor = null;
            return true;
        }

        return super.onContextItemSelected(item);
    }
}
