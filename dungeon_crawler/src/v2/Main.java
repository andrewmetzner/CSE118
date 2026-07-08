// Andrew Metzner #01117427
// CSE 118 AM - Spring 2025
package v2;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Scanner;

import utils.BackupPlayers;

public class Main {
	// the scope of these objects need to be in the whole Main class and static access so static method can use them
	static Scanner sc = new Scanner(System.in);
	static HashSet<Question> questionPool = new HashSet<>(); // string class in HashSet is already built so we use Question class
	static ArrayList<PlayerProfile> scoreboard = new ArrayList<>();
	static HashSet<PlayerProfile> players;

	public static void main(String[] args) {
		System.out.println("Welcome to Tower of Syntax, a Java Dungeon Crawler!\n"
				+ "Please register with a username and password.\n");
		
		System.out.print("Register username: ");
		String user = sc.nextLine();
		System.out.print("Set your password: ");
		String pass = sc.nextLine();
		
		HashSet<PlayerProfile> players = BackupPlayers.restore();
		if (players == null) {
			players = new HashSet<>();
		}
		
		PlayerProfile player = new PlayerProfile(user, pass);
		players.add(player);
		
		
		System.out.println("These are the players registered so far: ");
		for(PlayerProfile pp : players) {
			System.out.println(pp);
		}
		System.out.println("-------------------------------------------\n");
		
		System.out.println("\nSelect topics you're interested in (comma-separated): \n\t"
				+ "\n\tprimitive variables\n\treference variables\n\tclasses\n\tobjects\n\taccess modifiers\n\tstatic methods\n\tboolean operators\n\trelational operators\n\tdecisions\n\tloops\n\tarrays"); 
		
		String[] inputTopics = sc.nextLine().toLowerCase().split(",");
		
		HashSet<String> selectedTopics = new HashSet<>();
		for (String t : inputTopics) {
			selectedTopics.add(t.trim());
		}
		
		player.setTopics(selectedTopics);
		
		loadQuestions(); // static method
		
		long startGame = System.currentTimeMillis();
		while (player.isAlive()) {
			Question q = getRandomQuestion(player.getTopics()); // static method getRandomQuestion using PlayerProfile's getTopics method as parameter
			if (q == null) {
				break;
			}
			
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
			} else {
				System.out.println("Wrong! The monster strikes back! -1 life");
				player.loseLife();
			}
			
			if (!player.isAlive()) {
				System.out.println(player.getUsername() + " has fallen to the monster...");
				break;
			}
			
			System.out.print("Continue? (Y/N): ");
			if (!sc.nextLine().equalsIgnoreCase("Y"))
				break;
			
		}
		
		player.updateBestScore();
		scoreboard.add(player);
		
