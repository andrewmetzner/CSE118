package q18re;

public class Rectangle {
	private double length;
	private double width;
	
	public Rectangle() {
		length = 10;
		width = 5;
	}
	
	public Rectangle(double length, double width) {
		this.length = length;
		this.width = width;
	}
	
	public double calculateArea() {
		return length * width;
	}
}
