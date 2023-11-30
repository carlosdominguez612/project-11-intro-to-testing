package week_12;

import org.junit.Test;

import static org.junit.Assert.assertTrue;
import static week_12.Question_1_Is_Class_An_ITEC_Class.isITECClass;

public class Question_1_Question_1_Is_Class_An_ITEC_Class_Test {

    @Test
    public void testIdentifyIfITECClassIsITECClass() {

        // Arrange: set up test data
        String exampleClass = "ITEC 1150";  // an example ITEC class

        // Action: call the method to test, save result
        boolean result = isITECClass(exampleClass);

        // Assert: is the result correct?
        // Expect the result to be true
        assertTrue(result);

    }

    // TODO write another test method, but this one should check that the isITECClass method,
    //  when called with an example class that isn't an ITEC class, returns false.
    
}