package com.jdc.abstractionv2;

import java.sql.ShardingKey;

public class Main {
	public static void main(String[] args) {
		Animal a = new Hippo();
		a = new Tiger();
		a = new Cat();
		a = new Dog();
		a = new Wolf();
		
		Dog d = new Dog();
		shakingHand(d);
		
		Cat c = new Cat();
		shakingHand(c);
		
		var t = new Tiger();
		var w = new Wolf();
		
		hunt(t);
		hunt(w);
	}
	
	static void hunt(WildAnimal w) {
		w.hunt();
	}
	static void shakingHand(Pet p) {
		p.shakeHand();
	}
}
