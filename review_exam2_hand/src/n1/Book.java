package n1;

public class Book {
	private String name;
	private String genre;
	private int pages;
	
	public Book(String name, String genre, int pages) {
		this.name = name;
		this.genre = genre;
		this.pages = pages;
	}
	
	public boolean isLongBook() {
		return pages > 500;
	}
	
	public String toString() {
		return "[name = " + name + " ] [genre = " + genre + " ] [pages = " + pages + " ]";
	}
}
