package com.constructor.blc;

public class Book {
   private String title;
   private String author;
   private double price;
  
   
   public Book(String title, String author, double price) {
	
	   this.title =title;
	   this.author = author;
	   this.price= price;
   }

   @Override
   public String toString() {
	return "Book [title=" + title + ", author=" + author + ", price=" + price + "]";
   }
   
   
   public void applyDiscount(double discountPercentage) {
	if(discountPercentage <0) {
		System.out.println("Applying Invalid Discount (Negative)");
		System.exit(0);
	}
   }
}
