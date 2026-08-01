package day11_k;
import java.util.Scanner;
public class Student {

		int rollNo;
	    String name;
	    int marks;
	    int attendance;

	    void readData(int r, String n, int m, int a) {
	        rollNo = r;
	        name = n;
	        marks = m;
	        attendance = a;
	    }

	    void calculateResult() {

	        if (marks >= 40 && attendance >= 75)
	            System.out.println("Result: PASS");
	        else
	            System.out.println("Result: FAIL");
	    }

	    void displayProfile() {

	        System.out.println("Roll Number : " + rollNo);
	        System.out.println("Name        : " + name);
	        System.out.println("Marks       : " + marks);
	        System.out.println("Attendance  : " + attendance + "%");

	        calculateResult();
	        System.out.println("----------------------------");
	    }
	}

	public class StudentAcademicProfile {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Number of Students: ");
	        int n = sc.nextInt();

	        Student[] students = new Student[n];

	        for (int i = 0; i < n; i++) {

	            students[i] = new Student();

	            System.out.println("\nEnter Details of Student " + (i + 1));

	            System.out.print("Roll Number: ");
	            int roll = sc.nextInt();

	            sc.nextLine();

	            System.out.print("Name: ");
	            String name = sc.nextLine();

	            System.out.print("Marks: ");
	            int marks = sc.nextInt();

	            System.out.print("Attendance (%): ");
	            int attendance = sc.nextInt();

	            students[i].readData(roll, name, marks, attendance);
	        }

	        System.out.println("\nSTUDENT PROFILES");
	        System.out.println("============================");

	        for (int i = 0; i < n; i++) {
	            students[i].displayProfile();
	        }

	        sc.close();
	    
	}

}
