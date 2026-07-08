package p6;

import java.util.Scanner;

public class DrivingCosts {
	
	public static void main(String[] args) {
	/*
	Driving is expensive. Write a program with a car's gas mileage (miles/gallon) and the cost of gas (dollars/gallon) as floating-point input, 
	and output the gas cost for 20 miles, 75 miles, and 500 miles.

	Output each floating-point value with two digits after the decimal point, which can be achieved as follows:
	System.out.printf("%.2f", yourValue);

	The output ends with a newline.

	Example: 
	If the input is:
	25.0 3.1599

	where the gas mileage is 25.0 miles/gallon and the cost of gas is $3.1599/gallon, the output is:
	2.53 9.48 63.20

	Note: Real per-mile cost would also include maintenance and depreciation.

	*/
	Scanner sc = new Scanner(System.in);
	double gasMileage;
	double costOfGasPerGallon;
	double mile1 = 20.0;
	double mile2 = 75.0;
	double mile3 = 500.0;
	
	System.out.print("input gas mileage [ex: 25.0]: ");
	gasMileage = sc.nextDouble();
	
	System.out.print("input cost of gas / gallon [ex: 3.1599]: ");
	costOfGasPerGallon = sc.nextDouble();
	
	double cost1 = mile1 / gasMileage * costOfGasPerGallon;
	double cost2 = mile2 / gasMileage * costOfGasPerGallon;
	double cost3 = mile3 / gasMileage * costOfGasPerGallon;
	
	String format = "@ " + mile1 + " miles: %.2f / @ " + mile2 + " miles: %.2f / @ " + mile3 + " miles: %.2f";
	
	System.out.println("\n> Costs");
	System.out.printf(format, cost1, cost2, cost3);
	
	}
	
}
