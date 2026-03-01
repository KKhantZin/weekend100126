package com.jdc.abstractionv2;

public class Wolf extends Cannine implements WildAnimal{
		
	@Override
	void greet() {
		System.out.println("Hello I am wolf.");
	}

	@Override
	public void hunt() {
		System.out.println("I can hunt.");
	}

}
