package com.nit.abst;

// Interface (Full Abstraction - 100%)

// Interface (100% Abstraction)
interface Animal{
	void makesound(); // abstract method (no implementation)
}


// implementing the interface
class Dog implements Animal{
 public void makesound() {
		System.out.println("Dog barks..");
	}
}

public class AbstractionInterface {
   public static void main(String[] args) {
	Animal md = new Dog(); // Interface reference, Child object
    // Parent reference (Animal) holds a child object (Dog). 
	// This is runtime polymorphism
	md.makesound();
    }
}