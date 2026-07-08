package p1;

import java.util.Random;
import java.util.Scanner;

public class Main {
	
	static Scanner sc = new Scanner(System.in);
	
	public static void main(String[] args) {
		// q1
//		double score1 = getScore();
//		double score2 = getScore();
//		double score3 = getScore();
//		double score4 = getScore();
//		double score5 = getScore();
//		average(score1, score2, score3, score4, score5);
		
		// q2
//		int books = getNum("books");
//		int magazines = getNum("magazines");
//		calculatePages(books, magazines);
		
		// q3
//		String password = getPassword();
//		System.out.println(isSecurePassword(password));
		
		// q4
//		int a = getSquare("1");
//		int b = getSquare("2");
//		System.out.println(sumOfSquares(a, b));
		
		// q5
//		int income = getNumber("Enter income: ");
//		int creditscore = getNumber("Enter credit score: ");
//		printResult(income, creditscore);
		
		// q6
//		while(true) {
//		String weekday = getStr("Enter a weekday name: ");
//		printDay(weekday);
//		}
		
		// q7
//		String majorCode = getMajorCode();
//		displayMajor(majorCode);
		
		// q8
//		String majorCode = getMajorCode();
//		System.out.println(getDepartmentName(majorCode));
		
		// q9
//		String title = getMovieData("title");
//		String genre = getMovieData("genre");
//		String durationInMinutes = getMovieData("duration (min)");
//		System.out.printf("%-20s%-20s%20s%n", "Title", "Genre", "Duration (min)");
//		System.out.printf("%-20s%-20s%20s%n", title, genre, durationInMinutes);
//		System.out.println(isLongMovie(durationInMinutes));
		
		// q10
//		String plantName = getPlantName();
//		double plantHeight = getPlantHeight();
//		displayPlant(plantName, plantHeight);
//		updateDisplay(plantName, plantHeight);
		
		// q11 *
//		System.out.println(hasMoreVowels("education")); // true
//        System.out.println(hasMoreVowels("strength"));  // false
		
		// q12
//		char c = getCharacter();
//		System.out.println(displayChar(c));
		
		// q13
//		char c = getCharacter();
//		System.out.println(checkCharacterCase(c));
		
		// q14
//		System.out.println("Start");
//		for(int n = 1; n <= 100; n++) {
//			if (n % 2 == 0) {
//				System.out.println(n);
//			}
//		}
//		System.out.println("End");
		
		// q15
//		Random rand = new Random();
//		int secretNumber = rand.nextInt(10) + 1;
//		int guess = 0;
//		
//		System.out.println(secretNumber);
//		
//		while(guess != secretNumber) {
//			guess = getGuess();
//			checkGuess(guess, secretNumber);
//		}
		
		// q16
//		int num = getPositiveInt();
//		System.out.println(sumDigits(num));
		
		// q17 *
//		System.out.println(isPalindrome("racecar")); // true
//        System.out.println(isPalindrome("hello"));   // false
		
		// q18 *
//        System.out.println(hasRepeatedCharacters("hello")); // true ('l' repeats)
//        System.out.println(hasRepeatedCharacters("abc"));   // false
		
		// q19 *
//		String sentence = getSentence();
//		eCounter(sentence);
		
	}
	
	private static void eCounter(String sentence) {
        int eCount = 0;

        for (int i = 0; i < sentence.length(); i++) {
            if (sentence.charAt(i) == 'e') {
                eCount++;
            }
        }
        
        System.out.println("The letter 'e' appears " + eCount + " times.");
	}
	
	private static String getSentence() {
		System.out.print("enter a sentence: ");
		return sc.nextLine().toLowerCase();
	}
	
    private static boolean hasRepeatedCharacters(String input) {
        for (int i = 0; i < input.length(); i++) {
            char current = input.charAt(i);

            for (int j = i + 1; j < input.length(); j++) {
                if (current == input.charAt(j)) {
                    return true;
                }
            }
        }

        return false;
    }
	
