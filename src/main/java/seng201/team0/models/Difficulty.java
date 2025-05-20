package seng201.team0.models;
/**
 * gets and sets the difficulty. 0 = Easy, 1 = Normal, 2 = Hard
 *
 * @author Katelyn
 */
public class Difficulty {
    /** stores the difficulty */
    private static int difficulty;
    /** gets the difficulty
     * @return difficulty
     */
    public static int getDifficulty() {
        return difficulty;
    }
    /** sets the difficulty
     * @param selectedDifficultyIndex is the index of the difficulty: 0, 1, 2*/
    public static void setDifficulty(int selectedDifficultyIndex) {
        difficulty = selectedDifficultyIndex;
    }
}
