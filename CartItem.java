package day13_m;
import java.util.Scanner;
public class CartItem {

	
		String itemName;
	    double unitPrice;
	    int quantity;

	    // Constructor using this keyword
	    CartItem(String itemName, double unitPrice, int quantity) {
	        this.itemName = itemName;
	        this.unitPrice = unitPrice;
	        this.quantity = quantity;
	    }

	    // Updates quantity and returns current object
	    CartItem updateQuantity(int quantity) {
	        this.quantity = quantity;
	        return this;
	    }

	    // Calculates total amount and returns current object
	    CartItem calculateAmount() {
	        return this;
	    }

	    // Displays item details
	    void displayItem() {
	        System.out.println("\nCART ITEM");
	        System.out.println("Item: " + itemName);
	        System.out.printf("Unit Price: Rs. %.2f\n", unitPrice);
	        System.out.println("Updated Quantity: " + quantity);
	        System.out.printf("Current Total: Rs. %.2f\n",
	                unitPrice * quantity);
	    }


	public static void ShoppingCartItemUpdate() {}

	    public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        System.out.print("Enter Item Name: ");
	        String item = sc.nextLine();

	        System.out.print("Enter Unit Price: ");
	        double price = sc.nextDouble();

	        System.out.print("Enter Initial Quantity: ");
	        int quantity = sc.nextInt();

	        CartItem cart = new CartItem(item, price, quantity);

	        System.out.print("Enter Updated Quantity: ");
	        int newQuantity = sc.nextInt();

	        // Method Chaining
	        cart.updateQuantity(newQuantity)
	            .calculateAmount()
	            .displayItem();

	        sc.close();
	}

}
