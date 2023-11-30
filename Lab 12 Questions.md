# Lab 12 

### Question 1, Is This Class an ITEC Class?

In Question_1_Is_Class_An_ITEC_Class.java, complete the `isITECClass` method. 

This method should check if a String class identifier starts with "ITEC" and return true if it does.
Otherwise, return false.

In Question_1_Question_1_Is_Class_An_ITEC_Class_Test.java, review the structure of the existing test.

Create a new test that checks if the method is called with class identifier that doesn't start with "ITEC", it returns false.

### Question 2, Removing The Lowest Quiz Score

Imagine a class removes the lowest quiz score from grade calculations. 

This program has a method gradesWithoutLowestScore which takes a List as an argument. 

If the list is [3, 5, 1, 10, 9], this method should create and return a new list [3, 5, 10, 9] without the lowest value, 1. 
The original list should not be changed. The order of the elements in the list should not be changed. 

If there joint-lowest scores, remove the first value. If the list is [3, 5, 3, 10, 9] then create and return a new list [5, 3, 10, 9] where the first 3 has been removed.   

The method in the program has a bug in it. Can you run and test the program - it might crash, or it might remove the wrong item. 

Write some tests that should pass when the method is working correctly. 

Can you fix the bug in the method? Hint: there are two remove methods https://stackoverflow.com/questions/60801106/removing-integer-from-linkedlist-using-removeobject 




