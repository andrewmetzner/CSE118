package p4;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Cat myCat = new Cat();
		
//		myCat.name = "Keke";
//		myCat.breed = "Tabby";
//		myCat.age = 5;
		
		// you can set variables because they are default/package access
		// now test after switch to private
		// if switch to private, not usable, error in compilation
		
		// use method setValues() to set private fields
		myCat.setValues("Keke", "Adopted Tabby", 13);
		System.out.println(myCat.getValues());
	}

}
