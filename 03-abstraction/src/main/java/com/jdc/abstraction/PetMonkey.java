package com.jdc.abstraction;

public class PetMonkey extends Monkey{

	PetMonkey(String name) {
		super(name);
	}
	
	@Override
	void feed(String food) {
		System.out.println("Kwi Kwi :: I like " + food);
	}

}
