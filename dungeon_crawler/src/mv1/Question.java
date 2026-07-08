package mv1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;

public class Question {
	private String prompt;
	private String [] choices;
	private char correctAnswer;
	private HashSet<String> keywords; // topics
	
	public Question(String prompt, String[] choices, char correctAnswer, HashSet<String> keywords) {
		super();
		this.prompt = prompt;
		this.choices = choices;
		this.correctAnswer = correctAnswer;
		this.keywords = keywords;
	}
	
	public boolean checkAnswer(char answer) {
		return Character.toUpperCase(answer) == Character.toUpperCase(correctAnswer);
	}
	
	public void displayQuestion() {
		System.out.println("\n" + prompt);
		for(int i = 0; i < choices.length; i++) {
			System.out.println((char)('A' + i) + ") " + choices[i]);
		}
	}

	public String getPrompt() {
		return prompt;
	}

	public void setPrompt(String prompt) {
		this.prompt = prompt;
	}

	public String[] getChoices() {
		return choices;
	}

	public void setChoices(String[] choices) {
		this.choices = choices;
	}

	public char getCorrectAnswer() {
		return correctAnswer;
	}

	public void setCorrectAnswer(char correctAnswer) {
		this.correctAnswer = correctAnswer;
	}

	public HashSet<String> getKeywords() {
		return keywords;
	}

	public void setKeywords(HashSet<String> keywords) {
		this.keywords = keywords;
	}
}
