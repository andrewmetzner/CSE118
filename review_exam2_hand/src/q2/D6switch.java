package q2;

import java.util.Random;
import java.util.Scanner;

public class D6switch {
	
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("How many d6 dice would you like to roll? ");
        int n = sc.nextInt();

        int[] rolls = new int[n];

        for (int i = 0; i < n; i++) {
            rolls[i] = rand.nextInt(6) + 1;
            System.out.println("Die " + (i + 1) + ": " + rolls[i]);
        }

        System.out.println("\nSummary of rolls:");
        for (int i = 0; i < n; i++) {
            System.out.println("Roll " + (i + 1) + " = " + rolls[i]);
        }

        int total = 0;
        for (int roll : rolls) {
            total += roll;
        }
        System.out.println("Total: " + total);
    }
}