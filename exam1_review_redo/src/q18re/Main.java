package q18re;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Rectangle r1 = new Rectangle();
		Rectangle r2 = new Rectangle(4, 5);
		
		System.out.printf("Area of rectangle 1: %.0f\n", r1.calculateArea());
		System.out.printf("Area of rectangle 2: %.0f", r2.calculateArea());
	}

}
