package p1;

import java.util.Scanner;
import java.util.Random;

public class RandomNumberGenerator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		while (true) {
			Random random = new Random();
			System.out.println(random.nextInt(1, 22));
			sc.nextLine();
		}
	}

}
