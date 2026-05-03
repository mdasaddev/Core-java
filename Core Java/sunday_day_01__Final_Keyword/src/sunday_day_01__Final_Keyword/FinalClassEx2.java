package sunday_day_01__Final_Keyword;

final class Test
{
	private int data = 100;
	
	public Test(int data)
	{
		this.data = data;
		System.out.println("Data value is "+data);
	}
}

public class FinalClassEx2 
{
	public static void main(String[] args) 
	{
	Test t1 = new Test(200); 
}
}