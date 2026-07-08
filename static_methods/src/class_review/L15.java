package class_review;

public class L15 {

	public static void main(String[] args) {
/*        System.out.println(isEven(2)); // true
        System.out.println(isEven(3)); // false
        System.out.println(isEven(0)); // true
        System.out.println(isEven(-2)); // true
        System.out.println(isEven(-3)); // false 
*/
//	System.out.println(max(12, 3));	
//	System.out.println(canVote(18));
	
/*	printSign(7);
	printSign(0);
	printSign(-2);
*/
	
	/*System.out.println(inRange(9));
	System.out.println(inRange(101));
	System.out.println(inRange(100));
	System.out.println(inRange(10));
	System.out.println(inRange(55));
	System.out.println(inRange(-2));
	System.out.println(inRange(150));
	*/
	
	//System.out.println(true > false);
		
	/*System.out.println(minOfThree(5, 10, 7));
	System.out.println(minOfThree(15, 10, 7));
	System.out.println(minOfThree(15, 10, 70));*/
		
	
	System.out.println(isVowel('a'));
	System.out.println(isVowel('c'));
	System.out.println(isVowel('O'));
	
	}
	
	// QUESTION 1
	
	// 2 methods using if statements
	// isEvenElse & isEvenWithoutElse

	// 1 method with two styles of just 1 line (return)
	// isEven
	public static boolean isEven(int num) {
//		return (num % 2 == 0)? true : false; // ternary operation
//		or:
		return num % 2 == 0;
	}
	
	public static boolean isEvenElse(int num) {
		// use the modulus (%) operator to get the remainder
		// if there is no remainder, the number is EVEN
		if(num % 2 == 0) {
			return true;
		} else { // we don't need else, but this will work still
			return false;
		}
	}
	
	public static boolean isEvenWithoutElse(int num) {
		// use the modulus (%) operator to get the remainder
		// if there is no remainder, the number is EVEN
		if(num % 2 == 0) {
			return true;
		}
		return false;
		
	}
	
	// QUESTION 2
	
	public static int max(int a, int b) {
//		if (a > b) {
//			return a;
//		}
//		return b;
		
		return (a > b) ? a : b; // ternary operation
	}
	
	//QUESTION 3
	public static boolean canVote(int age) {
/*		if (age >= 18) {
			return true;
		}
		return false; */
//		return (age >= 18) ? true : false; // ternary operation
		// no need for ternary you can write
		return age >= 18;
	}
	
	//QUESTION 4
	public static void printSign(int num) {
/*		if (num == 0) {
			System.out.println("zero");
		} else if (num > 0) {
			System.out.println("positive");
		} else {
		System.out.println("negative");
		} */
		
		// ternary operation without a return statement
		String sign = (num > 0) ? "Positive" : (num == 0) ? "Zero" : "Negative";
		System.out.println(sign);
		
	}
	
	//QUESTION 5
	public static boolean inRange(int num) {
		/* if (num < 10) {
			return false;
		}
		else if (num > 100) {
			return false;
		}
		return true; */
		
		/*
		if (num >= 10 & num <= 100) {
			return true;
		}
		return false;
		*/
		//return (num >= 10 && num <= 100) ? true : false;
		return (num >= 10 && num <= 100);
		//return !(num < 10 || num > 100); // another
	}
	
	//QUESTION 6
	public static int minOfThree(int a, int b, int c) {
		// Logical operators - new concept
		
		/*if(a < b && a < c) {
			return a;
		} else if(b < a && b < c) {
			return b;
		} else {
			return c;
		} */
		
		return min(min(a, b), c);
	}
	
	public static int min(int a, int b) {
		return (a < b) ? a : b;
	}
	
	
	//QUESTION 7
	public static char getLGrade(int score) {
		char grade;
		
		//if only 1 line, no need for curly braces
		// but is good practice to have this
		if(score >= 90) 
			grade = 'A';
		 else if(score >= 80) 
			grade = 'B';
		 else if(score >= 70) 
			grade = 'C';
		 else if(score >= 60) 
			grade = 'D';
		 else 
			grade = 'F';
		
		return grade;
	}
	
	//QUESTION 8
	public static boolean isLeapYear(int year) {
		return year % 4 == 0;
	}
	
	//QUESTION 9
	public static boolean isVowel(char ch) {
		ch = Character.toUpperCase(ch);
		/*
		if(ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
			return true;
		}
		return false;
		*/
		return (ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') ? true : false;
	}
}