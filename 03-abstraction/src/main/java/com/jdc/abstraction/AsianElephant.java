package com.jdc.abstraction;

public class AsianElephant extends Elephant{

	AsianElephant(String name) {
		super(name);
	}

	@Override
	void feed(String food) {
		System.out.println("I am asian elephant, I like " + food);
	}

	@Override
	void wash() {
		System.out.println("I am asian elephant, I like water");
	}

	@Override
	void doBehavior() {
		System.out.println("I am strong.");
	}

}
