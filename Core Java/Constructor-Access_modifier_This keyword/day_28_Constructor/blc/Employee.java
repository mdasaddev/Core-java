package com.constructor.blc;

public class Employee {
   
	 private String firstName;
	 private String lastName;
	 private int employeeId;
	 private double salary;
	 private int noOfProjectd;
	 
	 
	 public Employee(String firstName,String lastName, int employeeId,  double salary, int noOfProjectd) {
		
		 this.firstName = firstName;
   		 this.lastName = lastName;
   		 this.employeeId = employeeId;
   		 this.salary = salary;
   		 this.noOfProjectd = noOfProjectd;
	 }
	 
	 
	 
	 public void calculateSalary() {
		 
		if(noOfProjectd <0) {
			System.out.println("Invalid Number of Projects (Negative Value)");
			System.exit(0);
		}
		else if(noOfProjectd>20){
			salary += 15000;
		}
		else if(noOfProjectd >10) {
			salary += 10000;
		}
		else if(noOfProjectd>5) {
			salary += 5000;
		}
	}



	 @Override
	 public String toString() {
		return "Employee [firstName=" + firstName + ", lastName=" + lastName + ", employeeId=" + employeeId
				+ ",updated salary=" + salary + ", noOfProjectd=" + noOfProjectd + "]";
	 }
	 
	 
	 
}

