package com.codealpha;

import java.util.ArrayList;

public class Hotel {

	 ArrayList<Room> rooms = new ArrayList<>();


	    void addRoom(Room room) {

	        rooms.add(room);
	    }


	    void showRooms() {

	        System.out.println("\nAvailable Rooms:");

	        for(Room r : rooms) {

	            r.displayRoom();
	        }
	    }


	    void bookRoom(int roomNo) {

	        for(Room r : rooms) {

	            if(r.roomNumber == roomNo && !r.booked) {

	                r.booked = true;

	                System.out.println("Room booked successfully");
	                return;
	            }
	        }

	        System.out.println("Room not available");
	    }


	    void cancelBooking(int roomNo) {

	        for(Room r : rooms) {

	            if(r.roomNumber == roomNo && r.booked) {

	                r.booked = false;

	                System.out.println("Booking cancelled");
	                return;
	            }
	        }

	        System.out.println("Booking not found");
	    }
}
