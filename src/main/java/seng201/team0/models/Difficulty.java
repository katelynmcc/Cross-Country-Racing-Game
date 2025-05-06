package seng201.team0.models;

public class Difficulty {
    private static int difficulty;

    public static int getDifficulty() {
        return difficulty;
    }
    public static void setDifficulty(int selectedDifficultyIndex) {
        difficulty = selectedDifficultyIndex;
    }
}
