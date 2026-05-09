package Library;

import java.util.ArrayList;
import java.util.List;

public class User {

	private String userID;
	private String name;
	private List<Book> borrowedBooks;
	
	//constructor
	public User(String userID, String name) {
		this.userID = userID;
		this.name = name;
		this.borrowedBooks = new ArrayList<>();
	}
	
	//getters
	public String getUserID() { return userID; }
	public String getName() { return name; }
	public List<Book> getBorrowedBooks() { return borrowedBooks; }
	
	//setters
	public void borrowBook(Book book) {
		borrowedBooks.add(book);
	}
	
	public void returnBook(Book book) {
        borrowedBooks.remove(book);
    }
	
	@Override
	public String toString() {
		return "[" + userID + "]" + name + " | Books borrowed: " + borrowedBooks.size();
	}
	
}
