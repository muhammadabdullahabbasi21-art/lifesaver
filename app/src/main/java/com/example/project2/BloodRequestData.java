
package com.example.project2;

import java.util.ArrayList;

public class BloodRequestData {

    public static ArrayList<BloodRequest> getRequests() {

        ArrayList<BloodRequest> requestList = new ArrayList<>();

        // Request 1
        requestList.add(new BloodRequest(
                "Ali Ahmed",
                "O+",
                "PIMS Hospital",
                "Islamabad",
                "2 Bags",
                "03001112223",
                "Urgent"
        ));

        // Request 2
        requestList.add(new BloodRequest(
                "Sara Khan",
                "A+",
                "Holy Family Hospital",
                "Rawalpindi",
                "1 Bag",
                "03112223334",
                "Normal"
        ));

        // Request 3
        requestList.add(new BloodRequest(
                "Usman Malik",
                "B+",
                "CMH Hospital",
                "Rawalpindi",
                "3 Bags",
                "03223334445",
                "Urgent"
        ));

        // Request 4
        requestList.add(new BloodRequest(
                "Hassan Raza",
                "AB+",
                "THQ Hospital",
                "Murree",
                "1 Bag",
                "03334445556",
                "Normal"
        ));

        // Request 5
        requestList.add(new BloodRequest(
                "Ayesha Noor",
                "O-",
                "Polyclinic Hospital",
                "Islamabad",
                "2 Bags",
                "03445556667",
                "Critical"
        ));

        return requestList;
    }
}
