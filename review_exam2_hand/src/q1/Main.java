package q1;

public class Main {

	public static void main(String[] args) {
		Player p1 = new Player("User1");
		Player p2 = new Player("User2", "Archmage (F/P)", 200);
		
		System.out.println(p1);
		System.out.println("Max lvl? " + p1.checkMAXLVL());
		p1.bossEligibility();
		
		System.out.println(p2);
		System.out.println("Max lvl? " + p2.checkMAXLVL());
		p2.bossEligibility();
		
//		System.out.println(Player.MAX_LVL); // when this is private, cannot access
		
		
	}

}
