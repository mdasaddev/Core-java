package day_11.ELC;

import day_11.BLC.Circle;

public class Q5 {	
	    public static void main(String[] args) {
	        // Calling the static method from Circle without object creation
	        String result1 = Circle.getArea(7.0);
	        String result2 = Circle.getArea(0);
	        String result3 = Circle.getArea(-4.5);

	        System.out.println("Area of Circle with radius 7.0: " + result1);     // 153.94
	        System.out.println("Area of Circle with radius 0: " + result2);       // 0
	        System.out.println("Area of Circle with radius -4.5: " + result3);    // 0
	    }
	}
