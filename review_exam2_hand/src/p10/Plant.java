package p10;

public class Plant {
	private String name;
	private double heightInCM;
	
	public Plant(String name, double heightInCM) {
		this.name = name;
		this.heightInCM = heightInCM;
	}
	
	public void increaseHeight() {
		heightInCM = heightInCM * 1.10;
	}
	
	public void dislayHeight() {
		System.out.println(heightInCM);
	}
	
	public String toString() {
		return "Plant name = " + name + " // Height = " + heightInCM + " cm";
	}
}
