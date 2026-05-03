package com.constructor.elc;

import com.constructor.blc.Book;

public class BookStore {

	public static void main(String[] args) {
		Book java = new Book("JAVA","James Gosling",1200);
		
        System.out.println(java);
        java.applyDiscount(-2);
	}

}
