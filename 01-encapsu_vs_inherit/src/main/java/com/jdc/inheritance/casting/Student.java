package com.jdc.inheritance.casting;

public class Student extends Person {
	String studentId;
	double gpa;
	
	public Student(String name, int age, String sId, double gpa) {
		super(name, age);
		this.studentId = sId;
		this.gpa = gpa;
	}

	@Override
	void introduce() {
		System.out.println("I am " + name + " , " + 
					       "ID : " + studentId + " , " + 
					       "GPA : " + gpa);
	}
	
	
	void study() {
		System.out.println(name + " is Studying.");
	}
	
	
	
}
