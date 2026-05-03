package elc;

import java.util.Scanner;

import blc.Book;
import blc.Library;

public class BookLibrary 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		Library lib = new Library();
		
		while (true) 
		{
			System.out.println("1. Add Book");
			System.out.println("2. Display Books");
			System.out.println("3. Update Quantity");
			System.out.println("4. Delete Book");
			System.out.println("5. Exit");
			
			System.out.println("Choose an option: ");
			int choice = Integer.parseInt(sc.nextLine());
			switch(choice)
			{
			   case 1 ->
			   {
				   System.out.println("Enter Title: ");
				   String title = sc.nextLine();
				   System.out.println("Enter Author: ");
				   String author = sc.nextLine();
				   System.out.println("Enter ISBN: ");
				   long isbn = Long.parseLong(sc.nextLine());
				   System.out.println("Enter Price: ");
				   double price = Double.parseDouble(sc.nextLine());
				   System.out.println("Enter Quantity: ");
				   int qty = Integer.parseInt(sc.nextLine());
				   lib = new Library();
				   lib.addBook(new Book(title, author, isbn, price, qty));
			   }
			   case 2 ->
			   {
				  lib.displayAllBooks();
			   }
			   case 3 ->
			   {
				   System.out.println("Enter ISBN: ");
				   long isbn = Long.parseLong(sc.nextLine());
				   lib.updateBookQuantityByISBN(isbn);
			   }
			   case 4 ->
			   {
				   System.out.println("Enter Book  Title: ");
				   String title = sc.nextLine();
				   lib.deleteBookByTitle(title);
			   }
			   case 5 ->
			   {
				   
				  System.out.println("Exiting from the Application. Thank you!!!");
				  System.exit(0);
			   }
			   default ->
			   {
				  System.err.println("Invalid Option❌");
			   }
		   }
	    }
	}
}
