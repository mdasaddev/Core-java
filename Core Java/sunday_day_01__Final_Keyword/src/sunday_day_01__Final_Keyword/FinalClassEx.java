package sunday_day_01__Final_Keyword;

final class A
{
	private int x = 100;
	
	public void setData(int x)
	{
		this.x = x;
		System.out.println("x value is :"+x);
	}
}

/*
class B extends A           //class is final so inheritance not possible 
{
	
}
*/
public class FinalClassEx 
{
	public static void main(String[] args) 
	{
		/*
		B b1 = new B();
		 b1.setData(200);         //inheritance not possible 
	    */
	}

}









//if a class is final then inheritance is not possible 