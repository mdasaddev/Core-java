package pass_by_values;

public class passByValueDemo2 {

	public static void main(String[] args) {
		Employee e1 = new Employee();
		System.out.println("Current Salary is :"+e1.getSalary());//65000
		
		updateSalary(e1);
		System.out.println(e1.getSalary());
		

	}

	public static void updateSalary(Employee emp)
	{
		emp = new Employee();
		emp.setSalary(90000);
	}
}
