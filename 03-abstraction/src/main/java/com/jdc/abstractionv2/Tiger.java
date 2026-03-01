package com.jdc.abstractionv2;

public class Tiger extends Feline implements WildAnimal{

	@Override
	void greet() {
		System.out.println("Hello I am tiger.");
	}

	@Override
	public void hunt() {
		System.out.println("I can hunt.");
	}

}
