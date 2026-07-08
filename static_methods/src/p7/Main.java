package p7;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(getLetterGrade(90));
		System.out.println(getLetterGrade(80));
		System.out.println(getLetterGrade(70));
		System.out.println(getLetterGrade(60));
		System.out.println(getLetterGrade(50));
		System.out.println(getLetterGrade(40));

	}
	
	public static char getLetterGrade(int score) {
		// A - 65 / B - 66 / C - 67 / D - 68 / F - 70
		
		if(score >= 90) {
			return 65; // or return 'A';
		} else if(score >= 80) {
			return 66; // or return 'B';
		} else if(score >= 70) {
			return 67; // or return 'C';
		} else if(score >= 60) {
			return 68; // or return 'D';
		} else {
			return 70; // or return 'F';
		}
		
	}
	
}
