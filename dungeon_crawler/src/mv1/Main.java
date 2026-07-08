package mv1;

public class Main {

	public static void main(String[] args) {
		
		
		PlayerProfile p1 = new PlayerProfile();
		System.out.println(p1);
		
//		System.out.println(p1.getUser() + " | " + p1.getPassword());
		
		p1.setPower("Magic Stopwatch");
		if (p1.hasPower("Magic Stopwatch")) {
			System.out.println("Time is now frozen.");
		} else {
			System.out.println("Time start.");
		}
		
		
	}

}
