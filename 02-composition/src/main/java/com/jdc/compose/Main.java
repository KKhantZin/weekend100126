package com.jdc.compose;

public class Main {
	public static void main(String[] args) {
		Car c = new Car(new GasEngine());
		c.drive();
	}
}
