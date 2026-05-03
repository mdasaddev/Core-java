package day_87_Comparable____Comparator;

import java.util.Arrays;

public class ComparableDemo2 
{
	public static void main(String[] args) 
	{
		String fruits[] = {"Orange","Apple","Mango"};
		
		Arrays.sort(fruits,(s1,s2) -> s2.compareTo(s1));
		
		System.out.println(Arrays.toString(fruits));
	}

}
