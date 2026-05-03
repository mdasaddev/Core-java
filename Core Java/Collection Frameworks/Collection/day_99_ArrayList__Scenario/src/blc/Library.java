package blc;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Library 
{
	private ArrayList<Book> books;
	Scanner sc = new Scanner(System.in);
	
	public Library() 
	{
		books = new ArrayList<Book>();
	}
	
	public void addBook(Book book)
	{
		if(!existISBN(book))
		{
		  books.add(book);
		 
		  System.out.println("Book added successfully.");
		}
		else
			System.err.println("Book with the same ISBN ..... already exists.");
	}
	
	private boolean existISBN(Book book)
	{
		boolean isexist = false;
		for(Book b : books)
		{
			if(b.getIsbn()==book.getIsbn())
				isexist = true;
			else
				b.setQuantity(b.getQuantity()+1);
				isexist = false;	
		}
		return isexist;
	}
	/*
	private Book searchBookByISBN(long isbn)
	{
		if(true)
			return  books.get(0);
	else
		return books.get(0);
	}
	*/
	public void displayAllBooks()
	{
	   
		for(Book b : books)
		{
			System.out.println(b.displayBook());
		}
	}
	
	public void updateBookQuantityByISBN(long isbn)
	{
		System.out.println("Updating quantity of book : ");
		System.out.println("Enter new Quantity: ");
		int qty = Integer.parseInt(sc.nextLine());
		
		if(qty <0)
		{
			System.out.println("Invalid quantity.");
		}
		else
		{
			for( Book b : books)
			{
				if(b.getIsbn()==isbn)
				{
					b.setQuantity(qty);
					System.out.println("Quantity updated successfully.new quantity = "+b.getQuantity());
				} 
				else
					System.err.println("Invalid ISBN");
		   }	
		}
	}
	
	public void deleteBookByTitle(String title)
	{
		Iterator<Book> i = books.iterator();
		boolean found = false;
			while(i.hasNext())
			{
				Book book = i.next();
			  
				if(book.getTitle().equals(title))
			    {
				   i.remove();
				   System.out.println(book.getTitle()+" book has removed successfully...");
				   found = true;
		            break;
			    } 
			}
			 if (!found)
			 {
	      	       System.err.println("Invalid Title");
		    }
	}
}
	