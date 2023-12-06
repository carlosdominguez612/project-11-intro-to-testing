package week_12;

import static input.InputUtils.doubleInput;
import static input.InputUtils.intInput;

public class Question_2_Total_Price {

    public static void main(String[] args) {

        // Ask the user for the price of a product.
        // To make things easier to test, we'll assume prices are integers.
        int price = intInput("Enter the price of the product: ");

        // Ask the user for the quantity of that product
        int quantity = intInput("Enter the quantity to purchase: ");

        // Call the calculateTotalPrice method to calculate the total, store the result
        int totalPrice = calculateTotalPrice(price, quantity);

        // display the total price
        System.out.println("The total price is " + totalPrice);
    }

    public static int calculateTotalPrice(int price, int quantity) {
        // The total is the price multiplied by the quantity purchased
        int total = price * quantity;
        return total;

        // TODO write a test for this method.
    }
}
