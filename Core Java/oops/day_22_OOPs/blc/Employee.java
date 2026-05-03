package day12.blc;

public class Employee {
	int employeeId;
	String employeeName;
	double employeeSallary;

	public void setEmployeeData(int id, String name, double price) {
		employeeId = id;
		employeeName = name;
		employeeSallary = price;
	}

	 public void getEmployeeInfo() {
		System.out.println("Employee Id is :"+employeeId);
		System.out.println("Employee Name is :"+employeeName);
		System.out.println("Employee Sallary is :"+employeeSallary);
		 
	  }
}
