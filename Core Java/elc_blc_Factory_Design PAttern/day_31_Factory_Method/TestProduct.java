package day_31day31.factory_method;


import java.util.Scanner;

public class TestProduct {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		int noOfObjects = sc.nextInt();
		
		if(noOfObjects <0) {
			System.err.println("Invalid input");
			System.exit(0);
		}
		for(int i=0;i<noOfObjects;i++) {
          Product a = Product.createProductObject();
			System.out.println(a);
		}

	}
}

class Product{
	private int id;
	private String name;
	private double price;
	private int quantity;
	
	
	public Product(int id, String name, double price, int quantity) {
		super();
		this.id = id;
		this.name = name;
		this.price = price;
		this.quantity = quantity;
	}
	
	
	public static Product createProductObject() {
		  
		Scanner sc = new Scanner(System.in);
		int id = Integer.parseInt(sc.nextLine());
		String name = sc.nextLine();
		double price = Double.parseDouble(sc.nextLine());
		int quantity = Integer.parseInt(sc.nextLine());
		
		return new Product(id, name, price,quantity);
	}


	@Override
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + ", quantity=" + quantity + "]";
	}
	
	
	
}
