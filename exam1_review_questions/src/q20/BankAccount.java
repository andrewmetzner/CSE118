package q20;

public class BankAccount {
	private String accountNumber;
	private double balance;
	
	void deposit(double amount) {
		System.out.printf("Depositing $%.0f...\n", amount);
		balance += amount;
		printBalance();
	}
	
	void withdraw(double amount) {
		System.out.printf("Withdrawing $%.0f...\n", amount);
		balance -= amount;
		printBalance();
	}
	
	void printBalance() {
		System.out.printf("New Balance: $%.0f\n", balance);
	}
}
