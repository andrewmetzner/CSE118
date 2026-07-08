/*
 * Write a program using inputs age (years), weight (pounds), heart rate (beats per minute), and time (minutes), respectively.
 *  Output the average calories burned for a person.

use this formula: 
double yourValue = (years * 0.2757 + weight * 0.03295 + bpm * 1.0781 - 75.4991) * min / 8.368;
        // 49 155 148 60

Output each floating-point value with two digits after the decimal point, which can be achieved as follows:
System.out.printf("%.2f", yourValue);

Ex: If the input is:

49 155 148 60

the output is:

Calories: 736.21 calories

 */

package p7;

import java.util.Scanner;

public class CaloriesBurned {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		double years; // age
		double weight; // pounds
		double heartRate; // bpm
		double time; // minutes
		
		years = sc.nextDouble();
		weight = sc.nextDouble();
		heartRate = sc.nextDouble();
		time = sc.nextDouble();
		
		double yourValue = (years * 0.2757 + weight * 0.03295 + heartRate * 1.0781 - 75.4991) * time / 8.368;
		System.out.printf("Calories: %.2f", yourValue);
	}

}
