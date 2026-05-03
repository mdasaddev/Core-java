package sunday_day_01__Final_Keyword;

class Student
{
	private int id;
	private String name;
	
	public Student(int id, String name) 
	{
		this.id = id;
		this.name = name;
	}

	@Override
	public String toString() 
	{
		return "Student [id is :" + this.id + ",Student Name is :"+this.name+"]";
	}

}

public class FinalVarEx2 
{
	public static void main(String[] args) 
	{
		final Student s1 = new Student(111,"Scott");
		System.out.println(s1);
		
		/*
		s1 = new Student(111,"Scott");   //error
		System.out.println(s1);
		*/
		
	}
}
