package day7_g;
import java.util.Scanner;
public class FiveSubjectMarksDashboard {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        int[] marks = new int[5];
        int total = 0;
        int pass = 0;
        int fail = 0;

        System.out.println("Enter Marks of 5 Subjects");

        for (int i = 0; i < 5; i++) {

            while (true) {

                System.out.print("Subject " + (i + 1) + ": ");
                marks[i] = sc.nextInt();

                if (marks[i] >= 0 && marks[i] <= 100)
                    break;

                System.out.println("Invalid Marks! Enter between 0 and 100.");
            }

            total += marks[i];

            if (marks[i] >= 40)
                pass++;
            else
                fail++;
        }

        double average = total / 5.0;

        System.out.println("\nMARKS DASHBOARD");

        System.out.print("Marks: ");
        for (int i = 0; i < 5; i++) {
            System.out.print(marks[i] + " ");
        }

        System.out.println("\nTotal: " + total);
        System.out.printf("Average: %.2f\n", average);
        System.out.println("Passed Subjects: " + pass);
        System.out.println("Failed Subjects: " + fail);

        sc.close();
    }
}
