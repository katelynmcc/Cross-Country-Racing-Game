package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Difficulty;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class DifficultyTest {

    @BeforeEach
    public void setUp() {
    }

    @Test
    public void testDifficulty() {
        Difficulty.setDifficulty(0);
        assertEquals(0, Difficulty.getDifficulty());
}
}
