package com.codealpha;

public class Room {
	int roomNumber;
    String type;
    boolean booked;

    Room(int roomNumber, String type) {

        this.roomNumber = roomNumber;
        this.type = type;
        this.booked = false;
    }


    void displayRoom() {

        System.out.println(
            "Room No: " + roomNumber +
            " | Type: " + type +
            " | Status: " + 
            (booked ? "Booked" : "Available")
        );
    }

}