		System.out.println("\nGame Over. Final Score: " + player.getScore());
		displayTopPlayers();
		BackupPlayers.backup(players);
	}

	private static Question getRandomQuestion(HashSet<String> topics) {
		HashSet<Question> filtered = new HashSet<>();
		for (Question q : questionPool) {
			if (topics.containsAll(q.getKeywords())) {
				filtered.add(q);
			}			
		}
		if (filtered.isEmpty())
			return null;
		List<Question> list = new ArrayList<>(filtered);
		return list.get(new Random().nextInt(filtered.size()));
	}

	private static void loadQuestions() {
		// CSE 118: primitive variables, reference variables, classes, objects, access modifiers, static methods, boolean operators, relational operators, decisions, loops, arrays
		
		// Primitive variables
		questionPool.add(new Question("Which of the following data types stores whole numbers?",
				new String[] { "float", 
						       "int", 
						       "boolean", 
						       "double" }, 
				               'B',
				new HashSet<>(Arrays.asList("primitive variables"))));
		questionPool.add(new Question("What is the size of a char variable in Java?",
				new String[] { "2 bits", 
						       "1 bytes", 
						       "2 bytes", 
						       "Varies" }, 
				       		   'C',
				new HashSet<>(Arrays.asList("primitive variables"))));
		questionPool.add(new Question("Which of the following is not a primitive data type in Java?",
				new String[] { "short", 
						       "String", 
						       "long", 
						       "byte" }, 
							   'B',
				new HashSet<>(Arrays.asList("primitive variables"))));
		
		// Reference variables
		questionPool.add(new Question("What is the size of a String variable in Java?",
				new String[] { "4 bytes", 
							   "8 bytes", 
							   "16 bytes", 
							   "Varies based on length of String" }, 
							   'B',
				new HashSet<>(Arrays.asList("reference variables"))));
		questionPool.add(new Question("Which of the following is not a reference data type in Java?",
				new String[] { "String", 
							   "char", 
							   "Scanner", 
							   "All of the above are reference data types." }, 
								'B',
				new HashSet<>(Arrays.asList("reference variables"))));
		questionPool.add(new Question("What does a reference variable in Java actually store?",
				new String[] { "The object itself", 
							   "The class name of the object", 
							   "A memory address pointing to the object", 
							   "The size of the object" }, 
							   'C',
				new HashSet<>(Arrays.asList("reference variables"))));
		
		// Primitive & Reference variables
		questionPool.add(new Question("Which of the following statements is true?",
				new String[] { "Primitive variables store memory addresses, while reference variables store actual values.", 
							   "Reference variables store memory addresses, while primitive variables store actual values.", 
							   "Both primitive and reference variables store memory addresses.", 
							   "Both primitive and reference variables store actual values." }, 
							   'B',
				new HashSet<>(Arrays.asList("primitive variables", "reference variables"))));
		questionPool.add(new Question("In Java, where are primitive variables and reference variables typically stored?",
				new String[] { "Both are stored in heap memory.", 
							   "Primitive variables are stored in the heap; reference variables are stored in the stack.", 
							   "Primitive variables are stored in the stack; reference variables are stored in the heap.", 
							   "Primitive variables are stored in the stack; reference variables are stored in the stack, but the objects they refer to are in the heap." }, 
							   'D',
				new HashSet<>(Arrays.asList("primitive variables", "reference variables"))));
		
		// classes
		questionPool.add(new Question("What does the this keyword refer to in a Java class?",
				new String[] { "The parent class of the object", 
							   "A static variable", 
							   "The current instance of the class", 
							   "A method header" }, 
							   'C',
				new HashSet<>(Arrays.asList("classes"))));
		questionPool.add(new Question("What can a class contain in Java?",
				new String[] { "Fields only", 
							   "Methods only", 
							   "Constructors only", 
							   "Fields, methods, and constructors" }, 
							   'D',
				new HashSet<>(Arrays.asList("classes"))));
		questionPool.add(new Question("What is the purpose of a constructor in a class?",
				new String[] { "To define a method", 
							   "To initialize objects", 
							   "To declare variables", 
							   "To destroy an object" }, 
							   'B',
				new HashSet<>(Arrays.asList("classes"))));
		
		// objects
		questionPool.add(new Question("Which of the following correctly creates an object of the Car class in Java?",
				new String[] { "PlayerProfile player;", 
							   "PlayerProfile player = new PlayerProfile();", 
							   "PlayerProfile player = create PlayerProfile();", 
							   "PlayerProfile player = PlayerProfile.new();" }, 
							   'B',
				new HashSet<>(Arrays.asList("objects"))));
		questionPool.add(new Question("Which of the following correctly describes an object in Java?",
				new String[] { "A blueprint that defines the structure and behavior of data.", 
							   "A variable that holds a single primitive value.", 
							   "An instance of a class that contains fields and methods.", 
							   "A keyword used to create a new method in Java." }, 
							   'C',
				new HashSet<>(Arrays.asList("objects"))));
		questionPool.add(new Question("What happens if you try to access an object’s method using a null reference?",
				new String[] { "The method still runs.", 
							   "A compilation error occurs.", 
							   "A NullPointerException is thrown.", 
							   "The program automatically creates a new object." }, 
							   'C',
				new HashSet<>(Arrays.asList("objects"))));
		questionPool.add(new Question("What happens when this code runs?\nDog d = null;\nd.bark();",
				new String[] { "The program prints 'Woof!'", 
							   "The code does not compile.", 
							   "The program runs but nothing happens.", 
							   "The program throws a NullPointerException at runtime." }, 
							   'D',
				new HashSet<>(Arrays.asList("objects"))));
		questionPool.add(new Question("What is the primary purpose of an object in Java?",
				new String[] { "To define the structure of a class.", 
							   "To execute static methods.", 
							   "To instantiate a class and encapsulate its data and behavior.", 
							   "To store only primitive data types." }, 
							   'C',
				new HashSet<>(Arrays.asList("objects"))));
		
		// static methods 
		questionPool.add(new Question("Which statement about static methods in Java is true?",
				new String[] { "Static methods can only be called using an object instance.", 
							   "Static methods belong to the class rather than any specific object.", 
							   "Static methods can access instance variables directly.", 
							   "Static methods cannot have parameters." }, 
							   'B',
				new HashSet<>(Arrays.asList("static methods"))));
		
		// access modifiers
		questionPool.add(new Question("Which access modifier allows a class member to be accessible only within its own class?",
				new String[] { "public", 
							   "private", 
							   "protected", 
							   "default" }, 
							   'B',
				new HashSet<>(Arrays.asList("access modifiers"))));
		
		// boolean operators
		questionPool.add(new Question("What is the result of true && false?",
				new String[] { "true", 
							   "false", 
							   "1", 
							   "0" }, 
							   'B',
				new HashSet<>(Arrays.asList("boolean operators"))));
		questionPool.add(new Question("What is the result of true || false?",
				new String[] { "true", 
							   "false", 
							   "1", 
							   "0" }, 
							   'A',
				new HashSet<>(Arrays.asList("boolean operators"))));
		questionPool.add(new Question("Which of the following is a logical AND operator in Java?",
				new String[] { "&", 
							   "|", 
							   "&&", 
							   "==" }, 
							   'C',
				new HashSet<>(Arrays.asList("boolean operators"))));
		
		// relational operators
		questionPool.add(new Question("Which of the following operators checks for equality in Java?",
				new String[] { "=", 
							   "==", 
							   "!-", 
							   "<=" }, 
							   'B',
				new HashSet<>(Arrays.asList("relational operators"))));
		questionPool.add(new Question("What is the result of 5 >= 10?",
				new String[] { "true", 
							   "false", 
							   "null", 
							   "Compilation error" }, 
							   'B',
				new HashSet<>(Arrays.asList("relational operators"))));
		questionPool.add(new Question("Which operator checks if two values are not equal?",
				new String[] { "!", 
							   "<>", 
							   "!=", 
							   "!!" }, 
							   'C',
				new HashSet<>(Arrays.asList("relational operators"))));
		
		
		// conditional operators & relational operators
		questionPool.add(new Question("What is the result of the expression (5 > 1) && (3 < 1)?",
				new String[] { "true", 
							   "false", 
							   "null", 
							   "Compilation error" }, 
							   'B',
				new HashSet<>(Arrays.asList("boolean operators", "relational operators"))));
		questionPool.add(new Question("Which of the following expressions returns true?",
				new String[] { "(4 != 4) || (6 < 2)", 
							   "!(2 == 2)", 
							   "(3 <= 3) && (2 != 5)",
							   "(10 > 20) && (1 == 1)" }, 
							   'C',
				new HashSet<>(Arrays.asList("boolean operators", "relational operators"))));
		
		// decisions (if, if-else, switch)  or  control flow
		questionPool.add(new Question("What does the following code print?\\nint score = 95;\\nif (score > 90) {\\n    System.out.println(\\\"Excellent!\\\");\\n}\"",
				new String[] { "No output.", 
							   "Excellent!", 
							   "Error.", 
							   "score > 90" }, 
							   'B',
				new HashSet<>(Arrays.asList("decisions"))));
		questionPool.add(new Question("What does the following code print?\\nint num = 3;\\nif (num % 2 == 0) {\\n"
				+ "    System.out.println(\\\"Even\\\");\\n} else {\\n"
				+ "    System.out.println(\\\"Odd\\\");\\n}",
				new String[] { "Even", 
							   "Odd", 
							   "null", 
							   "Error" }, 
							   'B',
				new HashSet<>(Arrays.asList("decisions"))));
		questionPool.add(new Question(
				"What does the following code print?\nint dept = 1;\nswitch(dept) {\n"
				+ "    case 1: System.out.println(\"BIO\"); break;\n"
				+ "    case 2: System.out.println(\"CS\"); break;\n"
				+ "    default: System.out.println(\"No department\");\n}",
			    new String[] { "BIO", 
			    		       "CS", 
			    		       "No department", 
			    		       "break" },
			    			   'A',
			    new HashSet<>(Arrays.asList("decisions"))));
		questionPool.add(new Question(
			    "What does the following code print?\nint grade = 85;\nif (grade >= 90) {\n"
			    + "    System.out.println(\"A\");\n} else if (grade >= 80) {\n"
			    + "    System.out.println(\"B\");\n} else {\n    switch(grade / 10) {\n"
			    + "        case 7: System.out.println(\"C\"); break;\n"
			    + "        default: System.out.println(\"F\");\n    }\n}",
			    new String[] { "A", 
			    		       "B", 
			    		       "C", 
			    		       "F" },
			    			   'B',
			    new HashSet<>(Arrays.asList("decisions"))));
		
		// loops
		questionPool.add(new Question(
			    "What is a nested loop?",
			    new String[] { "A loop that runs only once",
			    			   "A loop inside another loop",
			    			   "A loop that never ends",
			        		   "A loop without a body" },
			        		   'B',
			    new HashSet<>(Arrays.asList("loops"))));
		questionPool.add(new Question(
			    "What is the main purpose of a for loop in Java?",
			    new String[] { "To execute a block of code repeatedly a known number of times",
			    			   "To execute a block of code only once",
			    			   "To create a new method",
			        		   "To handle exceptions" },
			        		   'A',
			    new HashSet<>(Arrays.asList("loops"))));
		questionPool.add(new Question(
			    "What is the key difference between a while loop and a do-while loop?",
			    new String[] { "while loop executes at least once, do-while may not execute",
			    			   "do-while loop executes at least once and a while loop may not execute",
			    			   "Both execute the same number of times",
			        		   "do-while loop is only used for arrays" },
			        		   'B',
			    new HashSet<>(Arrays.asList("loops"))));
		
		// arrays
		questionPool.add(new Question(
			    "What is the index of the first element in a Java array?",
			    new String[] { "0",
			    			   "1",
			    			   "-1",
			    			   "Depends on the array size" },
			    			   'A',
			    new HashSet<>(Arrays.asList("arrays"))));
		questionPool.add(new Question(
			    "Which of the following is the correct way to declare and initialize an integer array of size 5 in Java?",
			    new String[] { "int[] arr = new int[5];",
			    			   "int arr = new int[5];",
			    			   "int[] arr = {5};",
			    			   "array int arr = new int[5];" },
			    			   'A',
			    new HashSet<>(Arrays.asList("arrays"))));
		questionPool.add(new Question(
			    "What best describes a 2-D array?",
			    new String[] { "An array that stores only two elements.",
			    			   "An array of arrays, like a table with rows and columns.",
			    			   "A special type of single-dimensional array.",
			    			   "An array that can only hold integers." },
			    			   'B',
			    new HashSet<>(Arrays.asList("arrays"))));
				
		/* SAMPLE QUESTION POOL

		questionPool.add(new Question("What does the following code print\nint x = 5; System.out.println(x * 11);",
			new String[] { "10", "55", "Error", "x5" }, 'B',
			new HashSet<>(Arrays.asList("expressions", "arithmetic"))));
		questionPool.add(new Question("Which keyword is used to inherit a class in Java?",
				new String[] { "inherits", "extends", "implements", "super" }, 'B',
				new HashSet<>(Arrays.asList("inheritance", "classes"))));
		questionPool.add(new Question("Which loop runs at least once even if the condition is false?",
				new String[] { "for", "while", "do-while", "none" }, 'C',
				new HashSet<>(Arrays.asList("loops", "control flow"))));
				
		*/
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