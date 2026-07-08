package p13;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(isUpperCaseLetter('A'));
		System.out.println(isUpperCaseLetter('a'));
		System.out.println(isUpperCaseLetter('2'));
		System.out.println(isUpperCaseLetter('?'));
		System.out.println(isUpperCaseLetter(' '));
	}
	
	private static boolean isUpperCaseLetter(char c) {
		return Character.isUpperCase(c);
	}

}
