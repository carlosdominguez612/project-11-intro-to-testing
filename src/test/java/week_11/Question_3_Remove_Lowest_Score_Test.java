package week_11;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

import java.util.Collections;
import java.util.List;

import static week_11.Question_3_Remove_Lowest_Score.gradesWithoutLowestScore;

public class Question_3_Remove_Lowest_Score_Test {

    // TODO write some more tests to check the behavior of gradesWithoutLowestScore

    // For example, does it remove the lowest score?
    // What if there are two equal lowest scores?
    // What if the list is empty?
    // What if the list only has one score?
    // Is there anything else we should test?

    // Remember the method should remove the lowest value,
    // AND not re-order the list items
    // AND not modify the original ist.

    @Test
    public void removeLowestScore() {

        // Arrange - create an example list
        List<Integer> scores = List.of(5, 9, 4, 5);

        // Action - call method
        List<Integer> listWithoutLowest = gradesWithoutLowestScore(scores);

        // Assert - check results

        // Verify the list returned does not contain 4
        List<Integer> expectedListWithoutLowest = List.of(5, 9, 5);
        assertEquals(expectedListWithoutLowest, listWithoutLowest);

        // Verify the original list is not modified
        List<Integer> originalScores = List.of(5, 9, 4, 5);
        assertEquals(originalScores, scores);

    }

    @Test
    public void emptyList() {
        // Arrange - create an example list
        List<Integer> scores = List.of(20);

        // Action - call method
        List<Integer> listWithoutLowest = gradesWithoutLowestScore(scores);

        // Assert - check results
        List<Integer> expectedListWithoutLowest = Collections.emptyList();
        assertEquals(expectedListWithoutLowest, listWithoutLowest);

        // Verify the original list is not modified
        List<Integer> originalScores = List.of(20);
        assertEquals(originalScores, scores);
    }

}