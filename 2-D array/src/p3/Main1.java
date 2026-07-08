// varieties
package p3;

import java.util.Arrays;

public class Main1 {

	public static void main(String[] args) {
		double[][] arr = new double[11][11];
//		showArray(arr);
		for(int i = 0; i < arr.length; i++) { // diagonal from top left to bottom right
			arr[i][i] = 1.1;
		}
//		showArray(arr);
		
		for(int i = 0; i < arr.length; i++) { // diagonal from top right to bottom left
			arr[i][arr.length-1-i] = 1.1;
		}
		showArray(arr); // looks like an X
		
		
		System.out.println("Show by using the Java API Arrays: ");
		System.out.println(Arrays.toString(arr)); // memory address each array inside the array
	}
	
	private static void showArray(double[][] arr1) {
		// nested for-loops: outer loop vs inner loop
		for(int row = 0; row < arr1.length; row++) { // allows to iterate row by row
			for(int col = 0; col < arr1[row].length; col++) { // allows iterate column by column for a given row
				System.out.print(arr1[row][col] + "\t");
			}
			System.out.println();
		}
	}
}