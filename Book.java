package day12_l;
import java.util.Scanner;
public class Book {

	
		 int bookId;
		    String title;
		    String author;
		    boolean isIssued;

		    // Method to assign values
		    void readData(int id, String t, String a) {
		        bookId = id;
		        title = t;
		        author = a;
		        isIssued = false; // Initially available
		    }

		    // Issue Book
		    void issueBook() {

		        if (isIssued) {
		            System.out.println("Book is already issued.");
		        } else {
		            isIssued = true;
		            System.out.println("Book issued successfully.");
		        }
		    }

		    // Return Book
		    void returnBook() {

		        if (!isIssued) {
		            System.out.println("Book is already available.");
		        } else {
		            isIssued = false;
		            System.out.println("Book returned successfully.");
		        }
		    }

		    // Display Book Status
		    void displayBook() {

		        System.out.println("\nBOOK DETAILS");
		        System.out.println("Book ID : " + bookId);
		        System.out.println("Title   : " + title);
		        System.out.println("Author  : " + author);

		        if (isIssued)
		            System.out.println("Book Status: Issued");
		        else
		            System.out.println("Book Status: Available");
		    }
		}

		public class LibraryBookStatus {

		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        Book book = new Book();

		        System.out.print("Enter Book ID: ");
		        int id = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Book Title: ");
		        String title = sc.nextLine();

		        System.out.print("Enter Author Name: ");
		        String author = sc.nextLine();

		        book.readData(id, title, author);

		        int choice;

		        do {
		            System.out.println("\n===== LIBRARY MENU =====");
		            System.out.println("1. Issue Book");
		            System.out.println("2. Return Book");
		            System.out.println("3. Display Book");
		            System.out.println("4. Exit");
		            System.out.print("Enter Choice: ");
		            choice = sc.nextInt();

		            switch (choice) {

		                case 1:
		                    book.issueBook();
		                    break;

		                case 2:
		                    book.returnBook();
		                    break;

		                case 3:
		                    book.displayBook();
		                    break;

		                case 4:
		                    System.out.println("Thank You!");
		                    break;

		                default:
		                    System.out.println("Invalid Choice!");
		            }

		        } while (choice != 4);

		        sc.close();
	}

}
