package q1;

public class Player {
	private String name;
	private String job;
	private int lvl;
	private static int MAX_LVL = 200;
	
	public Player(String name) {
		this.name = name;
		job = "Adventurer";
		lvl = 1;
	}
	
	public Player(String name, String job, int lvl) {
		this.name = name;
		this.job = job;
		this.lvl = lvl;
	}
	
	public String toString() {
		return "player [Name: " + name + "] [Job: " + job + "] [Lvl: " + lvl + "]";
	}
	
	public void bossEligibility() {
		if(lvl < 70) {
			System.out.println("No boss eligibility");
		}
		
		if(lvl >= 70) {
			System.out.println("Zakum");
		}
		
		if(lvl >= 90) {
			System.out.println("Papulatus");
		}
		
		if(lvl >= 120) {
			System.out.println("Pianus");
		}
		
		if(lvl >= 150) {
			System.out.println("Horntail");
		}
		
		if(lvl >= 160) {
			System.out.println("Pink bean");
		}
	}
	
	public boolean checkMAXLVL() {
		return lvl == MAX_LVL;
	}
	
	public static void setMAXLVL(int MAX_LVL) {
		Player.MAX_LVL = MAX_LVL;
	}
	
	public static int getMAXLVL() {
		return MAX_LVL;
	}
	
}
