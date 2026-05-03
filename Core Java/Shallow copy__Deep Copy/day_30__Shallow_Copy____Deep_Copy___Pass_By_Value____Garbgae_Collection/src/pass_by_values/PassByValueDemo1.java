package pass_by_values;

public class PassByValueDemo1 {

	public static void main(String[] args) {
		Customer c1 = new Customer();
		System.out.println("Current Balance is :"+c1.getBalance());

		updateBalance(c1);
		System.out.println("Balance after updation is :"+c1.getBalance());
	}
	
	public static void updateBalance(Customer cust) {
		cust.setBalance(18000);
	}

}
