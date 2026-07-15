/*
Question 15 (Hard):
Create a class called Ticket with:
 
A private field passengerName (String)
A private field seatNumber (int)
A private field fare (double)
A private static field totalTicketsSold (int), starts at 0
A private static field totalRevenue (double), starts at 0.0
A private static final field SERVICE_TAX_RATE (double), set to 0.05 (5% tax — this is a constant, so it uses final and by convention should be in ALL_CAPS)

Write a constructor that takes passengerName, seatNumber, and a base fare. Inside the constructor:

Calculate the final fare as: fare + (fare * SERVICE_TAX_RATE) and store that as this ticket's fare
Increment totalTicketsSold by 1
Add this ticket's final fare to totalRevenue

Write a getter getFare() (instance).
Write a static getter getTotalRevenue() and another static getter getTotalTicketsSold().
In main:

Create three Ticket objects with different passengers, seat numbers, and base fares of your choice (e.g., 500, 750, 1200).
Print each ticket's final fare using getFare().
Print Ticket.getTotalTicketsSold() and Ticket.getTotalRevenue().

This introduces the final keyword for constants — a final field, once assigned, cannot be changed afterward. Give it a try, and ask if you need clarification on final.
*/

public class Ticket {

	private String passengerName;
    private int seatNumber;
    private double fare;
    private static int totalTicketsSold = 0;
    private static double totalRevenue = 0.0;
    private static final double SERVICE_TAX_RATE = 0.05;
	
	public Ticket(String passengerName, int seatNumber, double fare) {
		this.passengerName = passengerName;
		this.seatNumber = seatNumber;
		
		this.fare = fare + (fare * SERVICE_TAX_RATE);
		
		totalTicketsSold = totalTicketsSold + 1;
		totalRevenue = totalRevenue + this.fare;
		
	}
	
	public double getFare(){
		return fare;
	}
	
	public static double getTotalRevenue(){
	return totalRevenue;
	}
	
	public static int getTotalTicketsSold(){
	return totalTicketsSold;
	}
	
	public static void main(String []args) {
		Ticket t1 = new Ticket("Shabaz", 101, 500);
		Ticket t2 = new Ticket("Rahul", 205, 750);
		Ticket t3 = new Ticket("Priya", 310, 1200);
		
		System.out.println("Total fare Ticket1 is: " +t1.getFare());
		System.out.println("Total fare Ticket2 is: " +t2.getFare());
		System.out.println("Total fare Ticket3 is: " +t3.getFare());
		
		System.out.println("Total Revenue is: " +Ticket.getTotalRevenue());
		
		System.out.println("Total Tickets sold is: " +Ticket.getTotalTicketsSold());
		
	}
	
}