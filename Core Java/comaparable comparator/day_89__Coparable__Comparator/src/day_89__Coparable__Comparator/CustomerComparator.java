package day_89__Coparable__Comparator;

import java.util.Arrays;
import java.util.Scanner;

public class CustomerComparator 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number of Customer :");
		int size =Integer.parseInt(sc.nextLine());
		Customer customers[] = new Customer[size];
		
		for(int i=0;i<size;i++)
		{
			System.out.println("Enter Customer Id :");
			int id = Integer.parseInt(sc.nextLine());
			System.out.println("Enter Customer Name :");
			String name = sc.nextLine();
			System.out.println("Enter Customer Bill :");
			double price = Double.parseDouble(sc.nextLine());
			customers[i] = new Customer(id,name,price);
	    }
		
		System.out.println("Before Sorting :");
		System.out.println(Arrays.toString(customers));
		
		Arrays.sort(customers,(p1,p2) -> Integer.compare(p1.id(), p2.id()));
		
		System.out.println("After Sorting By Id :");
		System.out.println(Arrays.toString(customers));
		
        Arrays.sort(customers,(p1,p2) -> p1.name().compareTo(p2.name()));
		
		System.out.println("After Sorting By Name :");
		System.out.println(Arrays.toString(customers));
		
		
        Arrays.sort(customers,(p1,p2) -> Double.compare(p1.bill(), p2.bill()));
		
		System.out.println("After Sorting By Bill :");
		System.out.println(Arrays.toString(customers));
	}

}
