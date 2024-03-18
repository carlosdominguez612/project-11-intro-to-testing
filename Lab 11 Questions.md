# Lab 11 - Writing your own unit tests 

### Question 1, Welcome Message

In Question_1_Create_Welcome_Message.java, complete the `createWelcomeMessage` method. 

This method should create and return a message welcoming a user. 

If the method is called with an empty String, return "No name entered"

In Question_1_Create_Welcome_Message_Test.java, review the structure of the existing test.

Create a new test method to check that the method returns the correct value when called with an empty String. 


### Question 2, Total Price 

Review the code in Question_2_Total_Price.

In Question_2_Total_PriceTest, finish the test that checks the `calculateTotalPrice` method. 


### Optional Question 3, Removing The Lowest Quiz Score

Imagine a class removes the lowest quiz score from grade calculations. 

This program has a method gradesWithoutLowestScore which takes a List as an argument. 

If the list is [3, 5, 1, 10, 9], this method should create and return a new list [3, 5, 10, 9] without the lowest value, 1. 
The original list should not be changed. The order of the elements in the list should not be changed. 

If there joint-lowest scores, remove the first value. If the list is [3, 5, 3, 10, 9] then create and return a new list [5, 3, 10, 9] where the first 3 has been removed.   

The method in the program has a bug in it. Can you run and test the program - it might crash, or it might remove the wrong item. 

Write some tests that should pass when the method is working correctly. 

Can you fix the bug in the method? Hint: there are two remove methods https://stackoverflow.com/questions/60801106/removing-integer-from-linkedlist-using-removeobject 




