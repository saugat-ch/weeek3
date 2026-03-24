package week3;

public class qn13 {
	public static void main(String[] args) {
		wok  a = new wok(123,233.34,"saugat", "Biratnager 0000");
		wok  b = new wok(234,211.34,"sudhamshu", "Biratnager 140000");
		wok  c = new wok(345,23323.34,"ujjwal", "Biratnager 120000");
	}
}

class wok extends BankAccount{
	
	public wok(int accountNumber, double balance,
			String accountHolderName,
			String accountHolderAddress) {
		
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.accountHolderName = accountHolderName;
		this.accountHolderAddress = accountHolderAddress;
		
		System.out.println("Account Number: "+ accountNumber);
		System.out.println("Balance: "+balance);
		System.out.println("Account Holder's Name: "+accountHolderName);
		System.out.println("Account Holder's Address: "+ accountHolderAddress);
		
	}
	
	public wok(int accountNumber, double balance, 
			String accountHolderName) {
		
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.accountHolderName = accountHolderName;
		
		System.out.println("Account Number: "+ accountNumber);
		System.out.println("Balance: "+balance);
		System.out.println("Account Holder's Name: "+accountHolderName);
		
	}
	
	public wok(int accountNumber, double balance) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		System.out.println("Account Number: "+ accountNumber);
		System.out.println("Balance: "+balance);
	}
}