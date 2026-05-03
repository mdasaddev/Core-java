package logical;

public class FrequencyCount3 {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 2, 1, 2, 3, 42, 42, 42, 43 };

		for (int i = 0; i < arr.length; i++) {
			int c = 1;
			int v = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j] && j < i)
					c++;

				if (arr[i] == arr[j] && j > i)
					v++;
			}
			if (v == 0)
				System.out.println(arr[i] + " = " + c);
		}
	}
}
