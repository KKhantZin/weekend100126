package com.jdc.encapsu;

public class Person {
	private String name;
	private int age;
	
	Person(String name, int age) {
		setName(name);
		setAge(age);
	}
	
	public void setName(String name) {
		if(name.isEmpty() && name.isBlank() && name.equals(null)) {
			System.out.println("Error");
		} else {
			this.name = name;
		}
	}
	
	public void setAge(int age) {
		if(age < 0) {
			System.out.println("age > zero");
		} else 
			this.age = age;
	}
	
	void showInfo() {
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
	}
}
