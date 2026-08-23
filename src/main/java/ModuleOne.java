public class ModuleOne {

	public static void main(String[] args) {
		CheckingAccount ca =new CheckingAccount();
		ca.firstName = "Rene";
		ca.lastName = "Sequeira";
		ca.accountID = 12345;
		
		ca.deposit(2500.56);
		ca.withdrawal(2501.25);
		ca.processWithdrawal();
		ca.accountSummary();
		ca.displayAccount();

	}

}
