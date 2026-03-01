package com.nit.interfacs;

// Can we create an object of an interface?
// ---> No 

 interface InterD {
	 void makeSound();
	}

 class Dog implements InterD{
	public void makeSound() {
		 System.out.println("Dog barks..");
	 }
 }
 
 public class InterfaceDemo1 {
	 public static void main(String[] args) {
		 InterD obj = new Dog();  // // Interface reference, child class object
		obj.makeSound();
	}
 }