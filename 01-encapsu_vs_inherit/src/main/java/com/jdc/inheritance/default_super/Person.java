package com.jdc.inheritance.default_super;

public class Person {
	
	String name; // null
	
	Person(String name) {
		this.name = name;
	}
	
	void show() {
		System.out.println("Name : " + name);
	}
}
