package day8_h;
import java.util.Scanner;
public class MonthlySalesPerformance {

		static void readSales(double[] sales, Scanner sc) {

	        System.out.println("Enter Monthly Sales:");

	        for (int i = 0; i < sales.length; i++) {

	            do {
	                System.out.print("Month " + (i + 1) + ": ");
	                sales[i] = sc.nextDouble();

	                if (sales[i] < 0)
	                    System.out.println("Sales cannot be negative.");
	            } while (sales[i] < 0);
	        }
	    }

	    static double calculateTotal(double[] sales) {

	        double total = 0;

	        for (double s : sales)
	            total += s;

	        return total;
	    }

	    static double calculateAverage(double[] sales) {
	        return calculateTotal(sales) / sales.length;
	    }

	    static int countTargetMonths(double[] sales, double target) {

	        int count = 0;

	        for (double s : sales)
	            if (s >= target)
	                count++;

	        return count;
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        double[] sales = new double[12];

	        readSales(sales, sc);

	        System.out.print("Enter Target: ");
	        double target = sc.nextDouble();

	        System.out.println("\nSALES PERFORMANCE");
	        System.out.printf("Annual Sales: Rs. %.2f\n", calculateTotal(sales));
	        System.out.printf("Average Monthly Sales: Rs. %.2f\n", calculateAverage(sales));
	        System.out.println("Months Achieving Target: " + countTargetMonths(sales, target));

	        sc.close();
	}

}
