package day_31day31.factory_method;

import java.util.Scanner;

public class TestEmployee {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int noOfObjects = sc.nextInt();
		
		if(noOfObjects <0) {
			System.err.println("Invalid input");
			System.exit(0);
		}
		for(int i=0;i<noOfObjects;i++) {
			Employee a = Employee.createEmployeeObject();
			System.out.println(a);
		}

	}

}


class Employee{
	private String name;
	private int id;
	private String department;
	private double salary;
	
	
	public Employee(String name, int id, String department, double salary) {
		super();
		this.name = name;
		this.id = id;
		this.department = department;
		this.salary = salary;
	}
	
	public static Employee createEmployeeObject() {
	
		Scanner sc = new Scanner(System.in);
		String name = sc.nextLine();
		int id = Integer.parseInt(sc.nextLine());
		String department = sc.nextLine();
		double salary = Double.parseDouble(sc.nextLine());
		
		
		return new Employee(name,id,department,salary);
	}

	@Override
	public String toString() {
		return "Employee [name=" + name + ", id=" + id + ", department=" + department + ", salary=" + salary + "]";
	}
	
	
}
