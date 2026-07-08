// Andrew Metzner #01117427
// CSE 118 AM - Spring 2025
package v2;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Objects;

public class Question {
	private String prompt;
	private String [] choices;
	private char correctAnswer;
	private HashSet<String> keywords; // topics
//	private String[] keywords; // you can use array but we use HashSet which is array-based
	// array is fixed-size container
	// hashset allows you to add or shrink, hashset is more efficient than array
	
	public Question(String prompt, String[] choices, char correctAnswer, HashSet<String> keywords) {
		super();
		this.prompt = prompt;
		this.choices = choices;
		this.correctAnswer = correctAnswer;
		this.keywords = keywords;
	}
	
	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + Arrays.hashCode(choices);
		result = prime * result + Objects.hash(correctAnswer, keywords, prompt);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Question other = (Question) obj;
		return Arrays.equals(choices, other.choices) && correctAnswer == other.correctAnswer
				&& Objects.equals(keywords, other.keywords) && Objects.equals(prompt, other.prompt);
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
