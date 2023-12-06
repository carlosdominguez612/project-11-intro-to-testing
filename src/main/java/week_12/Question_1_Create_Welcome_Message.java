package week_12;

import static input.InputUtils.stringInput;

public class Question_1_Create_Welcome_Message {

    public static void main(String[] args) {
        // You don't need to modify the main method.
        String name = stringInput("Enter your name: ");
        String message = createWelcomeMessage(name);
        System.out.println(message);
    }

    public static String createWelcomeMessage(String name) {

        // Create a new welcome message from the name provided.
        // If the name is "Bob" then the message should be "Welcome Bob!"
        // So, add "Welcome " before and "!" after the name.
        // Return the welcome message.

        // If the name is an empty string, return "No name entered"

        // TODO delete the following line and replace with your code
        throw new RuntimeException("Remove this line and finish this method.");

    }

}


