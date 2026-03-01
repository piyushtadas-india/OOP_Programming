package com.nit.abst;

// What Happens if a Class Does Not Implement All Methods of an Interface?
// --> If a class does not implement all methods of an interface, then it must be declared abstract.

interface Animals {
	void makesSound(); // abstract method
}

//Abstract class, because it does not implement makeSound()
abstract class Dogg implements Animals {
	void sleep() {
		System.out.println("Dog sleeps...");
	}
}

class Labrador extends Dogg {
	@Override
	public void makesSound() {
		System.out.println("labradog barks..");
	}
}

public class ClassDenotImpAllMethodInterface {
	public static void main(String[] args) {
		Labrador myd = new Labrador();
		myd.makesSound();
		myd.sleep();
	}

}
