package com.constructor.elc;

import com.constructor.blc.Employee;

public class TesterEmployee {

	public static void main(String[] args) {
		Employee john = new Employee("John", "Doe", 101, 50000, 7);
		john.calculateSalary();
		
		System.out.println(john);
		
		
		System.out.println("------------------------");
		
		Employee Michael = new Employee("Michael", "Johnson", 105, 450000, -5);
		Michael.calculateSalary();
		
		System.out.println(Michael);
	}

}
