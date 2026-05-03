package deep_copy;

public class Product {
  private double price;

  
  public Product() {
	  price = 0.0d;
  }
  
  public Product(double price) 
  {
	super();
	this.price = price;
  }

  public double getPrice() {
	return price;
  }

  public void setPrice(double price) {
	this.price = price;
  }

  @Override
  public String toString() 
  {
	return "Product [price=" + price + "]";
  }
  
  
}
