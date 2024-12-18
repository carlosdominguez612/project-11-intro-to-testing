package week_11;

import org.junit.Test;

import static org.junit.Assert.assertEquals;
import static week_11.Question_2_Total_Price.calculateTotalPrice;

public class Question_2_Total_PriceTest {

    @Test
    public void testCalculateTotalPrice() {

        // TODO Arrange - create two variables, one with an example price
        //  and one with an example quantity
        double examplePrice = 5.6;
        int exampleQuantity = 3;

        // TODO Action - call the calculateTotalPrice with the example data
        //  and store the result
        double result = calculateTotalPrice(examplePrice, exampleQuantity);

        // TODO Assert - calculate the expected total price with a calculator
        //  use assertEquals to check that the expected total is the same
        //  as the result received from calling the method
        double expectedResult = 16.8;
        assertEquals(expectedResult, result, 0.001);

        // Real apps which handle money might use BigDecimal to store values precisely

    }
}