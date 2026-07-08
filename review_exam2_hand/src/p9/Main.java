package p9;

public class Main {

	public static void main(String[] args) {
		Movie m1 = new Movie("Step Brothers", "Comedy", 150);
		Movie m2 = new Movie("Lord of the Rings", "Fantasy", 200);
		
		
		System.out.println(m1.isLongMovie()); // false
		System.out.println(m2.isLongMovie()); // true

	}

}
