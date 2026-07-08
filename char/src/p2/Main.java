package p2;

public class Main {
	
	public static void main(String[] args) {
		Character c = new Character("Charlie");
		Character d = new Character("John", 20);
		
		System.out.println(c.getCharacterName() + " " + c.getLevel());
		System.out.println(d.getCharacterName() + " " + d.getLevel());
		d.setLevel(21);
		System.out.println(d.getCharacterName() + " " + d.getLevel());
	}
}
