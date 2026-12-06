
package com.example.project2;

import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class BloodRequestAdapter extends RecyclerView.Adapter<BloodRequestAdapter.RequestViewHolder> {

    private final ArrayList<BloodRequest> requestList;

    public BloodRequestAdapter(ArrayList<BloodRequest> requestList) {
        this.requestList = requestList;
    }

    @NonNull
    @Override
    public RequestViewHolder onCreateViewHolder(
            @NonNull ViewGroup parent,
            int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.activity_item_blood_request, parent, false);

        return new RequestViewHolder(view);
    }

    @Override
    public void onBindViewHolder(
            @NonNull RequestViewHolder holder,
            int position) {

        BloodRequest request = requestList.get(position);

        holder.tvBloodGroup.setText(request.getBloodGroup());
        holder.tvPatient.setText(request.getPatientName());
        holder.tvHospital.setText(request.getHospital());

        holder.tvCity.setText("City: " + request.getCity());
        holder.tvUnits.setText("Required: " + request.getUnits());
        holder.tvContact.setText("Contact: " + request.getContact());

        String urgency = request.getUrgency();

        if (urgency == null) {
            urgency = "Normal";
        }

        holder.tvUrgency.setText(urgency);

        // Set urgency color
        if (urgency.equalsIgnoreCase("Critical")) {
            holder.tvUrgency.setTextColor(0xFFD00000);
        } else if (urgency.equalsIgnoreCase("Urgent")) {
            holder.tvUrgency.setTextColor(0xFFFF6600);
        } else {
            holder.tvUrgency.setTextColor(0xFF16803C);
        }

        // Call requester
        holder.btnCall.setOnClickListener(v -> {

            String phone = request.getContact();

            if (phone != null && !phone.trim().isEmpty()) {

                Intent intent = new Intent(
                        Intent.ACTION_DIAL,
                        Uri.parse("tel:" + phone)
                );

                v.getContext().startActivity(intent);
            }
        });
    }

    @Override
    public int getItemCount() {
        return requestList == null ? 0 : requestList.size();
    }

    public static class RequestViewHolder extends RecyclerView.ViewHolder {

        TextView tvBloodGroup;
        TextView tvPatient;
        TextView tvHospital;
        TextView tvCity;
        TextView tvUnits;
        TextView tvContact;
        TextView tvUrgency;

        Button btnCall;

        public RequestViewHolder(@NonNull View itemView) {
            super(itemView);

            tvBloodGroup = itemView.findViewById(R.id.tvRequestBloodGroup);
            tvPatient = itemView.findViewById(R.id.tvRequestPatient);
            tvHospital = itemView.findViewById(R.id.tvRequestHospital);
            tvCity = itemView.findViewById(R.id.tvRequestCity);
            tvUnits = itemView.findViewById(R.id.tvRequestUnits);
            tvContact = itemView.findViewById(R.id.tvRequestContact);
            tvUrgency = itemView.findViewById(R.id.tvRequestUrgency);

            btnCall = itemView.findViewById(R.id.btnRequestCall);
        }
    }
}
