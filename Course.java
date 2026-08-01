package day12_l;
import java.util.Scanner;
public class Course {

	
		int courseId;
	    String courseName;
	    int duration;
	    double fee;

	    // Default Constructor
	    Course() {
	        courseId = 0;
	        courseName = "Not Assigned";
	        duration = 0;
	        fee = 0.0;
	    }

	    // Parameterized Constructor
	    Course(int id, String name, int dur, double f) {
	        courseId = id;
	        courseName = name;
	        duration = dur;
	        fee = f;
	    }

	    // Copy Constructor
	    Course(Course c) {
	        courseId = c.courseId;
	        courseName = c.courseName;
	        duration = c.duration;
	        fee = c.fee;
	    }

	    void displayCourse() {
	        System.out.println("\nCOURSE DETAILS");
	        System.out.println("Course ID   : " + courseId);
	        System.out.println("Course Name : " + courseName);
	        System.out.println("Duration    : " + duration + " Months");
	        System.out.printf("Course Fee  : Rs. %.2f\n", fee);
	    }
	

	public static void CourseEnrollmentRecord() {
		
	}

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Course ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Course Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Duration (Months): ");
	        int duration = sc.nextInt();

	        System.out.print("Enter Course Fee: ");
	        double fee = sc.nextDouble();

	        // Creating objects using different constructors
	        Course course1 = new Course();
	        Course course2 = new Course(id, name, duration, fee);
	        Course course3 = new Course(course2);

	        System.out.println("\n----- Default Constructor -----");
	        course1.displayCourse();

	        System.out.println("\n----- Parameterized Constructor -----");
	        course2.displayCourse();

	        System.out.println("\n----- Copy Constructor -----");
	        course3.displayCourse();

	        sc.close();
	
	    
	}

}
