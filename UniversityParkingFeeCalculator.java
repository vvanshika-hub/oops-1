package day4_d;
import java.util.Scanner;
public class UniversityParkingFeeCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int vehicleType, hours, fee = 0;
        String vehicle = "";

        System.out.println("Vehicle Types:");
        System.out.println("1. Two-Wheeler");
        System.out.println("2. Car");

        System.out.print("Enter Vehicle Type: ");
        vehicleType = sc.nextInt();

        System.out.print("Enter Parking Hours: ");
        hours = sc.nextInt();

        if (hours < 1 || hours > 12) {
            System.out.println("Invalid parking hours!");
        } else {

            switch (vehicleType) {

                case 1:
                    vehicle = "Two-Wheeler";
                    if (hours == 1)
                        fee = 10;
                    else
                        fee = 10 + (hours - 1) * 5;
                    break;

                case 2:
                    vehicle = "Car";
                    if (hours == 1)
                        fee = 20;
                    else
                        fee = 20 + (hours - 1) * 10;
                    break;

                default:
                    System.out.println("Invalid Vehicle Type");
                    return;
            }

            System.out.println("\nPARKING FEE");
            System.out.println("Vehicle: " + vehicle);
            System.out.println("Hours: " + hours);
            System.out.println("Fee: Rs. " + fee);
        }

        sc.close();
	}

}
