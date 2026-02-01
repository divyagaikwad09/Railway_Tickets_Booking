 package com.tka.Railway_Ticket_Reservation_System_BasicOOPS;

public class Ticket {
	private static int counter =1;
	private Passenger passenger;
    private String status;
	private int ticketId;
    
    
	public Ticket(Passenger passenger, String status) {
        this.ticketId = counter++;
        this.passenger = passenger;
		this.status = status;
	}


	public void show() {
		System.out.println("Ticket ID: " + ticketId + ", Status: " + status);
        passenger.display();	}
	
	
}
