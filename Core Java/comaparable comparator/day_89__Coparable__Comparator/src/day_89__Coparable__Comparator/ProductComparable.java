package day_89__Coparable__Comparator;

import java.util.Arrays;
import java.util.Scanner;

public class ProductComparable 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Number of Products :");
		int size =Integer.parseInt(sc.nextLine());
		Product products[] = new Product[size];
		
		for(int i=0;i<size;i++)
		{
			System.out.println("Enter Product Id :");
			int id = Integer.parseInt(sc.nextLine());
			System.out.println("Enter Product Name :");
			String name = sc.nextLine();
			System.out.println("Enter Product Price :");
			double price = Double.parseDouble(sc.nextLine());
			products[i] = new Product(id,name,price);
	    }
		
		System.out.println("Before Sorting :");
		System.out.println(Arrays.toString(products));
		
		Arrays.sort(products);
		
		System.out.println("After Sorting :");
		System.out.println(Arrays.toString(products));
	}

}
