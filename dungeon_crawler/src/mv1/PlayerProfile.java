package mv1;

import java.util.Scanner;

public class PlayerProfile {
	static Scanner sc = new Scanner(System.in);
	
	private String user;
	private String password;
	
	private int health;
	private int level;
	private int points;
	
	private int streak; // experimental
	private String power; // experimental

	public PlayerProfile() {
		super();
		user = getLoginInput("username");
		password = getLoginInput("password");
		health = 3;
		level = 1;
		points = 0;
		streak = 0;
	}

	@Override
	public String toString() {
		return "PlayerProfile [user=" + user + ", password=" + password + ", health=" + health + ", level=" + level
				+ ", points=" + points + ", streak=" + streak + ", power=" + power + "]";
	}
	
	// add method to remove player power effect after battle finish
	
	public boolean hasPower(String flag) {
		return flag.equals(power);
	}
	
	public String getPower() {
		return power;
	}

	public void setPower(String power) {
		this.power = power;
	}
	
	public void loseHealth() {
		health -= 1;
	}
	
	public boolean hasHealth() {
		return health > 0;
	}
	
	public String getLoginInput(String flag) {
		System.out.print("Enter " + flag + ": ");
		return sc.next();
	}
	
	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}
	
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getHealth() {
		return health;
	}

	public void setHealth(int health) {
		this.health = health;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getPoints() {
		return points;
	}

	public void setPoints(int points) {
		this.points = points;
	}

	public int getStreak() {
		return streak;
	}

	public void setStreak(int streak) {
		this.streak = streak;
	}
}
