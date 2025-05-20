package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Race;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RaceTest {
    private Race testRace;

    @BeforeEach
    public void setupTest() {
        testRace = new Race("Sahara Desert", 14, "/images/desert_road.png");
    }

    @Test
    public void testRace() {
        assertEquals("Sahara Desert", testRace.getName());
        assertEquals(14, testRace.getDuration());
        assertEquals("/images/desert_road.png", testRace.getImageURL());
        assertTrue(testRace.getPrizeMoney() >= 1500 && testRace.getPrizeMoney() < 2500);
        assertTrue(testRace.getEntries() >= 10 && testRace.getEntries() < 50);
        assertEquals(testRace.getRoutes().getFirst(), testRace.getRoute(0));
    }
}
