package day3_c;
import java.util.Scanner;
public class TrainingFeedbackSummary {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        // Input
	        System.out.print("Enter Content Rating (1-5): ");
	        int content = sc.nextInt();

	        System.out.print("Enter Explanation Rating (1-5): ");
	        int explanation = sc.nextInt();

	        System.out.print("Enter Practical Rating (1-5): ");
	        int practical = sc.nextInt();

	        // Validation
	        if (content < 1 || content > 5 ||
	            explanation < 1 || explanation > 5 ||
	            practical < 1 || practical > 5) {

	            System.out.println("Invalid Rating! Please enter values between 1 and 5.");
	        } else {

	            // Processing
	            int total = content + explanation + practical;
	            double average = total / 3.0;

	            // Output
	            System.out.println("\nTRAINING FEEDBACK");
	            System.out.println("------------------------------");
	            System.out.println("Content: " + content + "/5");
	            System.out.println("Explanation: " + explanation + "/5");
	            System.out.println("Practical Work: " + practical + "/5");
	            System.out.printf("Average Rating: %.2f/5\n", average);
	        }

	        sc.close();
	}

}
