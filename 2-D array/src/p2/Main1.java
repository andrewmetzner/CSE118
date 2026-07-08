// array iterations
package p2;

public class Main1 {

	public static void main(String[] args) {
		int[][] arr1 = createArray();
		showArray(arr1);
		
		int total = sumAllElements(arr1);
		System.out.println("The sum of all elements: " + total);
	}
	
	private static int sumAllElements(int[][] arr1) {
		int total = 0;
		for(int i = 0; i < arr1.length; i++) {
			int rowTotal = 0;
			for(int j = 0; j < arr1[i].length; j++) {
//				total += arr1[i][j];
//				System.out.println(arr1[i][j] + " is added to " + total); // debug
				rowTotal += arr1[i][j];
			}
			total += rowTotal;
			System.out.println("The total for row " + i + " is: " + rowTotal);
		}
		return total;
	}


	private static int[][] createArray() {
		int[] a1 = {1};
		int[] a2 = {3, 4, 7};
		int[] a3 = {4, 2};
		int[] a4 = {5, 2, 1, 5, 6};
		
		
		int[][] arr1 = {a1, a2, a3, a4};
		return arr1;
	}

	private static void showArray(int[][] arr1) {
		// nested for-loops: outer loop vs inner loop
		for(int row = 0; row < arr1.length; row++) { // allows to iterate row by row
			for(int col = 0; col < arr1[row].length; col++) { // allows iterate column by column for a given row
				System.out.print(arr1[row][col] + "\t");
			}
			System.out.println();
		}
	}

}
