package com.nit.inheritance;

// grandparent class
class Devraoji{
	void sleep() {
		System.out.println("Grandparent sleep.");
	}
}

// parent class
class Liladhar extends Devraoji{
	void walk() {
		System.out.println("liladhar walk");
	}
}

//child class
class Piyush extends Liladhar{
	void paly() {
		System.out.println("piyush play.");
	}
}

public class MultilevelInheritance {
      public static void main(String[] args) {
    	 Piyush p = new Piyush();
    	 p.paly();
    	 p.walk();
    	 p.sleep();
	}
 }
