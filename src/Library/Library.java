package Library;

import java.util.ArrayList;
import java.util.List;

public class Library {

	private List<Book> books;
	private List<User> users;
	
	//constructor
	public Library() { 
		this.books = new ArrayList<>();
		this.users = new ArrayList<>();
	}
	
	//Book management
	public void addBook(Book book) {
        books.add(book);
        System.out.println("Book added: " + book.getTitle());
    }
	
	 public void removeBook(String ISBN) {
	        books.removeIf(book -> book.getISBN().equals(ISBN));
	        System.out.println("Book removed.");
	    }
	 
	 public void listAllBooks() {
		 if (books.isEmpty()) {
			 System.out.println("No books in the library.");
			 return;
		 }
		 
		 for (Book book : books) {
			 System.out.println(book);
		 }
	 }
	 
	 //user management
	 public void registerUser(User user) {
	        users.add(user);
	        System.out.println("User registered: " + user.getName());
	    }
	 
	 public void listAllUsers() {
	        if (users.isEmpty()) {
	            System.out.println("No users registered.");
	            return;
	        }
	        for (User user : users) {
	            System.out.println(user);
	        }
	    }
	 
	 //borrow and return books
	 public void borrowBook(String userID, String ISBN) {
		 User user = findUser(userID);
		 Book book = findBook(ISBN);
		 
		 if (user == null) { System.out.println("User not found."); return; }
	     if (book == null) { System.out.println("Book not found."); return; }
	     if (!book.isAvailable()) { System.out.println("Book is already borrowed."); return; }

	     book.SetAvailable(false);
	     user.borrowBook(book);
	     System.out.println(user.getName() + " borrowed: " + book.getTitle());
	 }
	 
	 public void returnBook(String userID, String ISBN) {
	        User user = findUser(userID);
	        Book book = findBook(ISBN);

	        if (user == null) { System.out.println("User not found."); return; }
	        if (book == null) { System.out.println("Book not found."); return; }

	        book.SetAvailable(true);
	        user.returnBook(book);
	        System.out.println(user.getName() + " returned: " + book.getTitle());
	    }
	 
	 // Search
	 public void searchByTitle(String title) {
		 for (Book book : books) {
			 if (book.getTitle().toLowerCase().contains(title.toLowerCase())) {
				 System.out.println(book);
	            }
	        }
	    }
	    
	// Helpers
	 private User findUser(String userID) {
		 for (User user : users) {
			 if (user.getUserID().equals(userID)) return user;
			 }
		 return null;
	    }

	 private Book findBook(String isbn) {
		 for (Book book : books) {
			 if (book.getISBN().equals(isbn)) return book;
			 }
		 return null;
	    }
	
}
