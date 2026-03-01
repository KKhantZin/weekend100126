package com.jdc.inheritance.default_super;

public class SubClass extends Person {
	
	// name, show()
	String value;
	
	public SubClass(String name) {
		System.out.println("hello"); // after 25
		super("AA");
		this.value = name;
		System.out.println("hello");
	}
	
	public static void main(String[] args) {
		
	}
}
