package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Route;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class RouteTest {
    private Route testRoute;

    @BeforeEach
    public void setupTest() {
        testRoute = new Route(10, 0, "Test Route");
    }

    @Test
    public void routeConstructorTest() {
        assertEquals("Smooth Sailing", testRoute.getName());
        assertTrue(testRoute.getDistance() >= 1000 && testRoute.getDistance() < 1400);
//        assertTrue(testRoute.getFuelStops() >= 4 && testRoute.getFuelStops() < 7);
        assertEquals(0, testRoute.getTerrain());
        String testDescription = String.format("%s is a %,dkm long route that traverses %s terrain.",
                testRoute.getName(), testRoute.getDistance(), testRoute.getTerrainName());
        assertEquals(testDescription, testRoute.getDescription());
    }

    @Test
    public void getSetStatsTest () {
        testRoute.setTerrain(1);
        assertEquals(1, testRoute.getTerrain());
        assertEquals("hilly", testRoute.getTerrainName());
        assertEquals(testRoute.generateDifficulty(), testRoute.getDifficulty());
        testRoute.setFuelStops(10);
        assertEquals(10, testRoute.getFuelStops());
        testRoute.setDistance(1000);
        assertEquals(1000, testRoute.getDistance());
        testRoute.setDescription("Test description");
        assertEquals("Test description", testRoute.getDescription());
        testRoute.setName("TestRoute");
        assertEquals("TestRoute", testRoute.getName());
    }
    @Test
    public void generateDifficultyTest() {
        testRoute.setTerrain(0);
        testRoute.setDistance(400);
        assertEquals("Easy", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(400);
        assertEquals("Easy", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(400);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(400);
        assertEquals("Moderate", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(700);
        assertEquals("Easy", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(700);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(700);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(700);
        assertEquals("Moderate", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(1000);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(1000);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(1000);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(1000);
        assertEquals("Extreme", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(1500);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(1500);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(1500);
        assertEquals("Extreme", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(1500);
        assertEquals("Extreme", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(2000);
        assertEquals("Moderate", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(2000);
        assertEquals("Extreme", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(2000);
        assertEquals("Extreme", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(2000);
        assertEquals("Unknown", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(2500);
        assertEquals("Extreme", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(2500);
        assertEquals("Extreme", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(2500);
        assertEquals("Unknown", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(2500);
        assertEquals("Unknown", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(3000);
        assertEquals("Extreme", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(3000);
        assertEquals("Unknown", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(3000);
        assertEquals("Unknown", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(3000);
        assertEquals("Unknown", testRoute.generateDifficulty());

        testRoute.setTerrain(0);
        testRoute.setDistance(3500);
        assertEquals("Unknown", testRoute.generateDifficulty());
        testRoute.setTerrain(1);
        testRoute.setDistance(3500);
        assertEquals("Unknown", testRoute.generateDifficulty());
        testRoute.setTerrain(2);
        testRoute.setDistance(3500);
        assertEquals("Unknown", testRoute.generateDifficulty());
        testRoute.setTerrain(3);
        testRoute.setDistance(3500);
        assertEquals("Unknown", testRoute.generateDifficulty());
    }
}
