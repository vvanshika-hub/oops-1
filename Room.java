package day11_k;
import java.util.Scanner;
public class Room {

		int roomNumber;
	    String roomType;
	    double dailyRate;
	    boolean available;

	    // Parameterized Constructor
	    Room(int roomNumber, String roomType, double dailyRate, boolean available) {
	        this.roomNumber = roomNumber;
	        this.roomType = roomType;
	        this.dailyRate = dailyRate;
	        this.available = available;
	    }

	    void bookRoom(int days) {

	        if (available) {

	            double amount = dailyRate * days;
	            available = false;

	            System.out.println("\nBOOKING DETAILS");
	            System.out.println("Room: " + roomNumber + " - " + roomType);
	            System.out.println("Days: " + days);
	            System.out.printf("Total Amount: Rs. %.2f\n", amount);
	            System.out.println("Status: Booked");

	        } else {

	            System.out.println("\nRoom " + roomNumber + " is not available.");
	        }
	    }
	}

	public class HotelRoomBookingObject {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Room Number: ");
	        int roomNo = sc.nextInt();

	        sc.nextLine();

	        System.out.print("Enter Room Type: ");
	        String roomType = sc.nextLine();

	        System.out.print("Enter Daily Rate: ");
	        double dailyRate = sc.nextDouble();

	        System.out.print("Is Room Available (true/false): ");
	        boolean available = sc.nextBoolean();

	        System.out.print("Enter Stay Days: ");
	        int days = sc.nextInt();

	        Room room = new Room(roomNo, roomType, dailyRate, available);

	        room.bookRoom(days);

	        sc.close();
	    
	}

}
