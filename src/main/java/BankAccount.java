
public class BankAccount {
	String firstName;
	String lastName;
	int accountID;
	double balance;
	
	BankAccount(){
		balance = 0.0;
	}
	
	void deposit(double b) {
		balance += b;
	}
	
	void withdrawal(double w) {
		balance -= w;
		
	}
	
	void setFirstName(String fn) {
		firstName = fn;
	}
	
	void setLastName(String ln) {
		lastName = ln;
	}
	
	void setAccID(int a) {
		accountID =a;
	}
	
	double getBalance() {
		return balance;
	}
	
	void accountSummary() {
		System.out.printf("Account Information%n"+
				"Name: %s %s %n "+
				"Account ID: %d %n"+
				"Account Balance: %,.2f%n",firstName,lastName,accountID,balance);
	}

}
