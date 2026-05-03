package sunday_day_01__Final_Keyword;

class Bird
{
	public final void fly() 
	{
		System.out.println("Generic Bird is flying");
	}
}

class Parrot extends Bird
{
	/*
	public final void fly()    //error
	{
		System.out.println("Generic Bird is flying");
	}
	*/
}

public class FinalMethos 
{
	public static void main(String[] args) 
	{
		Bird bird = new Parrot();
		bird.fly();
	}

}




// Bird class method is final so overriding not possible