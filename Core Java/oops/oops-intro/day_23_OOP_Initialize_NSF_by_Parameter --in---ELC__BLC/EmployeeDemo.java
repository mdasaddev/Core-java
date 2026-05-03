package day23.codee;
import java.util.Scanner;
   
 class Employee {
	int employeeId;
	String employeeName;
	double employeeSalary;
	char employeeGrade;
	public void setEmployeeData(int id, String name, double Salary) {
	employeeId = id;
	employeeName = name;
	employeeSalary = Salary;
	}
	public void getEmployeeData() {
	System.out.println("Employee Id is :"+employeeId);
	System.out.println("Employee Name is:"+employeeName);
	System.out.println("Employee Salary is :"+employeeSalary);
	System.out.println("Employee Grade is :"+employeeGrade);
	}
	//Initializing the employeeGrade based on the salary
	public void calculateEmployeeGrade () {
	if(employeeSalary >=100000)
	employeeGrade = 'A';
	else if(employeeSalary >=75000)
	employeeGrade = 'B';
	else if(employeeSalary >=50000)
	employeeGrade = 'C';
	else
	employeeGrade = 'D';
	}
	}

 public class EmployeeDemo {
	public static void main (String[] args) {
	Scanner sc = new Scanner (System.in) ;
	System.out.print("Enter Employee Id :");
	int id = Integer.parseInt(sc.nextLine());
	System.out.print("Enter Employee Name:");
	String name = sc.nextLine();
	System.out.print("Enter Employee Salary :");
	double salary = Double.parseDouble(sc.nextLine());
	Employee e1 = new Employee();
	e1. setEmployeeData(id, name, salary);
	e1.calculateEmployeeGrade();
	e1.getEmployeeData();
	sc. close();
	}
	}