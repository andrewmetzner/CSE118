package p3;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(canVote(18));
		System.out.println(canVote(17));
		System.out.println(canVote(20));
		System.out.println(canVote(1));
	}
	
	public static boolean canVote(int age) {
		return age >= 18;
	}
	
}
