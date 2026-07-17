package com.codealpha;

import java.util.Scanner;

public class HotelReservationSystem {
	 public static void main(String[] args) {


	        Scanner sc = new Scanner(System.in);


	        Hotel hotel = new Hotel();


	        hotel.addRoom(new Room(101,"Single"));
	        hotel.addRoom(new Room(102,"Double"));
	        hotel.addRoom(new Room(103,"Deluxe"));


	        int choice;


	        do {

	            System.out.println("\n--- Hotel Menu ---");
	            System.out.println("1. Show Rooms");
	            System.out.println("2. Book Room");
	            System.out.println("3. Cancel Booking");
	            System.out.println("4. Exit");


	            System.out.print("Enter choice: ");
	            choice = sc.nextInt();


	            switch(choice) {


	            case 1:
	                hotel.showRooms();
	                break;


	            case 2:

	                System.out.print("Enter room number: ");
	                int book = sc.nextInt();

	                hotel.bookRoom(book);

	                break;


	            case 3:

	                System.out.print("Enter room number: ");
	                int cancel = sc.nextInt();

	                hotel.cancelBooking(cancel);

	                break;


	            case 4:

	                System.out.println("Thank you!");

	                break;


	            default:

	                System.out.println("Invalid choice");

	            }


	        } while(choice != 4);


	        sc.close();
	    }

}
