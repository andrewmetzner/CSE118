package v1;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;

public class Main {
	// the scope of these objects need to be in the whole Main class and static access so static method can use them
	static Scanner sc = new Scanner(System.in);
	static HashSet<Question> questionPool = new HashSet<>(); // string class in HashSet is already built so we use Question class
	static ArrayList<PlayerProfile> profileList = new ArrayList<>();

	public static void main(String[] args) {
		// test Array
//		String [] names = new String[3];
//		names[0] = "Jose";
//		names[1] = "Jose";
//		names[2] = "Jose";
//		
//		for (String name : names) {
//			System.out.println(name);
//		}
		
		// test HashSet
//		HashSet<String> set = new HashSet<>();
//		set.add("Jose");
//		set.add("Maria");
//		set.add("Jose");
//		
//		for(String name : set) {
//			System.out.println(name);
//		}
		
//		System.out.println((char)('A' + 2));
		
//		// check methods 1
//		String prompt = "What is your favorite topic?";
//		String [] choices = {"Variables", "Loops", "Arrays", "If-else"};
//		char correctAnswer = 'c';
//		HashSet<String> set = new HashSet<>();
//		set.add("Variable");
//		set.add("Loops");
//		set.add("Decisions");
//		set.add("Arrays");
//		set.add("Boolean");
//		
//		Question q1 = new Question(prompt, choices, correctAnswer, set);
		
		// for loop below -- this not needed
//		q1.displayQuestion();
//		boolean isCorrectAnswer = q1.checkAnswer('a');
//		System.out.println(isCorrectAnswer);
		
//		String prompt2 = "What is your favorite food?";
//		String [] choices2 = {"Pizza", "Pasta", "Pupusa", "Steak", "Eggs"};
//		char correctAnswer2 = 'd';
//		HashSet<String> set2 = new HashSet<>();
//		set.add("Veggie");
//		set.add("Oil");
//		set.add("Oven");
//		set.add("Meat");
//		set.add("Flour");
//		set.add("Eggs");
//		
//		Question q2 = new Question(prompt2, choices2, correctAnswer2, set2);
		
		// no need for this with for loop below
//		q2.displayQuestion();
//		boolean isCorrectAnswer2 = q1.checkAnswer('a');
//		System.out.println(isCorrectAnswer2);
		
//		HashSet<Question> questionSet = new HashSet<>();
//		questionSet.add(q1);
//		questionSet.add(q2);
//		for(Question q : questionSet) {
//			q.displayQuestion();
//			System.out.println();
		
		// use a HashSet
//		
//		HashSet<String> keywords = new HashSet<>();
//		keywords.add("variables");
//		keywords.add("loops");
//		keywords.add("arrays");
//		keywords.add("reference variables");
//		keywords.add("primitive variables");
//		keywords.add("variables");
//		
////		System.out.println(keywords.toString());
//		
//		for(String variable : keywords) {
//			System.out.println(variable);
//		}
		
//		PlayerProfile p1 = new PlayerProfile("Jose", "1234");
//		
//		HashSet<String> topics = new HashSet<>();
//		topics.add("variables");
//		topics.add("loops");
//		topics.add("arrays");
//		topics.add("reference variables");
//		topics.add("primitive variables");
//		topics.add("variables");
//		
//		p1.setTopics(topics);
//		
//		System.out.println(p1);
		

		
		
		
		}
		
	}
