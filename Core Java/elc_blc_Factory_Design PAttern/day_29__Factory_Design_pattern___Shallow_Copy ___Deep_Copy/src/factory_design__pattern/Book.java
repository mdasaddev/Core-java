package factory_design__pattern;

public class Book {
  private String title;
  private String author;
  private double price;
  
  
  public Book(String title, String author, double price)
  {
	super();
	this.title = title;
	this.author = author;
	this.price = price;
  }
 
   public static Book getBookObject()
   {
	  return new Book("Java", "James Gosling", 1500);  
   }

   @Override
   public String toString() {
	 return "Book [title=" + title + ", author=" + author + ", price=" + price + "]";
   }
   
}
