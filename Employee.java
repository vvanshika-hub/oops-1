package day12_l;
import java.util.Scanner;
public class Employee {
	// TODO Auto-generated method stub

	    int empId;
	    String name;
	    String department;
	    double salary;

	    // Default Constructor
	    Employee() {
	        empId = 0;
	        name = "Not Assigned";
	        department = "Not Assigned";
	        salary = 0.0;
	    }

	    // Parameterized Constructor
	    Employee(int id, String n, String dept, double sal) {
	        empId = id;
	        name = n;
	        department = dept;
	        salary = sal;
	    }

	    // Copy Constructor
	    Employee(Employee e) {
	        empId = e.empId;
	        name = e.name;
	        department = e.department;
	        salary = e.salary;
	    }

	    void display() {
	        System.out.println("\nEMPLOYEE DETAILS");
	        System.out.println("Employee ID : " + empId);
	        System.out.println("Name        : " + name);
	        System.out.println("Department  : " + department);
	        System.out.printf("Salary      : Rs. %.2f\n", salary);
	    }
	}

	public class EmployeeRecord {

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Employee ID: ");
	        int id = sc.nextInt();
	        sc.nextLine();

	        System.out.print("Enter Employee Name: ");
	        String name = sc.nextLine();

	        System.out.print("Enter Department: ");
	        String department = sc.nextLine();

	        System.out.print("Enter Salary: ");
	        double salary = sc.nextDouble();

	        Employee emp1 = new Employee();
	        Employee emp2 = new Employee(id, name, department, salary);
	        Employee emp3 = new Employee(emp2);

	        System.out.println("\nDefault Constructor Object");
	        emp1.display();

	        System.out.println("\nParameterized Constructor Object");
	        emp2.display();

	        System.out.println("\nCopy Constructor Object");
	        emp3.display();

	        sc.close();
	}

}
