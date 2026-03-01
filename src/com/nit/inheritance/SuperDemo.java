package com.nit.inheritance;

// constructor are not inherited in java but a child class can 
//  call the parent class constructor by using Super();

class Parent1 {

	Parent1() { // constructor

		System.out.println("Parent class constructor ");
	}
}

class Child1 extends Parent1 {
	Child1() { // constructor

		super(); // Calls Parent class constructor

		System.out.println("child class constructor ");
	}
}

public class SuperDemo {
	public static void main(String[] args) {
		Child1 obj1 = new Child1();

	}
}
