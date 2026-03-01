package com.nit.inheritance;

// Definition:-   One class inherits from another class.
//  Use:-   Code reuse and method access from the parent class.

// parent class
 class Animal {
	void eat() {
		System.out.println("This animal eat food.");
	}
}

// child class (inherits Animal)
class Dog extends Animal {
	void bark() {
		System.out.println("Dog barks. ");
	}
}

public class SingleInheritance {
	public static void main(String[] args) {
		Dog myDog = new Dog();
		myDog.eat();
		myDog.bark();
	}

}
