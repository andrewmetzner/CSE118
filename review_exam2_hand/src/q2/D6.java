package q2;

import java.util.Random;
import java.util.Scanner;

public class D6 {

	public static void main(String[] args) {
		Random rand = new Random();
		Scanner sc = new Scanner(System.in);
		
		while(true) {
			System.out.print("[hit enter to roll]");
			sc.nextLine();
			int d1 = rand.nextInt(6)+1;
			int d2 = rand.nextInt(6)+1;
			int d3 = rand.nextInt(6)+1;
			int d4 = rand.nextInt(6)+1;
			
			System.out.println(d1);
			System.out.println(d2);
			System.out.println(d3);
			System.out.println(d4);
			System.out.println("total: " + (d1 + d2 + d3 + d4));
		}
	}

}
