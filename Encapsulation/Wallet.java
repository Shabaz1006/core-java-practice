/*
Question 11:
Create a class called Wallet with:

A private field balance (double)

Write a getter method getBalance() that returns the balance.
Write a setter method setBalance(double balance) that sets the balance, but only if the value is 0 or greater (reject negative values — print "Invalid balance!" if negative, and don't update).
In main, create a Wallet object, try setting the balance to -500 (should be rejected), then set it to 1500 (should succeed), then print the balance using the getter.
Give it a try.
*/

public class Wallet {
    private double balance;

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }

    public static void main(String[] args) {
        Wallet w1 = new Wallet();
        w1.setBalance(-500);   // rejected
        w1.setBalance(1500);   // accepted
        System.out.println(w1.getBalance());
    }
}