// Andrew Metzner #01117427
// CSE 118 AM - Spring 2025
package v2;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;

public class PlayerProfile implements Serializable {
	@Override
	public int hashCode() {
		return Objects.hash(password, username);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		PlayerProfile other = (PlayerProfile) obj;
		return Objects.equals(password, other.password) && Objects.equals(username, other.username);
	}

	private String username;
	private String password;
	private int lives; // [lives = 3 here] is eager assignment, assigned during loading .class file into the JVM
	private int score;
	private int level;
	private int bestScore;
	private long playTime; // milliseconds
	private HashSet<String> topics;
	
	public PlayerProfile(String username, String password) {
		// this allows for the constructor to put the value in for parameters to the class fields, to create object
		this.username = username;
		this.password = password;
		lives = 3; // lazy assignment, assigned during creation of Object
		score = 0;
		level = 1;
		bestScore = 0;
		playTime = 0;
		topics = new HashSet<>(9000);
	}
	
	public void updateBestScore() {
		if (score > bestScore) {
			bestScore = score;
		}
	}
	
	public void displayStatus() {
		System.out.println("Player: " + username);
		System.out.println("Lives: " + lives);
		System.out.println("Score: " + score);
		System.out.println("Level: " + level);
	}
	
	public boolean isAlive() {
		return lives > 0;
	}
	
	public void addPlayTime(long time) {
		playTime += time;
	}
	
	public void levelUp() {
		level++;
	}
	
	public void addScore(int points) {
		score += points;
	}
	
	public void loseLife() {
		lives--;
	}
	
	public HashSet<String> getTopics() {
		return topics;
	}
	
	public void setTopics(HashSet<String> topics) {
		this.topics = topics;
	}
	
	public boolean login(String username, String password) {
		return this.username.equalsIgnoreCase(username) && this.password.equals(password);
	}

	@Override
	public String toString() {
		return "PlayerProfile [username=" + username + ", password=" + password + ", lives=" + lives + ", score="
				+ score + ", level=" + level + ", bestScore=" + bestScore + "]";
	}

	public String getUsername() {
		return username;
	}

	public void setUsername(String username) {
		this.username = username;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public int getLives() {
		return lives;
	}

	public void setLives(int lives) {
		this.lives = lives;
	}

	public int getScore() {
		return score;
	}

	public void setScore(int score) {
		this.score = score;
	}

	public int getLevel() {
		return level;
	}

	public void setLevel(int level) {
		this.level = level;
	}

	public int getBestScore() {
		return bestScore;
	}

	public void setBestScore(int bestScore) {
		this.bestScore = bestScore;
	}

	public long getPlayTime() {
		return playTime;
	}

	public void setPlayTime(long playTime) {
		this.playTime = playTime;
	}
	
	
}
