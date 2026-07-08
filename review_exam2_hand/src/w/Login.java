package w;

import java.util.Scanner;

public class Login {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		String username = getLoginInfo("username");
		String password = getLoginInfo("password");
	
		login(username, password);
	}
	
	private static void login(String username, String password) {
		if(username.equalsIgnoreCase("admin") && password.equals("1234")
			) {
			System.out.println("Login successful!");
		} else {
			System.out.println("Invalid login info.");
		}
	}
	
	private static String getLoginInfo(String flag) {
		System.out.print("Enter your " + flag + ": ");
		return sc.nextLine();
	}

}
