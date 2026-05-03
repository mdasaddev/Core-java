package factory_design__pattern;

import java.util.Scanner;

public class Product {
	 private int id;
	 private String name;
	 private double price;
	 
	 
	 public Product(int id, String name, double price)
	 {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
	 }
	 
	 //static factory Method
	 public static Product getProductObject() {
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Enter Product Id :");
		 int id = Integer.parseInt(sc.nextLine());
		 
		 System.out.println("Enter Product Name :");
		 String name = sc.nextLine();
		 
		 System.out.println("Enter Product Price :");
		 double price = Double.parseDouble(sc.nextLine());
		 
		 return new Product(id, name, price);
	 }

	 @Override
	 public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	 }
	 
	 
	 
}
