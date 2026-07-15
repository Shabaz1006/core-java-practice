/*
Question 1 (Basic)

Create a class named Vehicle with the following:

Instance variables

String brand
int speed

Constructor

Accept brand and speed as parameters and initialize the instance variables.

Method

displayDetails() should print:
Brand: Toyota
Speed: 120
*/

public class Vehicle{
	
	String brand;
	int speed;
	
	public Vehicle(String brand, int speed) {
		
	this.brand = brand;
	this.speed = speed;
	
	}
	
	public void displayDetails(){
	System.out.println("Vehicle brand is: " + brand + "\tVehicle speed is: " + speed);
	}
	
	public static void main(String []args) {
	
	Vehicle v1 = new Vehicle("Toyota", 120);
	
	v1.displayDetails();
	
	}
	
}