package blc;

public class Product implements Comparable<Product>
{
	private Integer productNumber;
	private String ProdutName;
	private Double productPrice;
	
	
	public Product(Integer productNumber, String produtName, Double productPrice) 
	{
		super();
		this.productNumber = productNumber;
		ProdutName = produtName;
		this.productPrice = productPrice;
	}

	@Override
	public int compareTo(Product p) 
	{
		return this.ProdutName.compareTo(p.ProdutName);
	}

	@Override
	public String toString() {
		return "Product [productNumber=" + productNumber + ", ProdutName=" + ProdutName + ", productPrice="
				+ productPrice + "]";
	}
	
	
}
