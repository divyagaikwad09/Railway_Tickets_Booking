package com.tka.Railway_Ticket_Reservation_System_BasicOOPS;

import java.util.Scanner;

class BookingService implements Bookable {
	static final int MAX = 1;

	Ticket[] tickets = new Ticket[MAX];
	static int index = 0;

	Scanner sc = new Scanner(System.in);

	@Override
	public void bookTickets() {
		if (index >= MAX) {
			System.out.println("No tickets available");
			return;
		}
		try {
			System.out.print("Enter name: ");
			String name = sc.next();

			System.out.print("Enter age: ");
			int age = sc.nextInt();

			Passenger p = new Passenger(name, age);

			tickets[index++] = new Ticket(p, "CONFIRMED");
			System.out.println("Ticket booked successfully");

		} catch (InvalidAgeException e) {
			System.out.println(e.getLocalizedMessage());
		} catch (Exception e) {
			System.out.println(e.getMessage());
		}
	}

	@Override
	public void showTickets() {
		for (int i = 0; i < tickets.length; i++) {
			if (tickets[i] == null) {
				continue;// skip
			}else {
				tickets[i].show();
			}
		}
	}

}
