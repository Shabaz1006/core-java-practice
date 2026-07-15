/*
Question 16:
Design a class for a Movie Theater Seat Booking system. 
Each seat booking should track the customer's name and seat number. The theater name is the same for every booking. Track the total number of seats booked so far (shared across all bookings), and there's a fixed booking fee of ₹50 added to every ticket (this fee never changes). When a booking is made, calculate the total price as ticketPrice + bookingFee. Provide a way to retrieve an individual booking's total price, and a way to retrieve the total number of seats booked and total revenue collected so far.

class TheaterSeatBooking

Fields: customerName (instance), seatNumber (instance), totalPrice (instance — new), theaterName (static, initialized directly), BOOKING_FEE (static final), totalSeatsBooked (static), totalRevenue (static)

Constructor: takes customerName, seatNumber, ticketPrice (new parameter) — calculates and stores totalPrice, increments totalSeatsBooked, adds to totalRevenue

Methods: getTotalPrice() (instance — new), getTotalSeatsBooked() (static), getTotalRevenue() (static)

main: create 3 bookings (now with a ticket price each), print each one's total price, print total seats booked, print total revenue
*/

public  class TheaterSeatBooking	{

		private String 	customerName;
		private int seatNumber;
		private double totalPrice;
		private static String theaterName = "New Theater Just Now Launched";
		private static final int BOOKING_FEE = 50;
		private static int totalSeatsBooked = 0;
		private static double totalRevenue = 0.0;
		
		public TheaterSeatBooking(String customerName, int seatNumber, double totalPrice) {
					this.customerName = customerName;
					this.seatNumber = seatNumber;
					
					this.totalPrice = totalPrice + BOOKING_FEE;
					
					totalSeatsBooked = totalSeatsBooked + 1;
					totalRevenue = totalRevenue + this.totalPrice;
		}
		
		public double getTotalPrice() {
		return totalPrice;
		}
		
		public static int getTotalSeatsBooked() {
		return totalSeatsBooked;
		}
		
		public static double getTotalRevenue() {
		return totalRevenue;
		}
		
		
		public static void main(String []args) {

			TheaterSeatBooking b1 = new TheaterSeatBooking("Shabaz", 12, 500.00);
			TheaterSeatBooking b2 = new TheaterSeatBooking("Aqsa", 25, 750.50);
			TheaterSeatBooking b3 = new TheaterSeatBooking("Rahul", 8, 1200.75);
			
			System.out.println("Booking 1 Total price: " +b1.getTotalPrice());
			System.out.println("Booking 2 Total price: " +b2.getTotalPrice());
			System.out.println("Booking 3 Total price: " +b3.getTotalPrice());
			
			System.out.println("Total seats booked: " +TheaterSeatBooking.getTotalSeatsBooked());
			System.out.println("Total revenue booked: " +TheaterSeatBooking.getTotalRevenue());
			
		
		}
	
}