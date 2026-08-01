package day9_i;
import java.util.Scanner;
public class QuizResponseEvaluation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 Scanner sc = new Scanner(System.in);

	        char[] answerKey = {'A','B','C','D','A','B','C','D','A','B'};
	        char[] response = new char[10];

	        int correct = 0;
	        int incorrect = 0;
	        int unattempted = 0;

	        System.out.println("Enter Student Responses (A/B/C/D/X):");

	        for (int i = 0; i < 10; i++) {

	            while (true) {

	                System.out.print("Question " + (i + 1) + ": ");
	                response[i] = Character.toUpperCase(sc.next().charAt(0));

	                if (response[i] == 'A' || response[i] == 'B' ||
	                    response[i] == 'C' || response[i] == 'D' ||
	                    response[i] == 'X')
	                    break;

	                System.out.println("Invalid Input! Enter A, B, C, D or X.");
	            }
	        }

	        for (int i = 0; i < 10; i++) {

	            if (response[i] == 'X')
	                unattempted++;
	            else if (response[i] == answerKey[i])
	                correct++;
	            else
	                incorrect++;
	        }

	        int score = (correct * 4) - incorrect;

	        System.out.println("\nQUIZ RESULT");
	        System.out.println("Correct Answers: " + correct);
	        System.out.println("Incorrect Answers: " + incorrect);
	        System.out.println("Unattempted: " + unattempted);
	        System.out.println("Score: " + score);
	        sc.close();
	}

}
