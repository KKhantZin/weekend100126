package com.jdc.abstraction;

public class ZooMain {
	public static void main(String[] args) {
		Zoo zoo = new Zoo();
		
		// polymorphism
		// many shape, many form
		
//		Animal a = new AsianElephant("Mo Mo");
//		a.feed("suger candy");
//		
//		a = new Monkey("Wu Kong");
//		a.feed("banana");
//		
//		a = new PetMonkey("Nga Nyo");
//		a.feed("chocolate");
		
		
		zoo.add(new AsianElephant("Mo Mo"));
		zoo.add(new Monkey("Wu Kong"));
		zoo.add(new PetMonkey("Nga Nyo"));
		zoo.add(new Tiger("Big Tiger"));
		
		System.out.println("\nFeeding animals\n===============");
		zoo.feed("banana");
		
		zoo.feed("meat");
		
		System.out.println("Washing animals\n=================");
		zoo.wash();
		
		System.out.println("\nShow all animal's behaviors\n=====================");
		zoo.showBehaviors();
		
		
		
		
		
		
		
		
		
		
		
	
	}
}
