package com.jdc.compose;

public class Car {
	
	// Dependency Injection
	Engine eg; // direct access
	
	// setter
//	public void setEg(Engine eg) {
//		this.eg = eg;
//	}
	
	public Car(Engine eg) {
		this.eg = eg;
	}
	
	void drive() {
		eg.start();
		System.out.println("Car is Driving.");
	}
}
