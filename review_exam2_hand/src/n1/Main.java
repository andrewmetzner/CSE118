package n1;

public class Main {

	public static void main(String[] args) {
		Book b1 = new Book("Lord of the Rings", "Fantasy", 750);
		Book b2 = new Book("The Outsiders", "YA Fiction", 150);
		
		System.out.println(b1);
		System.out.println(b1.isLongBook());
		System.out.println(b2);
		System.out.println(b2.isLongBook());

	}

}
