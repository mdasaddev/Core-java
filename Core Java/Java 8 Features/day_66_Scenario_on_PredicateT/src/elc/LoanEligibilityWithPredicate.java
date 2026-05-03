package elc;

import java.util.Scanner;
import java.util.function.Predicate;

public class LoanEligibilityWithPredicate 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Customer Name:");
		String name = sc.nextLine();
		
		System.out.println("Enter Salary:");
		double salary = Double.parseDouble(sc.nextLine());
		
		System.out.println("Enter Credit Score: ");
		int creditScore = Integer.parseInt(sc.nextLine()); 
		
		System.out.println("Enter Age:");
		int age = Integer.parseInt(sc.nextLine());
		
		Customer customer = new Customer(name, salary, creditScore, age);
		
		Customer  c = new Customer(name, salary, creditScore, age);
	    if(c.checkLoanEligibility())
	    	System.out.println(name+" is Eligible for Loan...");
		else
			System.out.println(name+" is NOT Eligible for Loan...");		
	}
}


record Customer(String name,Double salary,Integer creditScore,Integer age )
{
	public boolean checkLoanEligibility()
		{
			Predicate<Customer> cust = c -> (c.salary()>25000 && c.creditScore()>700 && c.age()>21);
			return cust.test(this);
		}
}