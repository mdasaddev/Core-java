package shallow_copyy;

public class ShallowCopy {

	public static void main(String[] args) {
		Laptop lap1 = new Laptop("Dell",90000);
		System.out.println(lap1);
		
		Laptop lap2 = lap1;
		System.out.println(lap2);
		
		System.out.println();
		System.out.println("Modification by using lap2");
		System.out.println();
		
		lap2.setBrand("HP");
		lap2.setPrice(95000);
		
		System.out.println(lap1);
		System.out.println(lap2);

	}

}
