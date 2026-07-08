package bonus;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * Write a method isThreeDigitPalindrome(int number) that returns true if the number is a three-digit palindrome.
			Signature: public static boolean isThreeDigitPalindrome(int number)
		 */
		
		System.out.println(isThreeDigitPalindrome(1));
		System.out.println(isThreeDigitPalindrome(100));
		System.out.println(isThreeDigitPalindrome(999));
		System.out.println(isThreeDigitPalindrome(333));
		System.out.println(isThreeDigitPalindrome(123));
		System.out.println(isThreeDigitPalindrome(321));
		System.out.println(isThreeDigitPalindrome(311));
		System.out.println(isThreeDigitPalindrome(212));
		System.out.println(isThreeDigitPalindrome(313));
	}
	
	public static boolean isThreeDigitPalindrome(int number) {
		// 3 digits --- 100 to 999
        if (number < 100 || number > 999) {
            return false;
        }

        // Extract digits
        int firstDigit = number / 100;  // Get the first digit
        int lastDigit = number % 10;    // Get the last digit

        // palindrome is something is wrote the same way backwards
        return firstDigit == lastDigit;
	}
}
