package p3;

import java.util.Scanner;

public class Square {
	static Scanner sc = new Scanner(System.in);

	public static void main(String[] args) {
		int i = getSize();
		
		double[][] dous = new double[i][i];
		
//		setArray(dous);
//		setArray2(dous);
		setArray3(dous);
		showArray(dous);
	}

	private static void showArray(double[][] dous) {
		for(int i = 0; i < dous.length; i++) {
			System.out.println();
			for(int j = 0; j < dous[i].length; j++) {
				System.out.print(dous[i][j] + "  ");
			}
			System.out.println();
		}
		
	}
	
	private static void setArray(double[][] dous) {
		for(int i = 0; i < dous.length; i++) {
			dous[i][i] = 5.5;
		}
	}
	
	private static void setArray2(double[][] dous) {
		for(int i = dous.length - 1; i >= 0; i--) {
			dous[i][dous.length - 1 - i] = 5.5;
		}
	}

	private static void setArray3(double[][] dous) {
		for(int i = 0; i < dous.length; i++) {
			for(int j = 0; j < dous[i].length; j++) {
				dous[j][i] = 8.8 + i;
				
				if (i % 3 == 0) {
					dous[j][i] = 50.0;
				}
			}
		}
	}
	
	private static int getSize() {
		System.out.println("Set square size: ");
		return sc.nextInt();
	}

}
