package p7;

public class Char_m {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(getLetterGrade(90));
		System.out.println(getLetterGrade(80));
		System.out.println(getLetterGrade(70));
		System.out.println(getLetterGrade(60));
		System.out.println(getLetterGrade(50));
	}
	
	public static char getLetterGrade(int n) {
		if (n >= 90) {
			return 'A';
		} else if (n >= 80) {
			return 'B';
		} else if (n >= 70) {
			return 'C';
		} else if (n >= 60) {
			return 'D';
		} else {
			return 'F';
		}
	}
}
