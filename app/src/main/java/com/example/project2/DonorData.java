
package com.example.project2;

import java.util.ArrayList;

public class DonorData {

    private static final ArrayList<Donor> donorList =
            new ArrayList<>();

    // Sample donor records
    static {

        donorList.add(new Donor(
                "Ali Ahmed",
                "O+",
                "Islamabad",
                "03001234567",
                "Available"
        ));

        donorList.add(new Donor(
                "Ahmed Khan",
                "A+",
                "Rawalpindi",
                "03111234567",
                "Available"
        ));

        donorList.add(new Donor(
                "Usman Ali",
                "B+",
                "Murree",
                "03221234567",
                "Available"
        ));

        donorList.add(new Donor(
                "Hassan Raza",
                "AB+",
                "Islamabad",
                "03331234567",
                "Unavailable"
        ));

        donorList.add(new Donor(
                "Bilal Ahmed",
                "O-",
                "Rawalpindi",
                "03441234567",
                "Available"
        ));

        donorList.add(new Donor(
                "Hamza Malik",
                "A-",
                "Murree",
                "03051234567",
                "Available"
        ));
    }

    // Return all donors
    public static ArrayList<Donor> getDonors() {
        return donorList;
    }

    // Add a new donor
    public static void addDonor(Donor donor) {

        if (donor != null) {
            donorList.add(donor);
        }
    }
}
