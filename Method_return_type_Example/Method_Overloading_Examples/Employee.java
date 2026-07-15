public class Employee{
String empName;
double salary;

public Employee(){ // Default constructor or no parameter custorctor
empName = "Not Assigned";
salary = 0.0;
}

public Employee(String empName, double salary) { // Parameterized constructor
this.empName = empName;
this.salary = salary;
}

public void showDetails(){ // Method
System.out.println("The Name of the Employee is: " +empName);
System.out.println("The Salary of the Employee is: " +salary);
}

public static void main(String []args) {
Employee e1 = new Employee();
Employee e2 = new Employee("Shabaz", 100000);
e1.showDetails();
e2.showDetails();
}
}