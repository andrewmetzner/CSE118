package home;

import java.util.Scanner;

public class Q06_Traffic_light_sim {
	
	public static void main(String[] args) {
		while(true) {
			String color = getColor();
			color = color.toLowerCase();
			printLight(color);
		}
	}
	
	public static void printLight(String color) {
		switch (color) {
		case "red":
			System.out.println("Stop");
			break;
		case "yellow":
			System.out.println("Caution");
			break;
		case "green":
			System.out.println("Go");
			break;
		default:
			System.out.println("Invalid color");
		}
	}
	
	public static String getColor() {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a color: ");
		return sc.next();
	}

}
