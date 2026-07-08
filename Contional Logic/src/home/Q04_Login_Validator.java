package home;

import java.util.Scanner;

public class Q04_Login_Validator {

	public static void main(String[] args) {
		while (true) {
			String username = getUsername();
			String password = getPassword();
			
			System.out.println(validator(username, password));
		}
	}
	
	public static String validator(String username, String password) {
		return username.equals("admin") && password.equals("1234") ? "Login successful" : "Invalid login";
	}
	
	public static String getUsername() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Username: ");
		return scanner.nextLine();
	}
	
	public static String getPassword() {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Password: ");
		return scanner.nextLine();
	}
	
}
