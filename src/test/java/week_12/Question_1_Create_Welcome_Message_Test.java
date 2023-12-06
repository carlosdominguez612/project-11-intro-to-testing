package week_12;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static week_12.Question_1_Create_Welcome_Message.createWelcomeMessage;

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

    // TODO create a new test to check that createWelcomeMessage
    //  returns the string "No name entered" when it is called with an empty String
    
}