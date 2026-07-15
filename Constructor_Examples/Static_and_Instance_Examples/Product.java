//Question 7:
//Create a class called Product with:

//An instance field productName (String)
//An instance field price (double)
//A static field totalProductsSold (int), starts at 0
//A static field totalRevenue (double), starts at 0.0

//Write a constructor that takes productName and price, sets the fields, and also increments totalProductsSold by 1 and adds //price to totalRevenue (since creating a Product object represents a sale).
//Write an instance method showProduct() that prints the product's name and price.
//Write a static method showSalesSummary() that prints totalProductsSold and totalRevenue.
//In main, create four different Product objects (different names/prices), call showProduct() on each, then call //showSalesSummary() once at the end.

public class Product {
    String productName;
    double price;
    static int totalProductsSold = 0;
    static double totalRevenue = 0.0;

    public Product(String productName, double price) {
        this.productName = productName;
        this.price = price;
        totalProductsSold = totalProductsSold + 1;
        totalRevenue = totalRevenue + price;
    }

    public void showProduct() {
        System.out.println("Product Name is: " + productName + ", Product Price is: " + price);
    }

    public static void showSalesSummary() {
        System.out.println("Total Products Sold: " + totalProductsSold + ", Total Revenue is: " + totalRevenue);
    }

    public static void main(String[] args) {
        Product p1 = new Product("Produc1", 222.00);
        Product p2 = new Product("Produc2", 345.00);
        Product p3 = new Product("Produc3", 9999.00);
        Product p4 = new Product("Produc4", 12345.00);

        p1.showProduct();
        p2.showProduct();
        p3.showProduct();
        p4.showProduct();

        Product.showSalesSummary();
    }
}