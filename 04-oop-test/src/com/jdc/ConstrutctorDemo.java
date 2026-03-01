package com.jdc;

public class ConstrutctorDemo {
	public static void main(String[] args) {
		var c1 = new Child();
		c1.show();
	}
}

class Parent{
	String name;
	
	public Parent(String name) {
		super();
		this.name = name;
	}

	void show() {
		System.out.println("Show Method form parent.");
	}
}

class Child extends Parent {
	
	Child() {
		super("Hello");
		System.out.println("Default Const from Child.");
	}
}
