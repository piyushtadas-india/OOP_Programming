package com.nit.inheritance;

// Definition :- One parent class has multiple child classes.

// Use :- Common functionality in a parent class shared by multiple child classes.

// parent class
class Animal1 {
	void makeSound() {
		System.out.println("Animal make diffrent sound. ");
	}
}

// 1st child class
class Dogs extends Animal1 {
	void bark() {
		System.out.println("Dog barks ");
	}
}

// 2nd child class
class Cat extends Animal1 {
	void meow() {
		System.out.println("cat meows . ");
	}
}

public class HierarchicalInheritance {
	public static void main(String[] args) {
		Dogs d = new Dogs();
		System.out.println("1st child class ");
		d.makeSound();
		d.bark();
		
		System.out.println();

		Cat c = new Cat();
		System.out.println("2nd child class ");
		c.makeSound();
		c.meow();
	}
}
