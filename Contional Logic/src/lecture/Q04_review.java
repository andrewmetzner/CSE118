package lecture;

import java.util.Scanner;

public class Q04_review {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String username = getLoginInfo("Username");
		String password = getLoginInfo("Password");
		login(username, password);
	}

	private static void login(String username, String password) {
		if(username.equalsIgnoreCase("admin") && password.equals("1234")) { // in real world, usernames usually are not case sensitive
			System.out.println("Login successful.");
		} else {
			System.out.println("Invalid login.");
		}
	}

	private static String getLoginInfo(String flag) {
		Scanner scanner = new Scanner(System.in);
		System.out.println("Enter your " + flag + ": ");
		return scanner.nextLine();
	}

	

}
