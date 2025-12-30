package com.module;

import java.util.Scanner;

class Booking {
	String name;
	int passengers;
	int distance;

	Booking(String name, int passengers, int distance) {
		this.name = name;
		this.passengers = passengers;
		this.distance = distance;

	}

	void calculatePrice() {
		System.out.println("Price calculation not available.");
	}
}

class BusBooking extends Booking {
	BusBooking(String name, int passengers, int distance) {
		super(name, passengers, distance);
	}

	double perkm = 5.0;

	void calculatePrice() {
		double price = distance * passengers * 5;
		System.out.println("Bus ticket price: RS " + price);
	}
}

public class TravelBooking {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.println("enter passenger name");
		String nam = sc.nextLine();

		System.out.print("Enter No of Passengers ");
		int pass = sc.nextInt();

		System.out.print("Enter Distance in km ");
		int dis = sc.nextInt();

		Booking b = new BusBooking(nam, pass, dis);
		b.calculatePrice();
	}
}
