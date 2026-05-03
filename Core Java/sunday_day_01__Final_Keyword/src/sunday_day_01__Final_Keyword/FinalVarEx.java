package sunday_day_01__Final_Keyword;

class A1
{
	final int A1 = 10;
	public void setData()
	{
	  //A = 10;   //error
		System.out.println("A value is :"+A1);
	}
}

public class FinalVarEx 
{
	public static void main(String[] args) 
	{
		A1 a = new A1();
		a.setData();
	}

}
