package day_87_Comparable____Comparator;

import java.util.Arrays;
import java.util.Scanner;

record Employee2(Integer id, String name) {
}

public class ComparableDemo3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the size: ");
		int size = Integer.parseInt(sc.nextLine());

		Employee2[] employees = new Employee2[size];

		for (int i = 0; i < size; i++) {
			System.out.println("Enter Employee Id:");
			int id = Integer.parseInt(sc.nextLine());

			System.out.println("Enter Employee Name:");
			String name = sc.nextLine();

			employees[i] = new Employee2(id, name);
		}

		System.out.println("Original Data: " + Arrays.toString(employees));

		System.out.println("Enter the ID to search:");
		int searchId = Integer.parseInt(sc.nextLine());

		boolean isFound = false;

		for (Employee2 emp : employees) {
			if (emp.id() == searchId) {
				isFound = true;
				break;
			}
		}

		if (isFound) {
			System.out.println("ID is available");
		} else {
			System.err.println("ID is not available");
		}

		sc.close();
	}
}
