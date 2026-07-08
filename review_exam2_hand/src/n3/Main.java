package n3;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s1 = "Hello";
		String s2 = "hello";
		System.out.println(isStringEqual(s1, s2));
		System.out.println(isStringEqualIgnore(s1, s2));
	}
	
	private static boolean isStringEqual(String s1, String s2) {
		return s1.equals(s2);
	}
	
	private static boolean isStringEqualIgnore(String s1, String s2) {
		return s1.equalsIgnoreCase(s2);
	}

}
