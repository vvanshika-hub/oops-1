package day5_e;
import java.util.Scanner;
public class BankLoanEMIEstimator {

		 public static double calculateInterest(double principal, double rate, double years) {
		        return (principal * rate * years) / 100;
		    }

		    public static double calculateTotalPayable(double principal, double interest) {
		        return principal + interest;
		    }

		    public static double calculateMonthlyInstallment(double total, int months) {
		        return total / months;
		    }

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter Principal Amount: ");
		        double principal = sc.nextDouble();

		        System.out.print("Enter Annual Interest Rate: ");
		        double rate = sc.nextDouble();

		        System.out.print("Enter Loan Period (Years): ");
		        double years = sc.nextDouble();

		        System.out.print("Enter Number of Months: ");
		        int months = sc.nextInt();

		        double interest = calculateInterest(principal, rate, years);
		        double total = calculateTotalPayable(principal, interest);
		        double emi = calculateMonthlyInstallment(total, months);

		        System.out.println("\nLOAN ESTIMATE");
		        System.out.printf("Simple Interest: Rs. %.2f\n", interest);
		        System.out.printf("Total Payable: Rs. %.2f\n", total);
		        System.out.printf("Monthly Instalment: Rs. %.2f\n", emi);

		        sc.close();
		    }
		}
		