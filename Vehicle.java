package day14_n;
import java.util.Scanner;
public class Vehicle {

		String vehicleNumber;
	    String ownerName;
	    int parkingHours;

	    // Constructor
	    Vehicle(String vehicleNumber, String ownerName, int parkingHours) {
	        this.vehicleNumber = vehicleNumber;
	        this.ownerName = ownerName;
	        this.parkingHours = parkingHours;
	    }

	    // Calculate parking fee
	    double calculateFee() {
	        return parkingHours * 20.0;
	    }

	    // Display ticket details
	    void displayTicket() {
	        System.out.println("\n===== PARKING TICKET =====");
	        System.out.println("Vehicle Number : " + vehicleNumber);
	        System.out.println("Owner Name     : " + ownerName);
	        System.out.println("Parking Hours  : " + parkingHours);
	        System.out.printf("Parking Fee    : Rs. %.2f%n", calculateFee());
	    }
	

	public static void UniversityParkingTicketSystem() {}

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Number of Vehicles: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        Vehicle[] vehicles = new Vehicle[n];

	        for (int i = 0; i < n; i++) {

	            System.out.println("\nEnter Details of Vehicle " + (i + 1));

	            System.out.print("Vehicle Number: ");
	            String vehicleNo = sc.nextLine();

	            System.out.print("Owner Name: ");
	            String owner = sc.nextLine();

	            System.out.print("Parking Hours: ");
	            int hours = sc.nextInt();
	            sc.nextLine();

	            vehicles[i] = new Vehicle(vehicleNo, owner, hours);
	        }

	        System.out.println("\n===== PARKING REPORT =====");

	        double totalCollection = 0;

	        for (Vehicle v : vehicles) {
	            v.displayTicket();
	            totalCollection += v.calculateFee();
	        }

	        System.out.printf("%nTotal Parking Collection: Rs. %.2f%n", totalCollection);

	        sc.close();
	    }
	}
	