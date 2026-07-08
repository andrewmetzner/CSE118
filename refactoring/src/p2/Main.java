package p2;

import java.util.Scanner;

public class Main {
	
    public static int getNumber() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter int: ");
        return scanner.nextInt();
    }
    
	public static double divide(int x, int y) {
		return (double) x / y;
	}

	public static void display(double x) {
		System.out.printf("Your result: %.1f", x);
	}

    public static void main(String[] args) {
        int n1 = getNumber();
        int n2 = getNumber();
        
        System.out.println("Numbers: " + n1 + ", " + n2);
		double result = divide(n1, n2);
		display(result);
    }
}
