package com.jdc.abstractionv2;

public class Cat extends Feline implements Pet{
	
	@Override
	void greet() {
		System.out.println("Hello I am cat.");
	}

	@Override
	public void shakeHand() {
		System.out.println("You can shake with me.");
	}


}
