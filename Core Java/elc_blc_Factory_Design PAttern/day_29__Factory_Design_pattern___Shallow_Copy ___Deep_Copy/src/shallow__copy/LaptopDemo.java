package shallow__copy;

public class LaptopDemo {

	public static void main(String[] args)
	{
		Laptop asus = new Laptop(60000);
		System.out.println("Befre modification price is :"+asus.getPrice());
		
		accept(asus);
		System.out.println("after modification price is :"+asus.getPrice());
	}
	
	public static void accept(Laptop lap) 
	{
		lap.setPrice(70000);
	}

}
