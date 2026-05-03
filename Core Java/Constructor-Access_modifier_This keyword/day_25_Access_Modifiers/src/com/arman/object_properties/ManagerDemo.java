package com.arman.object_properties;
//ELC

public class ManagerDemo {
	public static void main(String[] args) {
		Manager smith = new Manager();
		smith.setManagerData(101, "Arman", 65000);
		System.out.println(smith);
		
		System.out.println(".......................");
		
		Manager mksd = new Manager();
		mksd.setManagerData(102, "Mahmood", 75000);
		System.out.println(mksd);

	}

}
