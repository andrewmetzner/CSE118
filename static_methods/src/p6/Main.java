package p6;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* 6. Find the Smallest of Three Numbers
			Write a method minOfThree(int a, int b, int c) that returns the smallest value.
			Signature: public static int minOfThree(int a, int b, int c)
		*/
		
	System.out.println("minOfThree - uses if statements, assumes first int at min then works through b and c");
	System.out.println(minOfThree(1, 2, 3));
	System.out.println(minOfThree(6, 4, 5));
	System.out.println(minOfThree(-2, -1, 2));
	System.out.println("----------------------------------------------------------------------------------------");
	System.out.println("min - uses a return of Math.min(x, Math.min(y, z));");
	System.out.println(min(1, 2, 3));
	System.out.println(min(6, 4, 5));
	System.out.println(min(-2, -1, 2));
		
	}
	
	public static int minOfThree(int a, int b, int c) {
        int min = a; // start with a as assume minimum
        
        if (b < min) {
            min = b;
        }
        
        if (c < min) {
            min = c;
        }
        
        return min;
	}
	
	public static int min(int x, int y, int z) {
		return Math.min(x, Math.min(y, z));
	}
	
	public static int min2(int x, int y) {
		return Math.min(x, y);
	}

}