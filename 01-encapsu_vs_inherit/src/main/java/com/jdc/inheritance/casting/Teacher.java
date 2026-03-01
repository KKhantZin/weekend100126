package com.jdc.inheritance.casting;

public class Teacher extends Person {
	
	String subject;
	int exp;
	
	public Teacher(String name, int age, String subject, int exp) {
		super(name, age);
		this.subject = subject;
		this.exp = exp;
	}

	@Override
	void introduce() {
		System.out.println("I am : " + name + " , " +
							"teaching : " + subject + " for " + exp + " years.");
	}
	
	void learn() {
		System.out.println(name + " is teaching " + subject);
	}
	
}
