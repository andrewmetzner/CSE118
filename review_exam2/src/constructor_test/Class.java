// test out default constructor to see how it prints each type

package constructor_test;

public class Class {
	String string;
	byte i1;
	short i2;
	int i3;
	long i4;
	float d1;
	double d2;
	char ch;
	boolean b;

	@Override
	public String toString() {
		return "Class [string=" + string + ", i1=" + i1 + ", i2=" + i2 + ", i3=" + i3 + ", i4=" + i4 + ", d1=" + d1
				+ ", d2=" + d2 + ", ch=" + ch + ", b=" + b + "]";
	}
}
