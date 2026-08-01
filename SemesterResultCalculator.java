package day2_b;
import java.util.Scanner;
public class SemesterResultCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter marks of Subject 1: ");
        double subject1 = sc.nextDouble();

        System.out.print("Enter marks of Subject 2: ");
        double subject2 = sc.nextDouble();

        System.out.print("Enter marks of Subject 3: ");
        double subject3 = sc.nextDouble();

        System.out.print("Enter marks of Subject 4: ");
        double subject4 = sc.nextDouble();

        System.out.print("Enter marks of Subject 5: ");
        double subject5 = sc.nextDouble();

        double total = subject1 + subject2 + subject3 + subject4 + subject5;
        double percentage = total / 5;

        System.out.println("\nSEMESTER RESULT");
        System.out.printf("Total Marks: %.2f\n", total);
        System.out.printf("Percentage: %.2f%%\n", percentage);

        sc.close();
	}

}
