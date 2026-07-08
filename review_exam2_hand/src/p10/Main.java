package p10;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Plant p1 = new Plant("Succulent", 0.50);
		System.out.println("toString: " + p1);
		p1.dislayHeight();
		p1.increaseHeight();
		System.out.println("toString: " + p1);
		p1.dislayHeight();
		
		
	}

}
