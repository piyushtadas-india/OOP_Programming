package com.nit.inheritance;

//  multiple inheritance using interfaces 

// 1st interface
interface A {
	void show(); // Abstract method (no implementation)
}

//2st interface
interface B {
	void display();
}

//Class C implements both A and B (achieving multiple inheritance)
class C implements A, B {
	// Implementing the show() method from interface A
	public void show() {
		System.out.println(" Class A method ");
	}

	
	// Implementing the display() method from interface B
	public void display() {
		System.out.println(" class B methods ");
	}
}

public class MultipleInheritance {
	public static void main(String[] args) {
		C obj = new C();
		obj.show();
		obj.display();
	}
}
