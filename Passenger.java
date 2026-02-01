package com.tka.Railway_Ticket_Reservation_System_BasicOOPS;

public class Passenger extends Person{

	public Passenger(String name, int age) throws InvalidAgeException {
		super(name, age);
		if(age<=0) {
			throw new InvalidAgeException("Age must be greater than zero");
		}
	}

	@Override
	public void display() {
System.out.println("Passenger Name :"+name+ " , Age :"+age);
System.out.println("------------------------------");
	}

}
