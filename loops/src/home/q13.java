package home;

import java.util.Scanner;

public class q13 {

	public static void main(String[] args) {
		String s = getStr();
		
		for (int i = 0; i < s.length(); i++) {
			String check = "" + s.charAt(i);
			
			if (check.equalsIgnoreCase("A")
					|| check.equalsIgnoreCase("E")
					|| check.equalsIgnoreCase("I")
					|| check.equalsIgnoreCase("O")
					|| check.equalsIgnoreCase("U")) {
				System.out.println(check);
			}
		}
	}
	
	private static String getStr() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string (it can be a sentence): ");
		return sc.nextLine();
	}

}
