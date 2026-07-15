/*
Question 14 (Hard):
Create a class called Inventory with:

A private field itemName (String)
A private field quantity (int)
A private static field totalItemsInStock (int), starts at 0 (shared across all items, tracks grand total quantity across the whole inventory)

Write a constructor that takes itemName and an initial quantity. If quantity is negative, set it to 0 instead (don't reject — just correct it silently) and still add whatever the corrected quantity is to totalItemsInStock.

Write a method addStock(int amount) that:

If amount is negative, print "Cannot add negative stock!" and stop.
Otherwise, add amount to this item's quantity AND add amount to totalItemsInStock.

Write a method removeStock(int amount) that:

If amount is negative, print "Cannot remove negative stock!" and stop.
If amount is greater than this item's current quantity, print "Not enough stock to remove!" and stop.
Otherwise, subtract amount from this item's quantity AND subtract amount from totalItemsInStock.

Write a getter getQuantity() (instance) and a static getter getTotalItemsInStock().
In main:

Create item1 with ("Pen", 100)
Create item2 with ("Notebook", -50) (should silently correct to 0)
Call item1.addStock(50)
Call item2.addStock(-10) (should fail)
Call item1.removeStock(30)
Call item2.removeStock(1000) (should fail — not enough stock)
Print item1.getQuantity(), item2.getQuantity(), and Inventory.getTotalItemsInStock()
*/

public class Inventory {
	
	private String itemName;
	private int quantity;
	private static int totalItemsInStock = 0;
	
	public Inventory(String itemName, int quantity) {
	this.itemName = itemName;
	
	if (quantity < 0) {
    quantity = 0;
	}	
	this.quantity = quantity;
	
	totalItemsInStock = totalItemsInStock + quantity;
	}
	
	public void addStock(int amount) {
    if (amount < 0) {
        System.out.println("Cannot add negative stock!");
    } else {
        quantity = quantity + amount;
        totalItemsInStock = totalItemsInStock + amount;
    }
	}
	
	public void removeStock(int amount) {
    if (amount < 0) {
        System.out.println("Cannot remove negative stock!");
    } else {
        if (amount > quantity) {
            System.out.println("Not enough stock to remove!");
        } else {
            quantity = quantity - amount;
            totalItemsInStock = totalItemsInStock - amount;
        }
    }
}

	public int getQuantity(){
		return quantity;
	}
	
	public static int getTotalItemsInStock(){
		return totalItemsInStock;		
	}

	public static void main(String []args){
		Inventory item1 = new Inventory("Pen", 100);
		Inventory item2 = new Inventory("Notebook", -50);
		
		item1.addStock(50);
		item2.addStock(-10);
		item1.removeStock(30);
		item2.removeStock(1000);
		
		System.out.println("Item1 quantity is: " +item1.getQuantity());
		
		System.out.println("Item2 quantity is: " +item2.getQuantity());
		
		System.out.println("Total Items in Stock is: " +Inventory.getTotalItemsInStock());
		
	}
	
}