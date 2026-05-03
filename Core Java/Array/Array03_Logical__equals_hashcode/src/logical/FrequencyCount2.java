package logical;

import java.util.Arrays;

public class FrequencyCount2 {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 2, 1, 2, 3, 42, 42, 42, 43 };
		Arrays.sort(arr);
		System.out.println(Arrays.toString(arr));
		int c = 1;
		for (int i = 0; i < arr.length - 1; i++) {
			if (arr[i] == arr[i + 1]) {
				c++; // 3
			} else {
				System.out.println(arr[i] + " = " + c);
				c = 1;
			}
			if (i == arr.length - 2 && arr[i] != arr[i + 1]) {
				System.out.println(arr[i + 1] + " = " + c);
			}
		}
	}
}