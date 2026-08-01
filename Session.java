package day13_m;
import java.util.Scanner;
public class Session {

	
		 String topic;
		    int duration;
		    String trainer;
		    String room;

		    // Main Constructor
		    Session(String topic, int duration, String trainer, String room) {
		        this.topic = topic;
		        this.duration = duration;
		        this.trainer = trainer;
		        this.room = room;
		    }

		    // Constructor with Topic only
		    Session(String topic) {
		        this(topic, 2, "Not Assigned", "Lab 1");
		    }

		    // Constructor with Topic and Duration
		    Session(String topic, int duration) {
		        this(topic, duration, "Not Assigned", "Lab 1");
		    }

		    void displaySession() {
		        System.out.println("\nSESSION DETAILS");
		        System.out.println("Topic: " + topic);
		        System.out.println("Duration: " + duration + " Hours");
		        System.out.println("Trainer: " + trainer);
		        System.out.println("Room: " + room);
		    
		}

		public static void TrainerSessionPlanner() {}
		

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter Topic: ");
		        String topic = sc.nextLine();

		        System.out.print("Enter Duration (Hours): ");
		        int duration = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Trainer Name: ");
		        String trainer = sc.nextLine();

		        System.out.print("Enter Room: ");
		        String room = sc.nextLine();

		        // Objects using constructor chaining
		        Session s1 = new Session(topic);
		        Session s2 = new Session(topic, duration);
		        Session s3 = new Session(topic, duration, trainer, room);

		        System.out.println("\n===== SESSION CREATED USING TOPIC ONLY =====");
		        s1.displaySession();

		        System.out.println("\n===== SESSION CREATED USING TOPIC & DURATION =====");
		        s2.displaySession();

		        System.out.println("\n===== SESSION CREATED USING ALL DETAILS =====");
		        s3.displaySession();

		        sc.close();
	}

}
