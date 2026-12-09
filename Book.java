package self;
import java.util.*;
//5. Write a Java program to create a class called "Book" with attributes for title, author, and ISBN, 
//and methods to add and remove books from a collection.

public class Book {
	private String title;
	private String author;
	private int ISBN;
	
	public Book(String title,String author,int ISBN) {
		this.title=title;
		this.author=author;
		this.ISBN=ISBN;
		
	}
     public String getTitle() {
    	 return title;
     }
     public void setTitle(String title) {
    	 this.title=title;
     }
     public String getAuthor() {
    	 return author;
     }
     public void setAuthor(String author) {
    	 this.author=author;
     }
     public int getisbn() {
    	 return ISBN;
     }
     public void setisbn(int ISBN) {
    	 this.ISBN=ISBN;
     }
     private static ArrayList<Book> bookCollection = new ArrayList<Book>();


     public static void addBook(Book book) {
         bookCollection.add(book);
     }
     public static void removeBook(Book book) {
    	 bookCollection.remove(book);
     }
     public static ArrayList<Book> getBookCollection() {
    	 return bookCollection;
     }
	public static void main(String[] args) {
		
		Book book1=new Book("C language","Dennis Ritchie B", 97);
        Book book2 = new Book("An Introduction to Python", "Guido van Rossum", 45);

        book1.addBook(book1);
        book2.addBook(book2);
        
        for (Book book : bookCollection) {
             System.out.println(book.getTitle() + " by " + book.getAuthor() + ", ISBN: " + book.getisbn());
        }
	}

}
