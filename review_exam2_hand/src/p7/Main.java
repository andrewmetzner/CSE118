package p7;

import java.util.Scanner;

public class Main {
	
	public static void main(String[] args) {
		String major = getMajor();
		//printDepartment(major);
		
		// p8
		System.out.println(getDepartmentName(major));
	}
	
	// p8
	private static String getDepartmentName(String code) {
		String output;
		switch(code) {
		case "CS":
			output = "Comp Sci";
			break;
		case "BIO":
			output = "Biology";
			break;
		case "ENG":
			output = "English";
			break;
		default:
			output = "N/A";
		}
		return output;
	}
	
	private static void printDepartment(String major) {
		switch(major) {
		case "CS":
			System.out.println("Comp Sci");
			break;
		case "BIO":
			System.out.println("Biology");
			break;
		case "ENG":
			System.out.println("English");
			break;
		default:
			System.out.println("No major/department");
		}
	}
	
	private static String getMajor() {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter major: ");
		return sc.nextLine().toUpperCase();
	}

}
