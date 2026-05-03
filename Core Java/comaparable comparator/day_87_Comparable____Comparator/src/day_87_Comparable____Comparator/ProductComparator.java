package day_87_Comparable____Comparator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

record Product(Integer id, String name, Double price) 
{

}

public class ProductComparator 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		try (sc) 
		{
			System.out.println("Enter the size :");
			int size = Integer.parseInt(sc.nextLine());

			Product products[] = new Product[size];

			for (int i = 0; i < size; i++) {
				System.out.println("Enter Product Id :");
				int id = Integer.parseInt(sc.nextLine());

				System.out.println("Enter Product Name :");
				String name = sc.nextLine();

				System.out.println("Enter Product Price :");
				double price = Double.parseDouble(sc.nextLine());

				products[i] = new Product(id, name, price);
			}

			System.out.println("Original Data :");
			for (Product product : products) 
			{
				System.out.println(product);
			}

			// Anonymous inner class approach
			// sorting based on the product id

			Comparator<Product> compId = new Comparator<Product>() 
			{

				@Override
				public int compare(Product p1, Product p2) 
				{

					return Integer.compare(p1.id(), p2.id());
				}
			};

			Arrays.sort(products, compId);
			System.out.println("Sortng based on the Id :");
			for (Product product : products) 
			{
               System.out.println(product);
			}
			
			
			// sorting based on the product name by using lambda
			Comparator<Product> compName = (p1,p2) -> p1.name().compareTo(p2.name());
			Arrays.sort(products,compName);
			System.out.println("Sortng based on the Name :");
			for (Product product : products) 
			{
               System.out.println(product);
			}
			
			
			// sorting based on the product name by using lambda
			Comparator<Product> compPrice = (p1, p2) -> Double.compare(p1.price(), p2.price());
			Arrays.sort(products, compPrice);
			System.out.println("Sortng based on the Price :");
			for (Product product : products) 
			{
				System.out.println(product);
			}
		}
	}

}
