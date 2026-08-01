package day8_h;
import java.util.Scanner;
public class ClassAttendanceAnalysis {

		static void readAttendance(double[] values, Scanner sc) {
	        System.out.println("Enter Attendance Percentages:");

	        for (int i = 0; i < values.length; i++) {
	            do {
	                System.out.print("Student " + (i + 1) + ": ");
	                values[i] = sc.nextDouble();

	                if (values[i] < 0 || values[i] > 100)
	                    System.out.println("Invalid! Enter attendance between 0 and 100.");
	            } while (values[i] < 0 || values[i] > 100);
	        }
	    }

	    static double calculateAverage(double[] values) {
	        double sum = 0;

	        for (double value : values)
	            sum += value;

	        return sum / values.length;
	    }

	    static int countShortage(double[] values, double limit) {
	        int count = 0;

	        for (double value : values)
	            if (value < limit)
	                count++;

	        return count;
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Number of Students: ");
	        int n = sc.nextInt();

	        double[] attendance = new double[n];

	        readAttendance(attendance, sc);

	        double average = calculateAverage(attendance);
	        int shortage = countShortage(attendance, 75);

	        System.out.println("\nCLASS ATTENDANCE");
	        System.out.printf("Class Average: %.2f%%\n", average);
	        System.out.println("Students Below 75%: " + shortage);

	        sc.close();

	}

}
