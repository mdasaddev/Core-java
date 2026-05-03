package factory_design__pattern;

import java.util.Scanner;

public class ProductDemo {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the no product objects :");
		int noOfObj = sc.nextInt();
		
		for(int i=1;i<=noOfObj;i++) {
			Product product = Product.getProductObject();
			System.out.println(product);
		}
         
		sc.close();
	}

}
