// array creation
package p1;

public class Main1 {

	public static void main(String[] args) {
		// method 1
		int[] numbers = { 1, 2, 3, 4, 5 };
		
		int[][] numbers2D = { {2,4, 6} , {4, 6, 2} , {8, 4, 6} , {3, 6, 9} }; // 4 rows w/ all having 3 columns
		// all arrays initlialize values
		
		// method 2
		int[] arr = new int[4]; // filled w/ 4 total of 0's
		arr[0] = 10; // initialize w/ values
		arr[1] = 12;
		arr[2] = 19;
		arr[3] = 21;
		
		int[][] arr2 = new int[3][4]; // 3 rows, 4 columns --- filled with default values (zeroes)
		arr2[0][0] = 10;
		arr2[0][1] = 15;
		arr2[0][2] = 20;
		arr2[0][3] = 25;
		// and so on
		
		// get the lengths of array
		System.out.println(numbers.length); // 5
		System.out.println(arr.length); // 4
		
		// get the lengths of 2-D arrays
		System.out.println(numbers2D.length); // length gives you # rows -- 4 rows
		System.out.println(numbers2D[3].length); 
		// all different rows have same num columns, so this will give you 3, but specific to 0  
		
		System.out.println(arr2.length); // 3 
		System.out.println(arr2[0].length); // 4
		
	}

}
