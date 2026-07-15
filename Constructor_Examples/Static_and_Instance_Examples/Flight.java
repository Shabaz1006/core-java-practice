/*
Question 10:
Create a class called Flight with:

An instance field flightNumber (String)
An instance field destination (String)
A static field airlineName (String), set to "SkyWings Airlines"
A static field totalSeatsBooked (int), starts at 0

Write a constructor that takes flightNumber, destination, and seatsBooked (int) as parameters. It should set flightNumber and destination, and add seatsBooked to totalSeatsBooked (not just increment by 1 this time — add the actual number passed in).

Write an instance method showFlightDetails() that prints the flight number and destination.

Write a static method showAirlineStats() that prints the airline name and total seats booked across all flights.

Write another static method resetSeatCount() that sets totalSeatsBooked back to 0.

In main, create three Flight objects with different flight numbers/destinations/seat counts, call showFlightDetails() on each, call showAirlineStats(), then call resetSeatCount(), then call showAirlineStats() again to confirm it's 0.
*/

public class Flight {
	String flightNumber;
	String destination;
	static String airlineName = "SkyWings Airlines";
	static int totalSeatsBooked = 0;
	
	public Flight(String flightNumber, String destination, int seatsBooked){
		
		this.flightNumber = flightNumber;
		this.destination = destination;
		
		totalSeatsBooked = totalSeatsBooked + seatsBooked;
	
	}
	
	public void showFlightDetails(){
	System.out.println("The Flight Number is: " + flightNumber + ", Destination is: " + destination);
	}
	
	public static void showAirlineStats() {
	System.out.println("Airline Name is: " + airlineName + ", Total Seats Booked across all flights: " + totalSeatsBooked);
	}
	
	public static void resetSeatCount(){
	totalSeatsBooked = 0;	
	}
	
	public static void main(String []args) {
		
	Flight f1 = new Flight("AI101", "Delhi", 180);
	Flight f2 = new Flight("EK505", "Dubai", 250);
	Flight f3 = new Flight("QR702", "Doha", 320);
	
	f1.showFlightDetails();
	f2.showFlightDetails();
	f3.showFlightDetails();
	
	Flight.showAirlineStats();
	Flight.resetSeatCount();
	
	Flight.showAirlineStats();
	
	}
}