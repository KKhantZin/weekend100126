package com.jdc.abstraction;

public class Monkey extends Animal {

	Monkey(String name) {
		super(name);
	}

	@Override
	void feed(String food) {
		System.out.println("Kwi Kwi, So yummy!!! I like" + food);
	}
	
	void dance() {
		System.out.println("I can dance.");
	}

	@Override
	void doBehavior() {
		System.out.println("I can go everywhere on the tree.");
		
	}
	
	

}
