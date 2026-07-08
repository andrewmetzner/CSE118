package p1;

import java.util.Arrays;
import java.util.Scanner;

public class Main {
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
//		String[] backpack = new String[5];
//		
//		backpack[0] = "Book";
//		backpack[1] = "Mechanical pencil";
//		backpack[2] = "Laptop";
//		backpack[3] = "Laptop charger";
//		backpack[4] = "Lunch";
//		
//		System.out.println(Arrays.toString(backpack));
		
//		int[] numbers = new int[3];
//		numbers[0] = 1;
//		
//		System.out.println(numbers[0]);
		
//		int[] numbers = { 1, 2, 3, 4, 5 };
//		System.out.println(Arrays.toString(numbers));
//		System.out.println(numbers[1]);
		
//		int[] numbers = { 10, 100, 1000, 10000, 100000 };
		
//		for (int num : numbers) {
//			System.out.println(num);
//		}
		
//		System.out.println(numbers[5]); // comp. error
		
//		double[] doubles = {1.5, 2.5, 3.0, 3.5, 4.0};
//		
//		System.out.println(Arrays.toString(doubles));
//		
//		doubles[1] = 50.5;
//		doubles[3] = 66.6;
//		
//		System.out.println(Arrays.toString(doubles));
		
//		int[] numbers = { 10, 20, 30 };
//		int total = 0;
//		
//		for (int i = 0; i < numbers.length; i++) {
//			total += numbers[i];
//		}
//		
//		System.out.println(total);
		
//		int[] arr1 = { 1, 2, 3 };
////		arr1[3] = 4;
//		
//		System.out.println(Arrays.toString(arr1));
		
// ============ Favorite Foods ==================
//		String[] foods = new String[5];
//		
//		for(int i = 0; i < foods.length; i++) {
//			foods[i] = getInput("food item", i);
//		}
//		
////		System.out.println(Arrays.toString(foods));
////		System.out.println(foods.length - 1);
//		
//		for(int i = foods.length - 1; i >= 0; i--) {
//			System.out.println(foods[i]);
//		}
		
// ==============================================
		
//		int[][] arr1 = { {1, 2, 5} , {3, 4, 10}, {5, 20} };
//		
////		System.out.println(Arrays.deepToString(arr1));
//		
//		for (int row = 0; row < arr1.length; row++) {
//			for (int col = 0; col < arr1[1].length; col++) {
//				System.out.print(arr1[row][col] + "\t");
//			}
//			System.out.println();
//		}
		
		
	}

	private static String getInput(String flag, int n) {
		System.out.print("enter " + flag + " " + (n + 1) + ": ");
		return sc.nextLine();
	}

}
