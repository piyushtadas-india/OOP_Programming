package com.nit.Encap;

class Person {
	private String name; // Private variable (data hiding)

	// Getter method to get value
	public String getName() {
		return name;
	}

	// setter method to set value
	public void setName(String name) {
		this.name = name;
	}
}

public class EncapsulationDemo {
	public static void main(String[] args) {
		Person p = new Person();
		p.setName("piyush");
		System.out.println("Name : " + p.getName());
	}
}

// name variable private आहे, त्यामुळे direct access करू शकत नाही.