package com.java.ARS;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
	// Has - A Relaionship
	static List<Flight> flightList = new ArrayList<Flight>();
	static List<Reservations> reserve = new ArrayList<Reservations>();

	static Scanner scan = new Scanner(System.in);

	public static void main(String[] args) {

		flightList.add(new Flight(0707, "Chennai", 7));
		flightList.add(new Flight(1818, "Banglore", 4));
		flightList.add(new Flight(4545, "Mumbai", 9));

		while (true) {
			System.out.println("------ Airline Reservation System ------");
			System.out.println("1. Display Available Flights");
			System.out.println("2. Book A Flight");
			System.out.println("3. View Reservation");
			System.out.println("4. Cancle the Reservation");
			System.out.println("5. Exit");

			System.out.println("Choose the correct option: ");
			int chice = getValidIntegerInput();
			switch (chice) {
			case 1: {
				displayAvailableSeats();
				break;
			}
			case 2: {
				bookFlight();
				break;
			}
			case 3: {
				viewReservation();
				break;
			}
			case 4: {
				cancleBooking();
				break;
			}
			case 5: {
				System.out.println("Exiting The System......");
				scan.close();
				System.exit(0);
			}
			default: {
				System.out.println("Invalid Option, Please Try Again.....");
			}
			}
		}
	}

	private static void cancleBooking() {
		System.out.println("Enter the name to cancle the flight...");
		String name = scan.next();
		Reservations reserveToCancle = null;
		for (Reservations r : reserve) {
			if (r.getName().equalsIgnoreCase(name)) {
				reserveToCancle = r;
				break;
			}
		}
		if (reserveToCancle != null) {
			Flight flight = reserveToCancle.getFlight();
			flight.setAvailableSeats(flight.getAvailableSeats() + 1);
			reserve.remove(reserveToCancle);
			System.out.println("Reservation Cancled Successfully...!!!");
		} else {
			System.out.println("No reservation made with " + name);
		}

	}

	private static void viewReservation() {
		if (reserve.isEmpty()) {
			System.out.println("Reservations are not done yet..!!");
		} else {
			System.out.println("\n--- Reservations ---");
			for (Reservations reservations : reserve) {
				System.out.println("Passanger Name: " + reservations.getName());
				System.out.println("Flight Number" + reservations.getFlight().getFlightNumber());
				System.out.println("Destination: " + reservations.getFlight().getDestination());
			}
		}

	}

	private static void bookFlight() {
		displayAvailableSeats();
		System.out.println("Enter the flight number to book a ticket");
		int flightNumber = getValidIntegerInput();
		Flight selectedFlight = null;
		for (Flight flight : flightList) {
			if (flight.getFlightNumber() == flightNumber) {
				// sending the whole found Flight to selectedFlight
				selectedFlight = flight;
				break;
			}
		}
		if (selectedFlight == null) {
			System.out.println("Invalid Flight number, Plaese Enter the valid flight number...");
			return;
		}

		if (selectedFlight.getAvailableSeats() > 0) {
			System.out.println("Enter your name");
			String name = scan.next();
			Reservations reservations = new Reservations(name, selectedFlight);
			reserve.add(reservations);
			selectedFlight.decreaseAvailableSeats();
			System.out.println("Booking successfull..!!");
		} else {
			System.out.println("Seats are not available in selected flight...");
		}

	}

	private static void displayAvailableSeats() {
		System.out.println("\n--- Avaiable Flights ---");
		for (Flight f : flightList) {
			System.out.println("Flight Number: " + f.getFlightNumber() + " , Destination: " + f.getDestination()
					+ ", Available Seats: " + f.getAvailableSeats());
		}

	}

	private static int getValidIntegerInput() {
		while (!scan.hasNextInt()) {
			System.out.println("Please enter the proper number");
			scan.nextInt();
		}
		return scan.nextInt();
	}
}
