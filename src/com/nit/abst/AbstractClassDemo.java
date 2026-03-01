package com.nit.abst;

// Abstract Class (Partial Abstraction - 0% to 100%)

// Abstarct class
abstract class Vehicle {
	abstract void start(); // abstract method(no body)

	void fuel() { // concrete method
		System.out.println("fueling the vehicle...");
	}
}

// child class implementing the abstract method
class Car extends Vehicle {
	@Override
	void start() {
		System.out.println("car starts with a key. ");
	}
}

public class AbstractClassDemo {
	public static void main(String[] args) {
		// Car mycar = new Car();
		Vehicle mycar = new Car(); // Parent reference, Child object
		// parent reference (Vehicle) to hold a child object (Car).
		mycar.start();
		mycar.fuel();

	}

}

///
// * The Vehicle class contains at least one abstract method (start()), which has
//   no body (implementation).
//   
// * If Java allowed us to create an object of Vehicle, we wouldn’t know how
//   start() should work because it is not implemented in the abstract class.
//  
// * To force the child class (Car) to provide an implementation, Java prevents
//   object creation of an abstract class.
//  

//  Q :-  Real-World Analogy
//
//   * Think of Vehicle as a general concept (like a blueprint for all vehicles).
//
//   * You can't drive a blueprint, but you can create specific vehicles like Car, Bike, or 
//      Truck based on that blueprint.
//
