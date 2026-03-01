package com.nit.abst;

abstract class Vehical{
	String name;
	
	// constructor
	 Vehical(String name) {
		 this.name=name;
		 System.out.println("vehical constructor called");
	}
	 
	 
	 // abstract method ---> no body
	 abstract void fuels();
}




public class AbstractDemo1 extends Vehical {
	
	AbstractDemo1(String name) {
		super(name);
		// TODO Auto-generated constructor stub
	}

	void fuels() {
		System.out.println(name + "fuels is full in tank");
	}
	
public static void main(String[] args) {

	AbstractDemo1 ab = new AbstractDemo1("Honda");
	ab.fuels();
}
}
