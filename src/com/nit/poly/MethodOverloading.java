package com.nit.poly;

// Key Concept: Method overloading allows multiple methods with
//   the same name but different parameters.

class MathOperations {

	int add(int a, int b) {
		return a + b;
	}

	// Overloaded method
	int add(int a, int b, int c) {
		return a + b + c;
	}
}

public class MethodOverloading {
	public static void main(String[] args) {
		MathOperations mat = new MathOperations();
		System.out.println("sum of 2 digit :- " + mat.add(5, 10));
		System.out.println("sum of 3 digit :- " + mat.add(5, 10, 15));

	}
}