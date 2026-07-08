package lecture;

import java.util.Scanner;

public class Q06_review {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String color = getColor();
		printComment(color);
	}

	private static void printComment(String color) {
		// TODO Auto-generated method stub
		String message = switch(color) {
		case "red" -> "Stop";
		case "green" -> "Go";
		case "yellow" -> "Caution";
		default -> "Invalid color";
		};
		System.out.println(message);
	}

	private static String getColor() {
		// TODO Auto-generated method stub
		Scanner scanner = new Scanner(System.in);
		System.out.print("Enter the color: ");
		return scanner.nextLine().toLowerCase();
	}
	
	

}
