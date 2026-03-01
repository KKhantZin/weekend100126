package com.jdc.abstraction;

public abstract class Animal {
	
	String name;
	
	Animal(String name) {
		this.name = name;
	}
	
	abstract void feed(String food);
	abstract void doBehavior();

}
