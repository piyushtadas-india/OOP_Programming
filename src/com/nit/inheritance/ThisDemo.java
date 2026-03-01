package com.nit.inheritance;

// This keyword code
class Example {
	int x;

	void SetValues(int x) {
		this.x = x;
		System.out.println(x);
	}
}

public class ThisDemo {
	public static void main(String[] args) {
		Example oj = new Example();
		oj.SetValues(10);
	}
}
