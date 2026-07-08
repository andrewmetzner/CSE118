package lecture21;

public class q02 {

	public static void main(String[] args) {
//		int n = 5;
		
		for (int n = 1; n < 10; n++) {
			for (int i = 1; i <= 10; i++) {
				System.out.print(n + " * " + i + " = " + (n * i) + "\t");
				//			System.out.println(n + " * " + i + " = " + (n * i));
			} 
			System.out.println();
		}
	}

}
