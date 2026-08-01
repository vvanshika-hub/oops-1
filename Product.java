package day13_m;
import java.util.Scanner;
public class Product {

		 int productId;
		    String name;
		    double price;
		    int quantity;

		    // Parameterized Constructor using 'this' keyword
		    Product(int productId, String name, double price, int quantity) {
		        this.productId = productId;
		        this.name = name;
		        this.price = price;
		        this.quantity = quantity;
		    }

		    double calculateTotalValue() {
		        return price * quantity;
		    }

		    void displayProduct() {
		        System.out.println("\nPRODUCT BILL");
		        System.out.println("Product: " + productId + " - " + name);
		        System.out.printf("Price: Rs. %.2f\n", price);
		        System.out.println("Quantity: " + quantity);
		        System.out.printf("Total Value: Rs. %.2f\n", calculateTotalValue());
		    }
		

		public  static void ProductBilling() {
		}
 
		    public static void main(String[] args) {

		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter Product ID: ");
		        int id = sc.nextInt();
		        sc.nextLine();

		        System.out.print("Enter Product Name: ");
		        String name = sc.nextLine();

		        System.out.print("Enter Price: ");
		        double price = sc.nextDouble();

		        System.out.print("Enter Quantity: ");
		        int quantity = sc.nextInt();

		        Product p = new Product(id, name, price, quantity);

		        p.displayProduct();

		        sc.close();
	}

}
