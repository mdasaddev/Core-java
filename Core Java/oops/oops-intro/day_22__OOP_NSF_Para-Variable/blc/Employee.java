package day22.blc;

public class Employee {
	int employeeId;
 	String employeeName;
    double employeeSallary;
		
	//Initializing the object(Dog) properties
	public void setEmployeeData(int id,String name, double sallary) {
			
		employeeId = id;
	 	employeeName = name;
	    employeeSallary = sallary;
	}

	public void getEmployeeData() {
	 System.out.println("Employee Id  is :"+employeeId);
	 System.out.println("Employee Name  is :"+employeeName);
	 System.out.println("Employee Id  is :"+employeeSallary);
	 
	}
}
