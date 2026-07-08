package home;

import java.util.Scanner;

public class q07 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		char choice;
		
		double num = 0.0;
		
		do {
			System.out.println(num);
			
			System.out.println("Calculator uses following operations: ");
			System.out.println("(+) , (-) , (*) , (/) , (e) - Enter num , (c) - Clear");
			System.out.println("q to exit");
			choice = sc.nextLine().charAt(0);
			
			if (choice == '+' 
				|| choice == '-'
				|| choice == '*'
				|| choice == '/'
				|| choice == 'e'
				|| choice == 'c') {
				
				switch(choice) {
				case '+':
					double add = getNumber("[+] ");
					num += add;
					break;
				case '-':
					double sub = getNumber("[-] ");
					num -= sub;
					break;
				case '*':
					double mult = getNumber("[*] ");
					num *= mult;
					break;
				case '/':
					double div = getNumber("[/] ");
					if (num != 0) {
						num /= div;
					} else {
						System.out.println("error: div by zero");
					}
					break;
				case 'e':
					num = getNumber("");
					break;
				case 'c':
					num = 0.0;
					break;
				default:
					System.out.println("error");
				}
				
			} else if (choice != 'q') {
				System.out.println("invalid option. Try again.");
			}
			
		} while (choice != 'q');
		
		System.out.println("Goodbye!");
	}

	private static double getNumber(String flag) {
		Scanner sc = new Scanner(System.in);
		System.out.print("[enter number] " + flag);
		return sc.nextDouble();
	}

}
