package day8_h;
import java.util.Scanner;
public class ReturnTaxAdjustedArray {

		 static double[] addTax(double[] prices, double taxRate) {

		        double[] adjusted = new double[prices.length];

		        for (int i = 0; i < prices.length; i++) {
		            adjusted[i] = prices[i] + (prices[i] * taxRate / 100);
		        }

		        return adjusted;
		    }

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Number of Items: ");
		        int n = sc.nextInt();

		        double[] prices = new double[n];

		        System.out.println("Enter Prices:");

		        for (int i = 0; i < n; i++) {

		            do {
		                System.out.print("Item " + (i + 1) + ": ");
		                prices[i] = sc.nextDouble();

		                if (prices[i] < 0)
		                    System.out.println("Price cannot be negative.");
		            } while (prices[i] < 0);
		        }

		        System.out.print("GST Percentage: ");
		        double gst = sc.nextDouble();

		        double[] adjusted = addTax(prices, gst);

		        System.out.println("\nORIGINAL PRICES:");
		        for (double p : prices)
		            System.out.printf("%.2f ", p);

		        System.out.println("\nGST-ADJUSTED PRICES:");
		        for (double p : adjusted)
		            System.out.printf("%.2f ", p);

		        sc.close();
	}

}
