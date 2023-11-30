package week_12;

import static input.InputUtils.stringInput;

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
