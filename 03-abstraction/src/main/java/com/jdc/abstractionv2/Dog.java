package com.jdc.abstractionv2;

public class Dog extends Cannine implements Pet{
	
	@Override
	void greet() {
		System.out.println("Hello I am dog.");
	}
	
	@Override
	public void shakeHand() {
		System.out.println("You can shake with me.");
	}

}
