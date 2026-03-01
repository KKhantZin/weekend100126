package com.jdc.inheritance.override;

public class Parent {
	
	// access modifier
	// if parent are public, child must be public.
	// if parent are private, child can't override.
	// if parent are default, child also default or > public
	void doWork() {
		System.out.println("Parent is working.");
	}
}