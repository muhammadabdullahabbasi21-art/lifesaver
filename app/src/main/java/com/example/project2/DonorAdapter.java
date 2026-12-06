
package com.example.project2;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class DonorAdapter extends RecyclerView.Adapter<DonorAdapter.DonorViewHolder> {

    ArrayList<Donor> donorList;
    Activity activity;

    public DonorAdapter(ArrayList<Donor> donorList, Activity activity) {
        this.donorList = donorList;
        this.activity = activity;
    }

    public static class DonorViewHolder extends RecyclerView.ViewHolder {

        TextView txtBloodGroup;
        TextView txtDonorName;
        TextView txtDonorCity;
        TextView txtDonorPhone;
        TextView txtAvailability;
        TextView btnPopupMenu;

        public DonorViewHolder(@NonNull View itemView) {
            super(itemView);

            txtBloodGroup = itemView.findViewById(R.id.txtBloodGroup);
            txtDonorName = itemView.findViewById(R.id.txtDonorName);
            txtDonorCity = itemView.findViewById(R.id.txtDonorCity);
            txtDonorPhone = itemView.findViewById(R.id.txtDonorPhone);
            txtAvailability = itemView.findViewById(R.id.txtAvailability);
            btnPopupMenu = itemView.findViewById(R.id.btnPopupMenu);
        }
    }

    @NonNull
    @Override
    public DonorViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_item_donor, parent, false);

        activity.registerForContextMenu(view);

        return new DonorViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull DonorViewHolder holder, int position) {

        Donor donor = donorList.get(position);

        holder.txtBloodGroup.setText(donor.getBloodGroup());
        holder.txtDonorName.setText(donor.getName());
        holder.txtDonorCity.setText("City: " + donor.getCity());
        holder.txtDonorPhone.setText("Phone: " + donor.getPhone());
        holder.txtAvailability.setText("Status: " + donor.getAvailability());

        // Attach donor information to card
        holder.itemView.setTag(donor);

        // Popup Menu
        holder.btnPopupMenu.setOnClickListener(view -> {

            PopupMenu popupMenu = new PopupMenu(activity, holder.btnPopupMenu);

            MenuInflater inflater = popupMenu.getMenuInflater();
            inflater.inflate(R.menu.popup_menu, popupMenu.getMenu());

            popupMenu.setOnMenuItemClickListener(item -> {

                int itemId = item.getItemId();

                if (itemId == R.id.popupCall) {

                    callDonor(donor);
                    return true;

                } else if (itemId == R.id.popupMessage) {

                    Intent intent = new Intent(
                            Intent.ACTION_SENDTO,
                            Uri.parse("smsto:" + donor.getPhone())
                    );

                    activity.startActivity(intent);
                    return true;

                } else if (itemId == R.id.popupDetails) {

                    Toast.makeText(
                            activity,
                            donor.getName() + " - " +
                                    donor.getBloodGroup() + " - " +
                                    donor.getCity(),
                            Toast.LENGTH_LONG
                    ).show();

                    return true;
                }

                return false;
            });

            popupMenu.show();
        });
    }

    // Call Donor
    private void callDonor(Donor donor) {

        Intent intent = new Intent(
                Intent.ACTION_DIAL,
                Uri.parse("tel:" + donor.getPhone())
        );

        activity.startActivity(intent);
    }

    @Override
    public int getItemCount() {
        return donorList == null ? 0 : donorList.size();
    }
}
