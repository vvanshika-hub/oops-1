package day14_n;
import java.util.Scanner;
public class Trainee {

	
		int traineeId;
	    String traineeName;
	    double courseFee;
	    int attendanceDays;
	    int totalDays;

	    // Constructor
	    Trainee(int traineeId, String traineeName, double courseFee,
	            int attendanceDays, int totalDays) {

	        this.traineeId = traineeId;
	        this.traineeName = traineeName;
	        this.courseFee = courseFee;
	        this.attendanceDays = attendanceDays;
	        this.totalDays = totalDays;
	    }

	    // Calculate Attendance Percentage
	    double getAttendancePercentage() {
	        return (attendanceDays * 100.0) / totalDays;
	    }

	    // Check Eligibility
	    String getEligibility() {
	        if (getAttendancePercentage() >= 75)
	            return "Eligible";
	        else
	            return "Not Eligible";
	    }

	    // Display Trainee Details
	    void displayDetails() {

	        System.out.println("\n===== TRAINEE REPORT =====");
	        System.out.println("Trainee ID       : " + traineeId);
	        System.out.println("Name             : " + traineeName);
	        System.out.printf("Course Fee       : Rs. %.2f%n", courseFee);
	        System.out.println("Attendance Days  : " + attendanceDays);
	        System.out.println("Total Days       : " + totalDays);
	        System.out.printf("Attendance       : %.2f%%%n",
	                getAttendancePercentage());
	        System.out.println("Certificate      : " + getEligibility());
	    }
	

	public static void TrainingCentreFeeAttendanceSystem(){}

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Number of Trainees: ");
	        int n = sc.nextInt();
	        sc.nextLine();

	        Trainee[] trainees = new Trainee[n];

	        double totalFee = 0;

	        for (int i = 0; i < n; i++) {

	            System.out.println("\nEnter Details of Trainee " + (i + 1));

	            System.out.print("Trainee ID: ");
	            int id = sc.nextInt();
	            sc.nextLine();

	            System.out.print("Name: ");
	            String name = sc.nextLine();

	            System.out.print("Course Fee: ");
	            double fee = sc.nextDouble();

	            System.out.print("Attendance Days: ");
	            int attended = sc.nextInt();

	            System.out.print("Total Training Days: ");
	            int total = sc.nextInt();

	            trainees[i] = new Trainee(id, name, fee, attended, total);

	            totalFee += fee;
	        }

	        System.out.println("\n========== TRAINING REPORT ==========");

	        for (Trainee t : trainees) {
	            t.displayDetails();
	        }

	        System.out.printf("%nTotal Fee Collected: Rs. %.2f%n", totalFee);

	        sc.close();
	}

}
