package com.java.ARS;

public class Reservations {
	private String name;
	private Flight flight;

	public Reservations(String name, Flight flight) {
		super();
		this.name = name;
		this.flight = flight;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public Flight getFlight() {
		return flight;
	}

	public void setFlight(Flight flight) {
		this.flight = flight;
	}

	@Override
	public String toString() {
		return "Reservations [name=" + name + ", flight=" + flight + "]";
	}

}
