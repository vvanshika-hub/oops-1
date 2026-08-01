package day7_g;
import java.util.Scanner;
public class DailyExpenseTracker {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        double[] expense = new double[7];
        double total = 0;
        int aboveBudget = 0;

        System.out.println("Enter Expenses for 7 Days");

        for (int i = 0; i < 7; i++) {

            while (true) {

                System.out.print("Day " + (i + 1) + ": ");
                expense[i] = sc.nextDouble();

                if (expense[i] >= 0)
                    break;

                System.out.println("Expense cannot be negative.");
            }
        }

        System.out.print("Enter Daily Budget Limit: ");
        double budget = sc.nextDouble();

        for (int i = 0; i < 7; i++) {

            total += expense[i];

            if (expense[i] > budget)
                aboveBudget++;
        }

        double average = total / 7;

        System.out.println("\nEXPENSE REPORT");

        for (int i = 0; i < 7; i++) {
            System.out.println("Day " + (i + 1) + ": Rs. " + expense[i]);
        }

        System.out.printf("Total Spending: Rs. %.2f\n", total);
        System.out.printf("Average Daily Spending: Rs. %.2f\n", average);
        System.out.println("Days Above Budget: " + aboveBudget);

        sc.close();
    }
}
