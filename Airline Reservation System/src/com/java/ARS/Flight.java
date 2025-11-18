package com.java.ARS;

public class Flight {
	private int flightNumber;
	private String destination;
	private int availableSeats;

	public Flight(int flightNumber, String destination, int availableSeats) {
		super();
		this.flightNumber = flightNumber;
		this.destination = destination;
		this.availableSeats = availableSeats;
	}

	public int getFlightNumber() {
		return flightNumber;
	}

	public void setFlightNumber(int flightNumber) {
		this.flightNumber = flightNumber;
	}

	public String getDestination() {
		return destination;
	}

	public void setDestination(String destination) {
		this.destination = destination;
	}

	public int getAvailableSeats() {
		return availableSeats;
	}

	public void setAvailableSeats(int availableSeats) {
		this.availableSeats = availableSeats;
	}

	@Override
	public String toString() {
		return "Flight [flightNumber=" + flightNumber + ", destination=" + destination + "]";
	}

	public void decreaseAvailableSeats() {
		if (availableSeats > 0) {
			availableSeats--;
		}
	}

}
