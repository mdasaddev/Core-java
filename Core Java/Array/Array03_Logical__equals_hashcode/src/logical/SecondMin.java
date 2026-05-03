package logical;

import java.util.Arrays;

public class SecondMin {

	 public static void main(String[] args) {

	        int arr[] = {6, 3, 2, 1, 5, 5, 4, 1, 1, 1};

	        Arrays.sort(arr);
	        System.out.println(Arrays.toString(arr));
	        // [1, 1, 1, 1, 2, 3, 4, 5, 5, 6]

	        int max = arr[arr.length - 1];
	        boolean found = false;

	        for (int i = arr.length - 2; i >= 0; i--) {
	            if (arr[i] < max) {
	                System.out.println("SECOND MAX = " + arr[i]);
	                found = true;
	                break;
	            }
	        }

	        if (!found) {
	            System.out.println("SECOND MAX NOT FOUND");
	        }
	    }
}