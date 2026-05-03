package day_11.BLC;

public class RoundedSum {
 public static int sumOfRoundedValues(int a, int b, int c) {
	 int ar = a%10;
	 a=(ar<5)?a-ar:(a-ar+10);
	 
	 
	 int br = b%10;
	 b=(br<5)?b-br:(b-br+10);
	 
	 int cr = c%10;
	 c=(cr<5)?c-cr:(c-cr+10);
	 
	 return a+b+c;
 }
}
