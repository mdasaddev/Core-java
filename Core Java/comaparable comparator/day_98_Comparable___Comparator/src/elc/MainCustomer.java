package elc;

import java.util.ArrayList;
import java.util.Collections;

import blc.Customer;

public class MainCustomer 
{
	public static void main(String[] args) 
	{
		ArrayList<Customer> cust = new ArrayList<>();
		cust.add(new Customer(222, "D", 2000D));
		cust.add(new Customer(333, "Z", 1500D));
		cust.add(new Customer(111, "B", 1000D));
		
		System.out.println("Before Sorting :");
		cust.forEach(System.out::println);
		
		Collections.sort(cust,(c1,c2)->Integer.compare(c1.getCustomerNumber(), c2.getCustomerNumber()));
		
		System.out.println("After Sorting based on Id :");
		cust.forEach(System.out::println);
		
        Collections.sort(cust,(c1,c2)->c1.getCustomerName().compareTo(c2.getCustomerName()));
		
		System.out.println("After Sorting based on Name :");
		cust.forEach(System.out::println);
		
        Collections.sort(cust,(c1,c2)->Double.compare(c1.getCustomerBill(), c2.getCustomerBill()));
		
		System.out.println("After Sorting based on Bill :");
		cust.forEach(System.out::println);
	}

}
