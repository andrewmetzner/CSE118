package home;

import java.util.Scanner;

public class Q11 {
	
	public static void main(String[] args) {
		while (true) {	
			int temp = getTemp();
			System.out.println(tempFeeling(temp));
		}
	}
	
	public static String tempFeeling(int temp) {
		return temp < 32 ? "Freezing" : temp <= 50 ? "Cold" : temp <= 85 ? "Warm" : "Hot"; 
	}
	
	public static int getTemp() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a temp: ");
		return sc.nextInt();
	}

}
