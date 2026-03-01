package com.nit.interfacs;

interface Cat {
	void eat();

	void walk();

}

public class InterfaceDemo2 implements Cat {

	public void eat() {
		System.out.println("eat the cat foood");
	}

	public void walk() {
		System.out.println("walk daily ");
	}

	public static void main(String[] args) {
		InterfaceDemo2 obj = new InterfaceDemo2();
		obj.eat();
		obj.walk();
	}

}
