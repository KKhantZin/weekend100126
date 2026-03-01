package com.jdc.inheritance;

public class Main {
	public static void main(String[] args) {
		var sc = new SportCar();
		sc.hp = 6.7;
		sc.park();
		sc.drive();
			
		System.out.println("BMW\n*******");
		var bm = new BMW();
		bm.turboOn();
		bm.park();
		bm.drive();
		// bm.doSome();
		
		System.out.println("Super Car\n*********");
		var car = new Car();
		car.park();
		car.drive();
		
		Car car1 = new SportCar();
		car1.drive();
		car1.park();
	}
}
