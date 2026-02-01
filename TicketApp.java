package com.tka.Railway_Ticket_Reservation_System_BasicOOPS;
import java.util.Scanner;

public class TicketApp {
/*
 * “This project demonstrates all OOPS concepts using proper layering, 
 * abstraction, encapsulation, inheritance, exception handling
 * , arrays, and clean main method design.”
 */
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		Bookable service = new BookingService();// dynamic dispatch

		while (true) {
			System.out.println("🎟️ Ticket Reservation System");
			System.out.println("1.Book Ticket");
			System.out.println("2.Show Ticket");
			System.out.println("3.Exit");
			System.out.println("-----------------------------");

			int choice = sc.nextInt();

			switch (choice) {
			case 1:
				service.bookTickets();
				break;

			case 2:
				service.showTickets();
				break;

			case 3:
				System.out.println("Thank you ,visit Again !");
				break;

			default:
				System.out.println("Invalid choice");
			}
			if (choice == 3) {
				break; // exit loop

			}

		}
		System.out.println("🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️🎟️");
	}
}
/*
 * Got it 👍
Below is a **VERY SHORT, VOCABULARY-STYLE SUMMARY** based **exactly on your code**, so you can answer fast in interview when they ask **“explain your code structure”**.

You can **read this like bullet answers**.

---

## 🔹 Project Vocabulary & Role Summary (Based on Your Code)

### ✅ **Interface – `Bookable`**

* **What it is:** Interface
* **Why used:** To define booking rules
* **Methods:** `bookTicket()`, `showTickets()`
* **Who implements it:** `BookingService`

👉 *Meaning:* “Interface defines **what to do**, not how.”

---

### ✅ **Service Class – `BookingService`**

* **What it is:** Business logic class
* **Implements:** `Bookable`
* **What it does:**

  * Books tickets
  * Shows tickets
  * Handles exceptions
* **Uses:** Array, loop, try-catch

👉 *Meaning:* “Service class contains **actual logic**.”

---

### ✅ **Abstract Class – `Person`**

* **What it is:** Abstract parent class
* **Why used:** To share common properties
* **Variables:** `name`, `age`
* **Abstract method:** `display()`

👉 *Meaning:* “Abstract class gives **base structure**.”

---

### ✅ **Child Class – `Passenger`**

* **What it is:** Child class
* **Extends:** `Person`
* **What it does:**

  * Implements `display()`
  * Validates age
* **Uses:** `super`, custom exception

👉 *Meaning:* “Passenger **is-a** Person.”

---

### ✅ **Entity Class – `Ticket`**

* **What it is:** Data holder class
* **Stores:**

  * Ticket ID
  * Status
  * Passenger object
* **Concepts used:**

  * `private` → encapsulation
  * `static` → auto ID
  * `final` → fixed ticket ID

👉 *Meaning:* “Ticket class holds **ticket data**.”

---

### ✅ **Exception – `InvalidAgeException`**

* **What it is:** Custom exception
* **Why used:** Age validation
* **Thrown when:** Age ≤ 0

👉 *Meaning:* “Custom exception handles **business rule errors**.”

---

### ✅ **Main Class – `TicketApp`**

* **What it is:** Controller class
* **Contains:** `main()`
* **What it does:**

  * Shows menu
  * Calls service methods
* **What it does NOT do:** Business logic

👉 *Meaning:* “Main class only **controls flow**.”

---

## 🧠 **One-Look Summary (Interview Gold)**

> “Bookable defines rules, BookingService implements logic, Person is abstract parent, Passenger is child, Ticket stores data, exception validates input, and main controls the flow.”

---

## ⚡ **Ultra-Short Version (If interviewer rushes)**

> “Interface defines operations, service implements logic, abstract class gives base, child extends it, ticket stores data, exception validates, and main only calls methods.”

If you want:

* 🧠 **Why each class is needed (1-line why)**
* ❓ **Follow-up interview questions**
* 🎬 **30-sec spoken version**

Just tell me 👍

 */
