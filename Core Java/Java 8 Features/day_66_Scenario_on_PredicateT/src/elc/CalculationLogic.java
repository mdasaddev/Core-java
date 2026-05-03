package elc;

import java.util.Scanner;
import java.util.function.Predicate;

public class CalculationLogic 
{
	public static boolean testPredeCate(int n , Predicate<Integer>  p)
	{
		return p.test(n);
	}
	
	
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a no:");
		int n = Integer.parseInt(sc.nextLine());
		
		Predicate<Integer> isEven  = a -> a%2==0;
		System.out.println(CalculationLogic.testPredeCate(n, isEven));
		 
		 
		Predicate<Integer> isGreaterThanTen = a -> a>10;
		System.out.println(CalculationLogic.testPredeCate(n, isGreaterThanTen));
		
		Predicate<Integer> isPrime = a -> isPrime(a);
        System.out.println(CalculationLogic.testPredeCate(n, isPrime));
		sc.close();
		
	}	
	
	public static boolean isPrime(int a)
	{
		for(int i=2;i<a;i++)
		{
			if(a%i==0) return false;
		}
		return true;
	}
}
