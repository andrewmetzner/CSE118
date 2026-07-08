package lecture21;

import java.util.Scanner;

public class q09 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		String password = "java123";
		
		String guessedPassword;
		
		do {
			System.out.print("enter a password: ");
			guessedPassword = sc.nextLine();
			if (!guessedPassword.equals(password)) {
				System.out.println("try again");
			}
		} while(!guessedPassword.equals(password));
		System.out.println("login succesful!");		
		
	}

}
