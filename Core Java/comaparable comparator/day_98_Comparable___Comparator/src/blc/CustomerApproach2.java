package blc;

import java.util.Comparator;

public class CustomerApproach2 implements Comparator<CustomerApproach2>
{
	private Integer customerNumber;
	private String customerName;
	private Double customerBill;
	private String type;
	public CustomerApproach2(Integer customerNumber, String customerName, Double customerBill) 
	{
		super();
		this.customerNumber = customerNumber;
		this.customerName = customerName;
		this.customerBill = customerBill;
	}

	
	
	public Integer getCustomerNumber() {
		return customerNumber;
	}



	public String getCustomerName() {
		return customerName;
	}



	public Double getCustomerBill() {
		return customerBill;
	}


	public void setCustomerNumber(Integer customerNumber) {
		this.customerNumber = customerNumber;
	}



	public void setCustomerName(String customerName) {
		this.customerName = customerName;
	}



	public void setCustomerBill(Double customerBill) {
		this.customerBill = customerBill;
	}




	@Override
	public String toString() {
		return "CustomerApproach2 [customerNumber=" + customerNumber + ", customerName=" + customerName
				+ ", customerBill=" + customerBill + "]";
	}


	public CustomerApproach2(String type) 
	{
		this.type=type;
	}
	

	@Override
	public int compare(CustomerApproach2 c1, CustomerApproach2 c2) 
	{
		return switch(type.toLowerCase())
		{
				case "id"-> Integer.compare(c1.getCustomerNumber(),c2.customerNumber); 
				case "name"-> c1.getCustomerName().compareTo(c2.getCustomerName());
				default -> Double.compare(c1.getCustomerBill(),c2.customerBill);
		};
	}
	
	
	
}
