//Question 8:
//Create a class called Library with:

//An instance field bookTitle (String)
//An instance field author (String)
//A static field totalBooksIssued (int), starts at 0
//A static field libraryName (String), set to "City Central Library"

//Write a constructor that takes bookTitle and author, sets both fields, and increments totalBooksIssued by 1 (each object //created represents a book being issued).
//Write an instance method showBookDetails() that prints the book's title and author.
//Write a static method showLibraryStats() that prints the library name and total books issued.
//In main, create three Library objects with different titles/authors, call showBookDetails() on each, then call //showLibraryStats() once at the end.

public class Library {
	
	String bookTitle;
	String author;
	static int totalBooksIssued = 0;
	static String libraryName = "City Central Library";
	
	public Library(String bookTitle, String author) {
		this.bookTitle = bookTitle;
		this.author = author;
		
		totalBooksIssued = totalBooksIssued + 1;
	}
	
	public void showBookDetails(){
	System.out.println("Book Titel is: " + bookTitle + ", Author of the Book is: " + author); 
	}
	
	public static void showLibraryStats(){
		System.out.println("\n Library Name is: " + libraryName + ", total Books issues is: " + totalBooksIssued);
	}
	
	public static void main(String []args) {
	Library l1 = new Library("Java", "Shabaz");
	Library l2 = new Library("Python", "Fayuma Khanam");
	Library l3 = new Library("C++", "Umme Kulsum");
	l1.showBookDetails();
	l2.showBookDetails();
	l3.showBookDetails();
	
	Library.showLibraryStats();
	}
}