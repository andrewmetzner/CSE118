package p2;

public class MainDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// no object created, this is static and only needs the class and method to be called
/*		System.out.println("Type: " + Calculator.getType());
		
		Calculator.setType("Basic Calculator");
		System.out.println("Type: " + Calculator.getType());
		
		Calculator calc = new Calculator(); // n1 is 0.0, n2 is 0.0
		
		System.out.println(calc);
		
		System.out.println(calc.getN1());
		System.out.println(calc.getN2());
		
		calc.setN1(5.5);
		calc.setN2(2.2);
		
		System.out.println("The sum is: " + (calc.getN1() + calc.getN2())); 
		// put both methods in parenthesis to make it math and not output 2 get method
		
		System.out.println("The difference is: " + (calc.getN1() - calc.getN2()));
		
		System.out.println("The product is: " + (calc.getN1() * calc.getN2())); 
		
		System.out.println("The quotient is: " + (calc.getN1() / calc.getN2())); 
		
		
		// new object
		Calculator calc2 = new Calculator(2.2, 1.1);
		System.out.println("\nUse methods:");
		
		System.out.println("The sum is: " + calc2.add()); 
		// put both methods in parenthesis to make it math and not output 2 get method
		
		System.out.println("The difference is: " + calc2.subtract());
		
		System.out.println("The product is: " + calc2.multiply()); 
		
		System.out.println("The quotient is: " + calc2.divide()); 
*/
		
		System.out.printf("Add: %.2f%n", EZCalculator.add(4.0, 3.0));
		System.out.printf("Subtract: %.2f%n", EZCalculator.subtract(4.0, 3.0));
		System.out.printf("Multiply: %.2f%n", EZCalculator.multiply(4.0, 3.0));
		System.out.printf("Divide: %.2f%n", EZCalculator.divide(4.0, 3.0));
		
		System.out.printf("sqrt: %.2f%n", EZCalculator.sqrt(4.0));
		System.out.printf("exp: %.2f%n", EZCalculator.pow(4.0, 3.0));
		// use arguments in the method calls rather than in constructor or set methods
		
		System.out.println(CalculatorInfo.BRAND);
		System.out.println(CalculatorInfo.MODEL);
		System.out.println(CalculatorInfo.YEAR);
		System.out.println(CalculatorInfo.PRICE);
	}

}
