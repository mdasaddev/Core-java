package logical;

public class FindMinMax1 {
	public static void main(String[] args) {
		int arr[] = { 6, 3, 2, 1, 5, 5, 4 };
		int min = arr[0]; // 6
		int max = arr[0]; // 6
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] < min) {
				min = arr[i]; // 1
			}
			if (arr[i] > max) {
				max = arr[i]; // 1
			}
		}
		System.out.println("Min is: " + min);
		System.out.println("Max is: " + max);
	}
}