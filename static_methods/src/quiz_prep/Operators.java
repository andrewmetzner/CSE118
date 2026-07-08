package quiz_prep;

public class Operators {
	
	public static void main(String[] args) {
		System.out.println(bothTrue(true, true));
		System.out.println(bothTrue(true, false));
		System.out.println(bothTrue(false, true));
		System.out.println(bothTrue(false, false));
		System.out.println();
		System.out.println(atLeastOneTrue(true, true));
		System.out.println(atLeastOneTrue(true, false));
		System.out.println(atLeastOneTrue(false, true));
		System.out.println(atLeastOneTrue(false, false));
		System.out.println();
		System.out.println(exactlyOneTrue(true, true));
		System.out.println(exactlyOneTrue(true, false));
		System.out.println(exactlyOneTrue(false, true));
		System.out.println(exactlyOneTrue(false, false));
		System.out.println();
		System.out.println(negate(true));
		System.out.println(negate(false));
		System.out.println();
		System.out.println(complexCondition(true, true, true));
		System.out.println(complexCondition(true, true, false));
		System.out.println(complexCondition(true, false, true));
		System.out.println(complexCondition(false, true, true));
		System.out.println(complexCondition(true, false, false));
		System.out.println(complexCondition(false, true, false));
		System.out.println(complexCondition(false, false, true));
		System.out.println(complexCondition(false, false, false));
		System.out.println();
		System.out.println(majorityTrue(true, true, true));
		System.out.println(majorityTrue(true, true, false));
		System.out.println(majorityTrue(true, false, true));
		System.out.println(majorityTrue(false, true, true));
		System.out.println(majorityTrue(true, false, false));
		System.out.println(majorityTrue(false, true, false));
		System.out.println(majorityTrue(false, false, true));
		System.out.println(majorityTrue(false, false, false));

	}
	
	public static boolean bothTrue(boolean a, boolean b) {
		return (a == true && b == true) ? true : false;
	}
	
	public static boolean atLeastOneTrue(boolean a, boolean b) {
		return (a == true || b == true) ? true : false;
	}
	
	public static boolean exactlyOneTrue(boolean a, boolean b) {
// INCORRECT		return (a == true && b == true) ? false : (a == false && b == false) ? false : true;
		return (a != b) ? true : false;
	}
	
	public static boolean negate(boolean a) {
		return !a;
	}
	
	public static boolean complexCondition(boolean a, boolean b, boolean c) {
// INCORRECT		return (a == false && b == true && c == false) ? false : true;
		return (a || (!b && !c)) ? true : false;
	}
	
	public static boolean majorityTrue(boolean a, boolean b, boolean c) {
		return (a == true && b == true) || (a == true && c == true) || (b == true && c == true) ? true : false;
	}
	
}
