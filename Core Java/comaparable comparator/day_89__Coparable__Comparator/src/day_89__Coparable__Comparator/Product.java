package day_89__Coparable__Comparator;

public record Product(Integer  id,String name,Double price) implements Comparable<Product>
{
     @Override
	public int compareTo(Product e2) 
	{
		return Double.compare(this.price,e2.price);
	}
}
