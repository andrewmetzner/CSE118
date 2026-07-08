package p3;

import java.util.Arrays;

public class MainStudent {

	public static void main(String[] args) {
		Student s1 = new Student("A", 1.1);
		Student s2 = new Student("B", 3.0);
		Student s3 = new Student("C", 4.2);
		Student s4 = new Student("D", 1.6);
		Student s5 = new Student("E", 2.2);
		Student s6 = new Student("F", 2.1);
		
		Student[] arr1 = {s1, s2, s3, s4, s5, s6};
		System.out.println(Arrays.toString(arr1));
	}
}
