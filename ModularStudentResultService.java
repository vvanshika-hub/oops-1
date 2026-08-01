package day5_e;
import java.util.Scanner;
public class ModularStudentResultService {

	 public static int calculateTotal(int m1, int m2, int m3, int m4, int m5) {
	        return m1 + m2 + m3 + m4 + m5;
	    }

	    public static double calculatePercentage(int total, int maxMarks) {
	        return (double) total * 100 / maxMarks;
	    }

	    public static boolean isPassed(double percentage) {
	        return percentage >= 40;
	    }

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Marks of Subject 1: ");
	        int m1 = sc.nextInt();

	        System.out.print("Enter Marks of Subject 2: ");
	        int m2 = sc.nextInt();

	        System.out.print("Enter Marks of Subject 3: ");
	        int m3 = sc.nextInt();

	        System.out.print("Enter Marks of Subject 4: ");
	        int m4 = sc.nextInt();

	        System.out.print("Enter Marks of Subject 5: ");
	        int m5 = sc.nextInt();

	        int total = calculateTotal(m1, m2, m3, m4, m5);
	        double percentage = calculatePercentage(total, 500);
	        boolean pass = isPassed(percentage);

	        System.out.println("\nSTUDENT RESULT");
	        System.out.println("Total: " + total);
	        System.out.printf("Percentage: %.2f%%\n", percentage);

	        if (pass)
	            System.out.println("Status: PASS");
	        else
	            System.out.println("Status: FAIL");

	        sc.close();
	    }
	}
	