package com.nit.poly;

//  child class method replaces the parent class method.
// that way parent class statement was not printed.
class Parent2{
	void show() {
		System.out.println("This is the parent class ");
	}
}

class Child2 extends Parent2{
	@Override
	void show() {
		System.out.println("this is the child class ");
	}
}

public class MethodOverriding {
	public static void main(String[] args) {
    Parent2 ct = new Child2();
		// Child2 chi = new Child2();		
     ct.show();

	}

}
 
/*
 * When method overriding happens, the child class method replaces the parent
 * class method.
 * 
 * In Java, dynamic method dispatch (runtime polymorphism) ensures that the
 * overridden method in the child class is executed.
 * 
 * The parent class method show() is replaced by the child class version.
 * 
 */