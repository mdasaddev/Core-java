package com.arman.blc;

public class Employee {
	int employeeNumber;
	String employeeName;
	double employeeSalary;
	double updatedSalary; 

	public void setEmployeeDetails(int eno, String name, double salary){
		employeeNumber = eno;
	    employeeName = name;
	    employeeSalary = salary;
	}
	
	
	public void calculateSalaryIncrement() {
		if(employeeSalary <50000) {
			System.out.println("Salary increment amount :"+(employeeSalary*0.10));
		    System.out.println("After increment, Updated salary :"+(employeeSalary+(employeeSalary*0.10)));
		}
		else if(employeeSalary <80000) {
			System.out.println("Salary increment amount :"+(employeeSalary*0.07));
			System.out.println("After increment, Updated salary :"+(employeeSalary+(employeeSalary*0.07)));
		}
		else if(employeeSalary >80000) {
			System.out.println("Salary increment amount :"+(employeeSalary*0.05));
			System.out.println("After increment, Updated salary :"+(employeeSalary+(employeeSalary*0.05)));
		}
	}
	
	public void getEmployeeDetails() {
		System.out.println("Employee Name is :"+employeeName);
		System.out.println("Employee Number is :"+employeeNumber);
		System.out.println("Employee Sallary is :"+employeeSalary);
	}
}
