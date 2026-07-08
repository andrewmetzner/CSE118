package mv2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

public class Main {
	// the scope of these objects need to be in the whole Main class and static access so static method can use them
	static Scanner sc = new Scanner(System.in);
	static HashSet<Question> questionPool = new HashSet<>(); // string class in HashSet is already built so we use Question class
	static ArrayList<PlayerProfile> scoreboard = new ArrayList<>();

	public static void main(String[] args) {
		System.out.print("Register username: ");
		String user = sc.nextLine();
		System.out.print("Set your password: ");
		String pass = sc.nextLine();
		PlayerProfile player = new PlayerProfile(user, pass);
		
		System.out.println("\nSelect topics you're interested in (comma-separated): loops, inheritance, arithmetic, classes, expressions"); 
		// CSE 118: variables, primitive variables, reference variables, boolean operators, relational operators, decisions (if), loops, arrays
		// you can make this into use numbers like (1) topic1 , (2) topic2 , (3) topic3
		
		String[] inputTopics = sc.nextLine().toLowerCase().split(",");
		
		HashSet<String> selectedTopics = new HashSet<>();
		for (String t : inputTopics) {
			selectedTopics.add(t.trim());
		}
		
		player.setTopics(selectedTopics);
		
		loadQuestions(); // static method
		
		boolean leveledUp = false;
		
		long startGame = System.currentTimeMillis();
		while (player.isAlive()) {
			Question q = getRandomQuestion(player.getTopics()); // static method getRandomQuestion using PlayerProfile's getTopics method as parameter
			if (q == null) {
				break;
			}
			
			System.out.println("\n--- You are now on level " + player.getLevel() + " of the castle ---");
			
			System.out.println("\n--- A wild bug monster appears! Answer quickly to defeat it! ---");
			q.displayQuestion();
			
			long start = System.currentTimeMillis();
			System.out.print("Your answer (A/B/C/D): ");
			char answer = sc.nextLine().charAt(0);
			long end = System.currentTimeMillis();
			long duration = end - start;
			player.addPlayTime(duration);
			
			if (q.checkAnswer(answer)) {
				int timeScore = Math.max(5, 30 - (int) (duration / 1000));
				System.out.println("Correct! +" + timeScore + " points.");
				player.addScore(timeScore);
				player.levelUp();
				leveledUp = true;
			} else {
				System.out.println("Wrong! The monster strikes back! -1 life");
				player.loseLife();
			}
			
			if (!player.isAlive()) {
				System.out.println(player.getUsername() + " has fallen to the monster...");
				break;
			}
			
			System.out.print("Continue? (Y/N): ");
			if (!sc.nextLine().equalsIgnoreCase("Y")) {
				break;
			} else if (leveledUp) {
				System.out.println("The player climbs a staircase to the next floor.");
				leveledUp = false;
			}
			
		}
		
		player.updateBestScore();
		scoreboard.add(player);
		
		System.out.println("\n Game Over. Final Score: " + player.getScore());
		displayTopPlayers();
		
	}

	private static Question getRandomQuestion(HashSet<String> topics) {
		HashSet<Question> filtered = new HashSet<>();
		for (Question q : questionPool) {
			for (String t : topics) {
				if (q.getKeywords().contains(t)) {
					filtered.add(q);
					break;
				}
			}
		}
		if (filtered.isEmpty())
			return null;
		List<Question> list = new ArrayList<>(filtered);
		return list.get(new Random().nextInt(filtered.size()));
	}

	private static void loadQuestions() {
		questionPool.add(new Question("What does the following code print\nint x = 5; System.out.println(x * 11);",
			new String[] { "10", "55", "Error", "x5" }, 'B',
			new HashSet<>(Arrays.asList("expressions", "arithmetic"))));
		questionPool.add(new Question("Which keyword is used to inherit a class in Java?",
				new String[] { "inherits", "extends", "implements", "super" }, 'B',
				new HashSet<>(Arrays.asList("inheritance", "classes"))));
		questionPool.add(new Question("Which loop runs at least once even if the condition is false?",
				new String[] { "for", "while", "do-while", "none" }, 'C',
				new HashSet<>(Arrays.asList("loops", "control flow"))));
	}
	
	static void displayTopPlayers() {
		System.out.println("\n--- Top Players ---");
		scoreboard.sort((a, b) -> {
			if (b.getScore() == a.getScore()) {
				return Long.compare(a.getPlayTime(), b.getPlayTime());
			}
			return b.getScore() - a.getScore();
		});
		for (int i = 0; i < Math.min(3, scoreboard.size()); i++) {
			PlayerProfile p = scoreboard.get(i);
			System.out.println((i + 1) + ". " + p.getUsername()
			+ " - Score: " + p.getScore() + ", Time: " +
					+ p.getPlayTime() / 1000 + "s");
		}
	}
		
}