package logical;

public class UniqueElements {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 2, 3, 4, 4, 5,6,7,9 };
		for (int i = 0; i < arr.length; i++) {
			int c = 0;
			for (int j = 0; j < arr.length; j++) {
				if (arr[i] == arr[j]) 
				{
					c++; // 1
				}
			}
			if (c == 1) {
				System.out.println(arr[i]); // 1 3 5
			}
		}
	}
}