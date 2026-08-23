
public class CheckingAccount extends BankAccount {
	final double interestRate = 2.10;
	final double overdraftFee = 30.00;
	
	void processWithdrawal() {
		
		balance = super.getBalance();
		if (balance < 0 ) {
			balance -= overdraftFee;
		}
		System.out.printf("Current balance: %,.2f",balance);
	}
	
	void displayAccount() {
		System.out.printf("%n%n%nAccount Information%n"+
				"Name: %s %s %n "+
				"Account ID: %d %n"+
				"Account Balance : $%,.2f%n"+
				"Interest Rate : $%,.2f%n", firstName,lastName,accountID,balance,interestRate);
	}

}
