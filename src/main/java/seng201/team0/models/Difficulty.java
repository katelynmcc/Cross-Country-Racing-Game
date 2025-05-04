package seng201.team0.models;

public class Difficulty {
    private static String difficulty = "null";

    public static String getDifficulty() {
        return difficulty;
    }
    public static void setDifficulty(int selectedDifficultyIndex) {
        if (selectedDifficultyIndex == 0) {
            difficulty = "Easy";
        } else if (selectedDifficultyIndex == 1) {
            difficulty = "Normal";
        } else if (selectedDifficultyIndex == 2) {
            difficulty = "Hard";
        }

    }
}
