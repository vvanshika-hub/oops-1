package day11_k;
import java.util.Scanner;
public class BankAccount {

	
		int accountNumber;
	    String holderName;
	    double balance;

	    void readData(int accNo, String name, double openingBalance) {
	        accountNumber = accNo;
	        holderName = name;
	        balance = openingBalance;
	    }

	    void deposit(double amount) {

	        if (amount > 0) {
	            balance += amount;
	            System.out.println("Deposit Successful.");
	        } else {
	            System.out.println("Invalid Deposit Amount.");
	        }
	    }

	    void withdraw(double amount) {

	        if (amount <= 0) {
	            System.out.println("Invalid Withdrawal Amount.");
	        } else if (amount > balance) {
	            System.out.println("Insufficient Balance.");
	        } else {
	            balance -= amount;
	            System.out.println("Withdrawal Successful.");
	        }
	    }

	    void displayAccount() {

	        System.out.println("\nACCOUNT SUMMARY");
	        System.out.println("Account Number: " + accountNumber);
	        System.out.println("Holder: " + holderName);
	        System.out.printf("Final Balance: Rs. %.2f\n", balance);
	    }
	}

	public class BankAccountOperations {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        BankAccount account = new BankAccount();

	        System.out.print("Enter Account Number: ");
	        int accNo = sc.nextInt();

	        sc.nextLine();

	        System.out.print("Enter Holder Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Opening Balance: ");
	        double balance = sc.nextDouble();

	        account.readData(accNo, name, balance);

	        System.out.print("Enter Deposit Amount: ");
	        double deposit = sc.nextDouble();
	        account.deposit(deposit);

	        System.out.print("Enter Withdrawal Amount: ");
	        double withdraw = sc.nextDouble();
	        account.withdraw(withdraw);

	        account.displayAccount();

	        sc.close();
	    
	}

}
