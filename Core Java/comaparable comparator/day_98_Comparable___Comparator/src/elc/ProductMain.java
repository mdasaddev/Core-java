package elc;


import java.util.ArrayList;
import java.util.Collections;

import blc.Product;

public class ProductMain {
    public static void main(String[] args) 
    {
        ArrayList<Product> productList = new ArrayList<>();

     
        productList.add(new Product(103, "Laptop", 65000.00));
        productList.add(new Product(101, "Mobile", 30000.00));
        productList.add(new Product(104, "Earphones", 1500.00));
        productList.add(new Product(102, "Charger", 800.00));

        System.out.println("Before Sorting (By Product Name):");
        productList.forEach(System.out::println);

        Collections.sort(productList);

        System.out.println("\nAfter Sorting (By Product Name):");
        productList.forEach(System.out::println);
    }
}
