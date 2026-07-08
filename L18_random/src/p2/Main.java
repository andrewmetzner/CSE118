package p2;

import java.util.Random;

public class Main {

	public static void main(String[] args) {
		Random rand = new Random();
		System.out.println(rand.nextDouble()); // btwn 0.0 and 1.0, never 1.0
		System.out.println(rand.nextDouble(10)); // btwn 0.0 - 10.0, never 10.0
		System.out.println(rand.nextDouble(5, 10) + "\n"); // btwn 5.0 - 10.0, never 10.0
		
		System.out.println(rand.nextInt()); // btwn -2 bil to 2 bil (int range)
		System.out.println(rand.nextInt(10)); // btwn 0- 10, never 10
		System.out.println(rand.nextInt(5, 10) + "\n"); // btwn 5 - 10, never 10
		
		System.out.println(rand.nextBoolean()); // true or false, coin flip
	}

}
