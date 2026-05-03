package logical;

public class FrequencyCount4 {

	public static void main(String[] args) {

		int arr[] = { 1, 2, 1, 2, 2, 3, 42, 42 };

		for (int i = 0; i < arr.length; i++) {
			int c = 1;
			int x = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j] && j < i)
					x++;
				if (arr[i] == arr[j] && j > i)
					c++; // 3
			}
			if (x == 0)
				System.out.println(arr[i] + "=" + c);
			// 1 =2
			// 2 =3
		}

	}
}