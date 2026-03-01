package com.jdc.abstraction;

public class Zoo {
	
	Animal[] animals = new Animal[5];
	
	boolean add(Animal animal) {
		for(int i = 0; i < animals.length; i++) {
			if(animals[i] == null) {
				animals[i] = animal;
				System.out.println("Successfully animal added.");
				return true;
			}
		}
		
		return false;
	}
	
	void wash() {
		for(var a : animals) {
			if(a instanceof Elephant) {
				Elephant e = (Elephant)a;
				e.wash();
			} else {
				System.out.println("Why me!! I don't like water.");
			}
		}
	}
	
	void feed(String food) {
		for(var a : animals) {
			if(null != a) {
				a.feed(food);
				System.out.println();
			}
		}
	}
	
	void showBehaviors() {
		for(var a : animals) {
			if(null != a) {
				a.doBehavior();
			}
		}
		
		System.out.println();
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
