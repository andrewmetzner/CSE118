package p8;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* 8. Is a Year a Leap Year?
		Write a method isLeapYear(int year) that returns true if the year is a leap year.
		Signature: public static boolean isLeapYear(int year)
		*/
		System.out.println(isLeapYear(2008));
		System.out.println(isLeapYear(2012));
		System.out.println(isLeapYear(2006));
		System.out.println(isLeapYear(1993));
		System.out.println(isLeapYear(2024));
		System.out.println(isLeapYear(2026));
		System.out.println(isLeapYear(2028));
		
	}
	
	public static boolean isLeapYear(int year) {
		return year % 4 == 0;
	}

}
