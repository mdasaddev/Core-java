package elc;

import java.util.Scanner;
import java.util.function.Predicate;

public class CarSelling 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println();System.out.println("Enter the brand name of the Car :");
		String name = sc.nextLine();
		
		System.out.println("Enter the price of the Car :");
		double price = Double.parseDouble(sc.nextLine());
		
		System.out.println("Enter the mileage of the Car :");
		int mileage = Integer.parseInt(sc.nextLine());
		
		Car car = new Car(name, price, mileage);
		
		Predicate<Car> p = c -> c.price()<500000 && c.mileage()>=22;
			
		if(p.test(car))
		
			System.out.println(name+" is eligible for sale");
		else
			System.out.println(name+" is not eligible for sale");
	}

}


record Car(String brand,Double price,Integer mileage)
{
	
}