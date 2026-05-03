package day22.elc;

import java.util.Scanner;

import day22.blc.Employee;

public class EmployeeDemo {
 public static void main(String []args) {
	Employee employee = new Employee();
	Scanner sc = new Scanner(System.in);
	
	System.out.println("Enter Employee name: ");
	String name = sc.nextLine();
	
	System.out.println("Enter Employee Id: ");
	int id = Integer.parseInt(sc.nextLine());
	
	System.out.println("Enter Employee Sallary: ");
	double sallary = Double.parseDouble(sc.nextLine());
	
	
	employee.setEmployeeData(id, name, sallary);
	employee.getEmployeeData();
 }
}
