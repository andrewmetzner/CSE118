package n5;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isUpperCaseLetter('A'));
		System.out.println(isUpperCaseLetter('C'));
		System.out.println(isUpperCaseLetter('b'));
		System.out.println(isUpperCaseLetter('a'));
		System.out.println(isUpperCaseLetter('B'));
	}
	
	private static boolean isUpperCaseLetter(char c) {
		return Character.isUpperCase(c);
	}

}
