
package com.example.project2;

public class BloodRequest {

    private String patientName;
    private String bloodGroup;
    private String hospital;
    private String city;
    private String units;
    private String contact;
    private String urgency;

    public BloodRequest(
            String patientName,
            String bloodGroup,
            String hospital,
            String city,
            String units,
            String contact,
            String urgency) {

        this.patientName = patientName;
        this.bloodGroup = bloodGroup;
        this.hospital = hospital;
        this.city = city;
        this.units = units;
        this.contact = contact;
        this.urgency = urgency;
    }

    public String getPatientName() {
        return patientName;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getHospital() {
        return hospital;
    }

    public String getCity() {
        return city;
    }

    public String getUnits() {
        return units;
    }

    public String getContact() {
        return contact;
    }

    public String getUrgency() {
        return urgency;
    }
}
