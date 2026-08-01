package day9_i;
import java.util.Scanner;
public class HostelElectricityMatrix {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        int[][] units = new int[4][7];
	        int hostelTotal = 0;

	        System.out.println("Enter electricity units for 4 rooms (7 days each):");

	        for (int i = 0; i < 4; i++) {

	            System.out.println("Room " + (i + 1) + ":");

	            for (int j = 0; j < 7; j++) {

	                do {
	                    System.out.print("Day " + (j + 1) + ": ");
	                    units[i][j] = sc.nextInt();

	                    if (units[i][j] < 0)
	                        System.out.println("Units cannot be negative.");
	                } while (units[i][j] < 0);
	            }
	        }

	        System.out.println("\nHOSTEL ELECTRICITY REPORT");

	        for (int i = 0; i < 4; i++) {

	            int roomTotal = 0;

	            for (int j = 0; j < 7; j++) {
	                roomTotal += units[i][j];
	            }

	            hostelTotal += roomTotal;

	            System.out.println("Room " + (i + 1) +
	                    " Weekly Units: " + roomTotal);
	        }

	        System.out.println("Total Hostel Consumption: " +
	                hostelTotal + " units");

	        sc.close();
	}

}
