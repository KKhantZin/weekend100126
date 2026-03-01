package com.jdc.inheritance;

// IS-A relationship
// Car is Parent Class(Super)
// SportCar is Child class(Sub)

// SportCar is Car.
// Car is not SportCar.
public class SportCar extends Car{
	
	void park() {
		System.out.println("SportCar is Parking.");
	}
	
	void turboOn() {
		System.out.println("SportCar is Driving with Trubo.");
	}
}
