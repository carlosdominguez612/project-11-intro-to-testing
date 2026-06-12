package week_11;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static input.InputUtils.*;


public class Question_3_Remove_Lowest_Score {

    public static void main(String[] args) {

        // This program asks the user for the scores on a set of quizzes.
        // All scores are integer values.
        // The lowest quiz score is dropped from the user's grade,
        // so once all the quiz scores are entered, create a new
        // list with the lowest score removed. If there are joint lowest scores,
        // remove the first instance of that score from the list.
        // Don't modify the original list of scores.
        // input

        List<Integer> quizScores = new ArrayList<>();  // an empty list for quiz scores
        while (true) {
            int score = intInput("Enter a quiz score: ");
            quizScores.add(score);
            boolean moreScores = yesNoInput("Any more scores? Press Y to add more or N to end: ");
            if (!moreScores) {  // If there are no more scores to add, end the loop
                break;
            }
        }

        List<Integer> quizScoresWithoutLowest = gradesWithoutLowestScore(quizScores);

        if (quizScoresWithoutLowest.isEmpty()) {
            System.out.println("One score was entered. One score was removed. No record of scores.");
        } else {
            System.out.println("Your quiz scores are: " + quizScores);
            System.out.println("Your quiz scores with the lowest score removed are: " + quizScoresWithoutLowest);
        }
    }

    public static List<Integer> gradesWithoutLowestScore(List<Integer> scores) {

        // There's a bug in this method. Do the tests report an error?

        // Identify the lowest score
        int lowestScore = Collections.min(scores);
        System.out.println(lowestScore);
        // Make a copy of the scores list
        List<Integer> scoresCopy = new ArrayList<>(scores);
        // Remove the lowest score value, this removes the first instance if there are joint lowest scores
        scoresCopy.remove(Integer.valueOf(lowestScore));
        // Return the copy, with the lowest score removed

        if (scoresCopy.isEmpty()) {
            return Collections.emptyList();
        } else {
            return scoresCopy;
        }
    }

}
