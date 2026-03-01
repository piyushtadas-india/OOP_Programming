package com.nit.inheritance;

 // method ovveriding in inheritance


// parent class
class Parents {
	void sho() {
		System.out.println("This is the parent class method");
	}
}


// child class 
class Childs extends Parents{
	void sho() {
		System.out.println("This is the childs class method ");
	}
}



public class Overidinginheritance {
 public static void main(String[] args) {
	Parents pa = new Childs();   // Parent reference, Child object
	pa.sho();
}
	
}
