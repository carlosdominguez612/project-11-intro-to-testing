package week_11;

import static input.InputUtils.doubleInput;
import static input.InputUtils.intInput;

public class Question_2_Total_Price {

    public static void main(String[] args) {

        // Ask the user for the price of a product.
        // To make things easier to test, we'll assume prices are integers.
        double price = doubleInput("Enter the price of the product: ");

        // Ask the user for the quantity of that product
        int quantity = intInput("Enter the quantity to purchase: ");

        // Call the calculateTotalPrice method to calculate the total, store the result
        double totalPrice = calculateTotalPrice(price, quantity);

        // display the total price
        System.out.println("The total price is " + totalPrice);
    }

    public static double calculateTotalPrice(double price, int quantity) {
        // The total is the price multiplied by the quantity purchased
        double total = price * quantity;
        return total;

    }
}
