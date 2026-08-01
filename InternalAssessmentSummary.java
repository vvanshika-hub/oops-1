package day9_i;
import java.util.Scanner;
public class InternalAssessmentSummary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int[][] marks = new int[5][3];

        System.out.println("Enter marks for 5 students (3 assessments each):");

        for (int i = 0; i < 5; i++) {
            System.out.println("Student " + (i + 1) + ":");

            for (int j = 0; j < 3; j++) {

                do {
                    System.out.print("Assessment " + (j + 1) + ": ");
                    marks[i][j] = sc.nextInt();

                    if (marks[i][j] < 0 || marks[i][j] > 100)
                        System.out.println("Invalid marks! Enter between 0 and 100.");
                } while (marks[i][j] < 0 || marks[i][j] > 100);
            }
        }

        System.out.println("\nINTERNAL ASSESSMENT SUMMARY");

        for (int i = 0; i < 5; i++) {

            int total = 0;

            for (int j = 0; j < 3; j++) {
                total += marks[i][j];
            }

            double average = total / 3.0;

            System.out.printf("Student %d: Total %d, Average %.2f%n",
                    (i + 1), total, average);
        }

        sc.close();
    }
}
