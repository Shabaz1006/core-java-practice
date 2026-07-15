/*

Create a class called Temperature with:

A private field celsius (double)

Write a getter getCelsius() that returns the value.
Write a setter setCelsius(double celsius) that only accepts values between -273.15 and 1000 (inclusive) — since -273.15°C is absolute zero, anything lower is physically invalid. Print "Invalid temperature!" if out of range.
Write an additional method getFahrenheit() that returns the current celsius value converted to Fahrenheit (formula: F = (C * 9/5) + 32) — don't store Fahrenheit as a separate field, calculate it on the fly from celsius.
In main, create a Temperature object, try setting it to -300 (should be rejected), then set it to 37 (should succeed), then print both getCelsius() and getFahrenheit().

*/

public class Temperature {
	
	private double celsius;
	
	public double getCelsius(){
		return  celsius;
	}
	
	public void setCelsius(double celsius){
		if (celsius >= -273.15 && celsius <= 1000) {
    this.celsius = celsius;
	} else {
    System.out.println("Invalid temperature!");
	}
	}
	
	public double getFahrenheit() {
    return (celsius * 9.0/5) + 32;
	}
	
	public static void main(String []args){
		
	Temperature t1 = new Temperature();
	t1.setCelsius(-300);
	t1.setCelsius(37);
	System.out.print(t1.getCelsius());
	System.out.print(t1.getFahrenheit());
	
	}
}