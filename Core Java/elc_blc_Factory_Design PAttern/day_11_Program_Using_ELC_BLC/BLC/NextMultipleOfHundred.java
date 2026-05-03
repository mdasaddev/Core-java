package day_11.BLC;

public class NextMultipleOfHundred {
     public static int getNextMultipleOfHundred(int n) {
    	 int r = n%100;
    	 n=n-r;
    	 n=n+100;
    	 return n;
     }
}
