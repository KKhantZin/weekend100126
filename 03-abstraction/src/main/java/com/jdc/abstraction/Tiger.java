package com.jdc.abstraction;

public class Tiger extends Animal {

	Tiger(String name) {
		super(name);
	
	}

	@Override
	void feed(String food) {
		if(food.equals("meat")) {
			System.out.println("Wos !! so yummy");
			System.out.println("I like " + food);
		} else {
			System.out.println("So bitch !! I hate " + food + " , you feed");
		}
	}

	@Override
	void doBehavior() {
		System.out.println("You can call me big tiger, I can hunt.");
	}
	
	

}
