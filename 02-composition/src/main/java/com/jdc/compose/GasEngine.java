package com.jdc.compose;

public class GasEngine extends Engine {

	@Override
	void start() {
		System.out.println("Starting with gas engine.");
	}
	
	void withHp() {
		System.out.println("Can drive with hp.");
	}
}
