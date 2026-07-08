package q18;

public class Rectangle {
	private int length;
	private int width;
	
	public Rectangle(int length, int width) {
		this.length = length;
		this.width = width;
	}
	
	public Rectangle() {
		this.length = 5;
		this.width = 10;
	}
	
	int calculateArea() {
		return length * width;
	}
}
