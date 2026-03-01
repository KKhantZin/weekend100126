package com.jdc.abstractionv3;

public class MyInterface {
	public static void main(String[] args) {
		System.out.println(Inter1.i);
		
		var mc = new MyClass();
		mc.abstractMethod();
		mc.defaultMethod();
		
		// with Annonymous Inner Class(for abstract and interface class)
		Inter1 i1 = new Inter1() {
			@Override
			public void abstractMethod() {
				System.out.println("Hello Annonymous.");
			}
		};
		
		i1.abstractMethod();
		
	}
}

interface Inter1 {
	// 100% - public, abstract, var - static final
	
	// instance variable(no), instance method(no)
	public static final int i = 0;
	
	// constructor(no)
	// Inter1(){}
	
	// helper method
	private void doSome() {
		System.out.println("Hello Private.");
	}
	
	default void defaultMethod() {
		doSome();
	}
	
	void abstractMethod();
	
}

class MyClass implements Inter1 {

	@Override
	public void abstractMethod() {
		System.out.println("Hello Abs from MyClass.");
	}
	
}





