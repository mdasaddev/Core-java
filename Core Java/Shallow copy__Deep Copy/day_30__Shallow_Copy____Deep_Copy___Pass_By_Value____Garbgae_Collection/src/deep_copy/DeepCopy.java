package deep_copy;

public class DeepCopy {

	public static void main(String[] args) 
	{
        Product p1 = new Product(23000);
        System.out.println(p1); //23000
        
        Product p2 = new Product();
        System.out.println(p2);
        
        System.out.println("copy the content of first object to 2nd object");
        p2.setPrice(p1.getPrice());
        System.out.println(p2);   //23000
        
        System.out.println("Modify object 1 price :");
        p1.setPrice(30000);
        
        System.out.println("Final price of both the object");
        System.out.println(p1); //30000
        System.out.println(p2);  //23000
        
        
        
        
   	}

}
