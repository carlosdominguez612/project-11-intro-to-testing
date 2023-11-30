package week_12;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static input.InputUtils.intInput;
import static input.InputUtils.yesNoInput;

/**
 *
 Write a program that prints a list of numbers, for example all the numbers between 1 and 10.
 
 Your loop should be in the printNumbers method. Use the method's `from` and `to`
 parameters in your code.
 
 Your method should work for any to and from numbers, not just 1 and 10.
 Make sure you use the method's parameters.
 
 */
public class Question_2_Remove_Lowest_Grade {

    public static void main(String[] args) {

        List<Integer> quizScores = new ArrayList<>();
        while (true) {
            int score = intInput("Enter a quiz score: ");
            quizScores.add(score);
            boolean moreScores = yesNoInput("Any more scores? Press Y to add more or N to end: ");
            if (!moreScores) {
                break;
            }
        }

        List<Integer> quizScoresWithoutLowest = gradesWithoutLowestScore(quizScores);

        System.out.println("Your quiz scores are: "+ quizScores);
        System.out.println("Your quiz scores with the lowest removed are: " + quizScoresWithoutLowest);

    }

    public static List<Integer> gradesWithoutLowestScore(List<Integer> scores) {

        // There's a bug in this method.

        // Identify the lowest score
        int lowestScore = Collections.min(scores);
        // Make a copy of the scores list
        List<Integer> scoresCopy = new ArrayList<>(scores);
        // Remove the lowest score value, this removes the first instance if there are joint lowest scores
        scoresCopy.remove(lowestScore);
        // Return the copy, with the lowest score removed
        return scoresCopy;
    }

}
