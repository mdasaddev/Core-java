package elc;

import java.util.ArrayList;
import java.util.Collections;

import blc.CustomerApproach2;

public class MainCustomerapproach2 
{
	public static void main(String[] args) 
	{
		ArrayList<CustomerApproach2> cust = new ArrayList<>();
		cust.add(new CustomerApproach2(333, "D", 2000D));
		cust.add(new CustomerApproach2(222, "Z", 1500D));
		cust.add(new CustomerApproach2(111, "B", 1000D));
		
		System.out.println("Before Sorting :");
		cust.forEach(System.out::println);
	
		Collections.sort(cust, new CustomerApproach2("id"));
		
		System.out.println("After Sorting based on Id :");
		cust.forEach(System.out::println);
		
		Collections.sort(cust, new CustomerApproach2("name"));
		
		System.out.println("After Sorting based on Name :");
		cust.forEach(System.out::println);
		
		Collections.sort(cust, new CustomerApproach2("bill"));
		
		System.out.println("After Sorting based on Bill :");
		cust.forEach(System.out::println);
		
		
	}
}
