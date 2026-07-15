//Question 6:
//Create a class called BankAccount with:

//A static field bankName (String), set to "State Bank" by default
//An instance field accountHolder (String)
//An instance field balance (double)

//Write a constructor that takes accountHolder and an initial balance as parameters and sets them.
//Write an instance method deposit(double amount) that adds amount to balance, and prints the updated balance.
//Write a static method showBankName() that prints the bank's name.
//In main, create two BankAccount objects with different holders/balances, call deposit() on each with different amounts, and //call showBankName() once (on the class).
//Give it a try.

public class BankAccount {
	static String bankName = "State Bank";
	String accountHolder;
	double balance;
	
	public BankAccount(String accountHolder, double balance) {
		this.accountHolder = accountHolder;
		this.balance = balance;
	}
	
	public void deposit(double amount) {
    balance = balance + amount;
    System.out.println("The updated amount is: " + balance);
    }
	
	public static void showBankName() {
	System.out.println("Bank name is: " +bankName);	
	}	
		
	public static void main(String []args) {
		BankAccount b1 = new BankAccount("Shabaz", 1234567.00);
		BankAccount b2 = new BankAccount("Fayuma Khanam", 8765421.00);
		
		b1.deposit(5000);
		b2.deposit(10000);
		BankAccount.showBankName();
	}
}