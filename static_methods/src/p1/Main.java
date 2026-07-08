package p1;

public class Main {

	public static void main(String[] args) {
        System.out.println(isEven(2)); // true
        System.out.println(isEven(3)); // false
        System.out.println(isEven(0)); // true
        System.out.println(isEven(-2)); // true
        System.out.println(isEven(-3)); // false
	}
	
	public static boolean isEven(int num) {
		// use the modulus (%) operator to get the remainder
		// if there is no remainder, the number is EVEN
		return num % 2 == 0;
	}
	
}