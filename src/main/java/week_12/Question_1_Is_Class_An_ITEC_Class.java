package week_12;

import static input.InputUtils.stringInput;

/**
 
 Write a program that prints suggested tip amounts for a food check in a restaurant.
 
 The user will enter the amount of the check.
 
 The program will print the amount of tip for various percentages.
 
 It will print a table of suggested tip amounts from 10% to 30%, in 5% increments.
 
 For example, if the user has a check of $30, the program will print
 
10% tip $3.00 total $33.00
15% tip $4.50 total $34.50
20% tip $6.00 total $36.00
25% tip $7.50 total $37.50
30% tip $9.00 total $39.00
 
 Format the numbers to 2 decimal places.
 
 Your program's output should look exactly as shown above.
 
*/

public class Question_1_Is_Class_An_ITEC_Class {

    public static void main(String[] args) {
    
        // You don't need to modify the main method.
        String classIdentifier = stringInput("Enter the class code: ");
        boolean classIsItecClass = isITECClass(classIdentifier);
        if (classIsItecClass) {
            System.out.println(classIdentifier + " is an ITEC class");
        } else {
            System.out.println(classIdentifier + " is NOT an ITEC class");
        }
    }


    public static boolean isITECClass(String classIdentifier) {

        // TODO check if the classIdentifier starts with "ITEC"
        // Return true if so, false otherwise

        throw new RuntimeException("Remove this line and finish this method."); // TODO replace this with your code
        
    }

}