	private static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            if (s.charAt(left) != s.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
	
	private static int sumDigits(int number) {
        int sum = 0;

        while (number > 0) {
            int digit = number % 10;
            sum += digit;
            number /= 10;
        }

        return sum;
    }
	
	private static int getPositiveInt() {
		int number;

        do {
            System.out.print("Enter a positive integer: ");
            number = sc.nextInt();
            
            if (number <= 0) {
                System.out.println("Not a positive integer. Enter again.");
            }
            
        } while (number <= 0);
        
        return number;
	}
	
	private static void checkGuess(int guess, int secretNumber) {
		if (guess < 1 || guess > 10) {
			System.out.println("Invalid number. Try again!");
		} else if (guess != secretNumber) {
			System.out.println("Wrong guess. Try again!");
		} else {
			System.out.println("Correct! You guessed the correct number.");
		}
	}
	
	private static int getGuess() {
		System.out.print("guess a number btwn 1 and 10: ");
		return sc.nextInt();
	}
	
	private static boolean checkCharacterCase(char c) {
		return Character.isUpperCase(c);
	}

	private static String displayChar(char c) {
		return Character.isDigit(c) ? "digit" : Character.isAlphabetic(c) ? "letter" : "symbol";
	}

	private static char getCharacter() {
		System.out.print("enter a character: ");
		return sc.nextLine().charAt(0);
	}



	private static boolean hasMoreVowels(String input) {
        input = input.toLowerCase();
        return countVowels(input, 0, 0, 0);
    }

    private static boolean countVowels(String input, int index, int vowels, int consonants) {
        if (index >= input.length()) {
            return vowels > consonants;
        }

        char ch = input.charAt(index);

        if (ch >= 'a' && ch <= 'z') {
            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                vowels++;
            } else {
                consonants++;
            }
        }

        return countVowels(input, index + 1, vowels, consonants);
    }
	
	private static void updateDisplay(String plantName, double plantHeight) {
		increaseHeight(plantHeight);
		displayPlant(plantName, plantHeight);
	}
	
	private static double increaseHeight(double plantHeight) {
		return plantHeight + (plantHeight * 0.10);
	}
	
	private static void displayPlant(String plantName, double plantHeight) {
		System.out.println("Plant name: " + plantName);
		System.out.println("Plant height: " + plantHeight);
	}
	
	private static double getPlantHeight() {
		System.out.print("enter plant height: ");
		return sc.nextDouble();
	}

	private static String getPlantName() {
		System.out.print("enter plant name: ");
		return sc.nextLine();
	}
	
	private static boolean isLongMovie(String duration) {
		return Integer.parseInt(duration) > 150;
	}
	
	private static String getMovieData(String flag) {
		System.out.print("enter " + flag + ": ");
		return sc.nextLine();
	}
	
	private static String getDepartmentName(String majorCode) {
		return majorCode.equals("CS") ? "Computer Science" : majorCode.equals("BIO") ? "Biology" : majorCode.equals("ENG") ? "English" : "Invalid";
	}
	
	private static void displayMajor(String majorCode) {
		String str = switch(majorCode) {
		case "CS" -> "Computer Science";
		case "BIO" -> "Biology";
		case "ENG" -> "English";
		default -> "Invalid major";
		};
		System.out.println(str);
	}
	
	private static String getMajorCode() {
		System.out.print("Enter your major code: ");
		return sc.nextLine().toUpperCase();
	}
	
	private static void printDay(String weekday) {
		if (weekday.equals("monday") || 
			weekday.equals("tuesday") || 
			weekday.equals("wednesday") || 
			weekday.equals("thursday") || 
			weekday.equals("friday")) {
			System.out.println("Weekday");
		} else if (weekday.equals("saturday") || weekday.equals("sunday")) {
			System.out.println("Weekend");
		} else {
			System.out.println("Not valid day. Please try again.");
		}
		
	}

	private static String getStr(String msg) {
		System.out.print(msg);
		return sc.nextLine().trim().toLowerCase();
	}

	private static void printResult(int income, int creditscore) {
		if(income > 50000 && creditscore > 700) {
			System.out.println("You qualify for a loan.");
		} else {
			System.out.println("You do not qualify for a loan.");
		}
		
	}

	private static int getNumber(String msg) {
		System.out.print(msg);
		return sc.nextInt();
	}
	
	private static int getSquare(String flag) {
		System.out.print("enter integer " + flag + ": ");
		return sc.nextInt();
	}

	private static int sumOfSquares(int a, int b) {
		return (a * a) + (b * b);
	}

	private static String getPassword() {
		System.out.print("Enter password: ");
		return sc.nextLine();
	}

	public static boolean isSecurePassword(String password) {
	    return (password != null && password.length() >= 8)
	        ? password.chars().anyMatch(c -> Character.isUpperCase((char) c)) &&
	          password.chars().anyMatch(c -> !Character.isLetterOrDigit((char) c))
	        : false;
	}

	private static void calculatePages(int books, int magazines) {
		int totalPgBooks = 300 * books;
		int totalPgMagazines = 40 * magazines;
		
		System.out.println("Total pages of books: " + totalPgBooks);
		System.out.println("Total pages of magazines: " + totalPgMagazines);
		int totalPg = totalPgBooks + totalPgMagazines;
		System.out.println("Total pages read this year: " + totalPg);
		
	}

	private static int getNum(String flag) {
		System.out.print("Enter # of " + flag + " read this year: ");
		return sc.nextInt();
	}

	private static void average(double score1, double score2, double score3, double score4, double score5) {
		double average = (score1 + score2 + score3 + score4 + score5) / 5;
		System.out.printf("%.2f", average);
		
	}

	private static double getScore() {
		System.out.print("Enter an exam score: ");
		return sc.nextDouble();
	}

}
