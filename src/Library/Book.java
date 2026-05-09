package Library;

public class Book {
	
	private String ISBN;
	private String title;
	private String author;
	private boolean isAvailable;
	
	//constructor
	public Book(String ISBN, String title, String author) {
		this.ISBN = ISBN;
		this.title = title;
		this.author = author;
		this.isAvailable = true;
	}
	
	//getters
	public String getISBN() { return ISBN; }
	public String getTitle() { return title; }
	public String getAuthor() { return author; }
	public boolean isAvailable() { return isAvailable; }
	
	//setters
	public void SetAvailable(boolean available) {
		this.isAvailable = available;
	}
	
	@Override
	public String toString() {
		return "[" + ISBN + "]" + title + " by " + author + " : " + (isAvailable ? "Available" : "Borrowed");
	}

}
