package logical;

import java.util.Arrays;

public class FrequencyCount1 {
	public static void main(String[] args) {

		int arr[] = { 1, 2, 2, 1, 2, 3, 42, 42, 42, 43 }; // [1, 2, *,*, *, 3]

		int max = arr[0];
		for (int i = 0; i < arr.length; i++) {
			if (max < arr[i]) {
				max = arr[i];
			}
		}

		max++;

		for (int i = 0; i < arr.length; i++) {
			int c = 1;
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] == arr[j]) {
					c++;
					arr[j] = max;
				}
			}
			if (arr[i] != max)
				System.out.println(arr[i] + " = " + c);
		}
		System.out.println(Arrays.toString(arr));
	}
}