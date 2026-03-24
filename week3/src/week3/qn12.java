package week3;

public class qn12 {
	public static void main(String[] args) {
		Customer cus1 = new Customer(1, "saugat", 123);
		Customer cus2 = new Customer(2, "sujal", 234);
		Customer cus3 = new Customer(3, "pakistan", 345);
		
	}
}

class Customer{
	private int customerID;
	private String name;
	private int BankAccount;
	
	public Customer(int customerID, String name, int BankAccount) {
		this.customerID = customerID;
		this.name = name;
		this.BankAccount = BankAccount;
		
		System.out.println("CustomerID: "+ customerID);
		System.out.println("Name: "+ name);
		System.out.println("Bank Account: "+ BankAccount);
	}
}
