package class_review;

public class L16 {

	public static void main(String[] args) {
		System.out.println(isLeapYear(2008));
		System.out.println(isLeapYear(2013));
		System.out.println(isLeapYear(2056));
		System.out.println(isLeapYear(1700));
		System.out.println(isLeapYear(1900));
		System.out.println();
		System.out.println(isVowel('b'));
		System.out.println(isVowel('a'));
		System.out.println(isVowel('A'));
		System.out.println();
		System.out.println(Character.isDigit('2'));
		System.out.println(Character.isDigit('a')); // static method with return value of boolean
		System.out.println(Character.isAlphabetic('a')); // static method with return value of boolean
		System.out.println(Character.isAlphabetic('3')); // static method with return value of 

		System.out.println();
		String name = "John Doe";
		System.out.println(name.length());
		System.out.println(name.charAt(0));
		System.out.println(name.charAt(name.length()-8)); // J
		System.out.println(name.charAt(name.length()-1)); // e
		System.out.println(name.indexOf(" ")); // searches for the space in the string, which is at 4
		System.out.println(name.substring(2, 6)); // from 2 to 5, not including 6
		System.out.println(name.substring(2)); // from 2 to end
		String nameWithMiddleInitial = "John D. Doe";
		System.out.println(nameWithMiddleInitial.lastIndexOf(" "));
		String name1 = "John D. Doe";
		String name2 = "Adam Smith";
		System.out.println(name1.equals(name2)); // false
		name2 = "john D. Doe";
		System.out.println(name1.equals(name2)); // false
		System.out.println(name1.equalsIgnoreCase(name2)); // true
		System.out.println(name1.compareTo(name2)); // -32
		System.out.println(name1.compareTo(name2) > 0); // if negative value, name1 is smaller (actual value -32) --so, false
		System.out.println(name1.compareTo(name2) < 0); // true
		name1 = "john D. Doe";
		name2 = "John D. Doe";
		System.out.println(name1.compareTo(name2)); // 32
		System.out.println(name1.compareTo(name2) > 0); // if negative value, name1 is smaller (actual value -32) --so, false
		System.out.println(name1.compareTo(name2) < 0); // true
		name1 = "John D. Doe";
		name2 = "Jahn D. Doe";
		System.out.println(name1.compareTo(name2)); // 14
		System.out.println(name1.compareTo(name2) > 0); // if negative value, name1 is smaller (actual value -32) --so, false
		System.out.println(name1.compareTo(name2) < 0); // true
		
		System.out.println();
		char c = 'A';
		System.out.println((int) c);
		
		System.out.println();
		describeNumber(-11);
		describeNumber(0);
		describeNumber(10);
		describeNumber(11);
		
		System.out.println();
		System.out.println(isPalindrome(121));
		System.out.println(isPalindrome(123));
		System.out.println(isPalindrome(777));
		System.out.println(isPalindrome(989));
		
	}
	
	public static boolean isPalindrome(int n) {
		// for 3 digit num
		// get 1st digit:  n / 100
		// get 3rd digit: n % 100
		
		return (n / 100) == (n % 10); 
	}
	
	public static void describeNumber(int n) {
		/*
		if(n < 0) {
			System.out.println("Negative");
		} else if (n == 0) {
			System.out.println("Zero");
		} else if(n % 2 == 0) {
			System.out.println("Positive even");
		} else {
			System.out.println("Positive odd");
		}
		*/
		
		System.out.println((n < 0) ? "Negative" : (n == 0) ? "Zero" : (n % 2 == 0) ? "Positive Even" : "Positive Odd");
	}
	
	public static boolean isVowel(char ch) {
		ch = Character.toLowerCase(ch);
		return ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u';
	}
	
	public static boolean isLeapYear(int year) {
//		return year % 4 == 0;
		return ((year % 4 == 0) && (year % 100 != 0)) || (year % 400 == 0);
		
/*		if(year % 4 != 0) {
			return false;
		} else {
			if(year % 100 != 0) { // Exceptions
				return true;
			} else {
				if(year % 400 == 0) { // Exceptions
					return true;
				} else {
					return false;
				}
			}
		}*/
	}
}
