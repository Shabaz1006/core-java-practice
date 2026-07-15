public class Book{
String title;
double price;

public Book(String title, double price) {
this.title = title;
this.price = price;
}

public void displayBook(){
System.out.println("The title of the Book is: " +title);
System.out.println("The Price of the Book is: " +price);
}

public static void main(String []args) {

Book b = new Book("Java", 3000);
b.displayBook();
}
}