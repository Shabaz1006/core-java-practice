/*
Question 13 (Medium-Hard):
Create a class called Account with:

A private field accountNumber (String)
A private field pin (int)
A private field balance (double)

Write a constructor that takes accountNumber, pin, and an initial balance, and sets all three fields directly (no validation needed in the constructor).
Write a method withdraw(int enteredPin, double amount) that:

First checks if enteredPin matches the stored pin. If not, print "Incorrect PIN!" and stop (don't proceed further).
If the PIN is correct, check if amount is greater than balance. If so, print "Insufficient funds!" and stop.
If both checks pass, subtract amount from balance and print "Withdrawal successful. New balance: " followed by the balance.

Write a getter getBalance() that returns the balance (no setter needed for balance — it should only change via withdraw()).

In main, create an Account object with pin 1234 and balance 5000. Try:

withdraw() with wrong pin 1111 and amount 1000 (should fail — wrong PIN)
withdraw() with correct pin 1234 and amount 10000 (should fail — insufficient funds)
withdraw() with correct pin 1234 and amount 2000 (should succeed)

Print the final balance using the getter after all three attempts.
*/

public class Account {
	
	private String accountNumber;
	private int pin;
	private double balance;
	
	public Account(String accountNumber, int pin, double balance) {
		this.accountNumber = accountNumber;
		this.pin = pin;
		this.balance = balance;
	}
	
	public void withdraw(int enteredPin, double amount) {
    if (enteredPin != pin) {
        System.out.println("Incorrect PIN!");
    } else {
        if (amount > balance) {
            System.out.println("Insufficient funds!");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful. New balance: " + balance);
        }
    }
	}
	
	public double getBalance(){
	return balance;	
	}

		public static void main(String []args){
		Account a1 = new Account("ACC001", 1234, 5000);
		
		a1.withdraw(1111,1000);
		
		a1.withdraw(1234,10000);
		
		a1.withdraw(1234,2000);
		
		System.out.println("The Balance Amount in your Account is: " + a1.getBalance());
		
		}
	
}