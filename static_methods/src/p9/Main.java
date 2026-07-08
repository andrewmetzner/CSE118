package p9;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*
		 * 9. Check if a Character is a Vowel
				Write a method isVowel(char ch) that returns true if the character is a vowel.
				Signature: public static boolean isVowel(char ch)
		 */
		System.out.println(isVowel('a'));
		System.out.println(isVowel('A'));
		System.out.println(isVowel('e'));
		System.out.println(isVowel('E'));
		System.out.println(isVowel('i'));
		System.out.println(isVowel('I'));
		System.out.println(isVowel('o'));
		System.out.println(isVowel('O'));
		System.out.println(isVowel('u'));
		System.out.println(isVowel('U'));
		System.out.println(isVowel('b'));
		System.out.println(isVowel('c'));
		System.out.println(isVowel('Z'));
		
	}
	
	public static boolean isVowel(char ch) {
		return ch == 'a' || ch == 'A' || ch == 'e' || ch == 'E' || ch == 'i' || ch == 'I' || ch == 'o' || ch == 'O' || ch == 'u' || ch == 'U';
	}

}
