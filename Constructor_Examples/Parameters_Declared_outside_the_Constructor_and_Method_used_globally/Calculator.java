//Create a class called Calculator. Write three overloaded methods, all named add:

//add(int a, int b) — returns the sum of two ints
//add(int a, int b, int c) — returns the sum of three ints
//add(double a, double b) — returns the sum of two doubles

//Each method should return the appropriate sum with the correct return type.
//In main, create a Calculator object and call all three versions of add(), printing each result.


public class Calculator {

public int add(int a, int b) {
return a+b;
}

public int add(int a, int b, int c) {
return a+b+c;
}

public double add(double a, double b) {
return a+b;
}

public static void main(String []args) {
Calculator c = new Calculator();

System.out.println(c.add(10,20));
System.out.println(c.add(10,20,40));
System.out.println(c.add(1234567.0,7896541.0));

}

}