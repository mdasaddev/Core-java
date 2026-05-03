package com.constructor.elc;

import com.constructor.blc.Car;

public class ConstructorDemo {

	public static void main(String[] args) {
		Car toyota = new Car("Toyota",2025,1500000);
		System.out.println(toyota);
		
		System.out.println("--------------");
		Car BMW = new Car("BMW",2024,-1000000);
		System.out.println(toyota);
		
	}

}
