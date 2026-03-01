package com.nit.abst;

abstract class Animal1{
	Animal1(){ // constructor
		System.out.println("Animal constructor called ");
	}
	
	abstract void makeSound(); // no body 
}

class Dog1 extends Animal1{
	@Override
	void makeSound() {  // Provides an implementation (with body)
		System.out.println("Dog barks..");
	}
}


public class AbstractClassConstructor {
	public static void main(String[] args) {
	 Dog1 dd = new Dog1();
   // "Animal constructor called" when an object of a subclass (like Dog) is created.
	}

}



// Important Note:-->

// Animal has a constructor, we cannot create an object of Animal directly (since it’s abstract).
// But when we create an object of Dog, the Animal constructor is still called first because of inheritance.

