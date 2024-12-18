package week_11;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static week_11.Question_1_Create_Welcome_Message.createWelcomeMessage;

public class Question_1_Create_Welcome_Message_Test {

    @Test   // Test methods are annotated with @Test
    public void testCreateWelcomeMessage() {

        // Arrange: create data the test might need, do any other setup
        String exampleName = "Bob";  // an example name

        // Action: call the method to test, save result
        String welcomeMessage = createWelcomeMessage(exampleName);

        // Assert: is the result correct?
        // Expect the result to be "Welcome Bob!"
        String expectedWelcomeMessage = "Welcome Bob!";

        // First argument = expected value, second argument = actual value
        assertEquals(expectedWelcomeMessage, welcomeMessage);
    }

    //  returns the string "No name entered" when it is called with an empty String
    @Test
    public void testNoNameMessage() {
        //Arrange
        String emptyString = "";

        // Action
        String message = createWelcomeMessage(emptyString);

        //Assert
        String expectedMessage = "No name entered";
        assertEquals(expectedMessage, message);
    }
    
}