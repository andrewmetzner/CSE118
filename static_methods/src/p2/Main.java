package p2;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(maxNum(2, 3));
		System.out.println(maxNum(5, 3));
	}
	
	public static int maxNum(int n1, int n2) {
		if(n1 > n2) {
			return n1;
		} else {
			return n2;	
		}
	}

}
