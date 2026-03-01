package com.jdc.abstraction;

// concrete class
public abstract class Elephant extends Animal {

	Elephant(String name) {
		super(name);
		System.out.println("Super call for Animal(parent).");
	}

	@Override
	void feed(String food) {
		System.out.println("I am eating " + food);
		System.out.println("Moor Moor!!!");
	}
	
	abstract void wash();

}
