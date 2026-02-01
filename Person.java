package com.tka.Railway_Ticket_Reservation_System_BasicOOPS;
//Abstract class - cannot create object directly

public abstract class Person {
	String name;
	int age;
	// Constructor of abstract class

	public Person(String name, int age) {
		this.name = name;
		this.age = age;
	}

	// Abstract method (no body)
	public abstract void display();

}
