package lecture21;

public class q05 {

	public static void main(String[] args) {
		int i = 2;
		int accumulator = 0;
		
		while (i <= 200) {
//			accumulator += i;
//			i = i + 2;
			
			if(i % 2 == 0) {
				accumulator += i;
			}
			i++;
//			System.out.println(i); // debug
		}
		System.out.println(i);
	}
	
}
