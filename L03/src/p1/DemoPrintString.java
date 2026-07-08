package p1;

public class DemoPrintString {

	public static void main(String[] args) {
//		Use \n line breaker, anything in string is picture
//		System.out.println("Hello \n\n\n\n World! 2 + 5");
// 		Use \t for tabbing
//		System.out.println("Hello\tWorld!\t2 +5");
//		Use both \n and \t
//		System.out.println("Hello\nWorld!\n\t2 + 5");
//		If you want the backslash as a String, you have to do double backslash \\, prints as \n
		System.out.println("\\n");
//		print output abc\123
		System.out.println("abc\\123");
// 		ASCII table, refer to, American Standard Code for Information Interchange, uses #'s to represent symbols
// 		Switch println to printf, on quiz
		
		String format = "%-15S%25d%10.2f%n";
		String name1 = "Jose";
		String name2 = "JohnnyJohnny";
		int age1 = 20;
		int age2 = 19;
		double gpa1 = 3.5321551;
		double gpa2 = 2.5;
		double gpa3 = 2.;
		
		System.out.printf(format, name1, age1, gpa1);
		System.out.printf(format, name2, age2, gpa2);
		System.out.printf(format, name2, age2, gpa3);
	}

}
