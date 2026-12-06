
package com.example.project2;

public class Donor {

    private String name;
    private String bloodGroup;
    private String city;
    private String phone;
    private String availability;

    // Constructor with all details
    public Donor(String name, String bloodGroup, String city,
                 String phone, String availability) {

        this.name = name;
        this.bloodGroup = bloodGroup;
        this.city = city;
        this.phone = phone;
        this.availability = availability;
    }

    // Constructor without availability
    public Donor(String name, String bloodGroup,
                 String city, String phone) {

        this(name, bloodGroup, city, phone, "Available");
    }

    public String getName() {
        return name;
    }

    public String getBloodGroup() {
        return bloodGroup;
    }

    public String getCity() {
        return city;
    }

    public String getPhone() {
        return phone;
    }

    public String getAvailability() {
        return availability;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public void setAvailability(String availability) {
        this.availability = availability;
    }
}
