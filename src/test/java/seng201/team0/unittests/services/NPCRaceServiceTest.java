package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.services.NPCRaceService;

import java.util.Map;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NPCRaceServiceTest {
    private Race testRace;
    private Car testCar;
    private Map<Integer, Integer> testFinishTimes;
    private NPCRaceService testNPCRaceService;
    private CountDownLatch testReadyLaunch;
    private CountDownLatch testStartLaunch;

    @BeforeEach
    public void setupTest() {
        testRace = new Race("Sahara Desert", 14, "/images/desert_road.png");
        testCar = new Car("TestCar1", 250, "Excellent", 1, 585, 3500);
        testNPCRaceService = new NPCRaceService(testRace, testRace.getRoute(0));
    }

    @Test
    public void testNPCRaceServiceConstructor() {

        assertEquals(testRace, testNPCRaceService.getRace());
        assertEquals(testRace.getRoute(0), testNPCRaceService.getRoute());
        testNPCRaceService.setCar(testCar);
        assertEquals(testCar, testNPCRaceService.getCar());
        assertEquals(0, testNPCRaceService.getDistanceProgress());
        assertEquals(1, testNPCRaceService.getFStopNum());
    }
    @Test
    public void testNPCRaceServiceTimeConstructor() {
        CountDownLatch testFinishLatch = new CountDownLatch(testRace.getEntries());
        testNPCRaceService = new NPCRaceService(0, testReadyLaunch, testStartLaunch, testRace, testRace.getRoute(0), testFinishTimes, testFinishLatch);
        assertEquals(testRace, testNPCRaceService.getRace());
        assertEquals(testRace.getRoute(0), testNPCRaceService.getRoute());
        assertEquals(0, testNPCRaceService.getID());
    }

    @Test
    public void testRefuel() {
        testNPCRaceService.setFuelLevel(100);
        testNPCRaceService.setTimePassed(300);
        assertEquals(100, testNPCRaceService.getFuelLevel());
        assertEquals(300, testNPCRaceService.getTimePassed());
        testNPCRaceService.refuel();
        assertEquals(testNPCRaceService.getCar().getFuelEconomy(), testNPCRaceService.getFuelLevel());
        assertEquals(318, testNPCRaceService.getTimePassed());
    }

    @Test
    public void testGetters() {
        assertEquals("Sahara Desert", testRace.getName());
        assertEquals(14, testRace.getDuration());
        assertEquals("/images/desert_road.png", testRace.getImageURL());
        assertTrue(testRace.getPrizeMoney() >= 1500 && testRace.getPrizeMoney() < 2500);
        assertTrue(testRace.getEntries() >= 10 && testRace.getEntries() < 50);
        assertEquals(testRace.getRoutes().getFirst(), testRace.getRoute(0));
        testNPCRaceService.setFuelLevel(100);
        assertEquals(100, testNPCRaceService.getFuelLevel());
        testNPCRaceService.setTimePassed(300);
        assertEquals(300, testNPCRaceService.getTimePassed());
        testNPCRaceService.setCar(testCar);
        assertEquals(testCar, testNPCRaceService.getCar());
        testNPCRaceService.setDistanceProgress(100);
        assertEquals(100, testNPCRaceService.getDistanceProgress());
        testNPCRaceService.setFStopNum(1);
        assertEquals(1, testNPCRaceService.getFStopNum());
        testNPCRaceService.setTrueSpeed(300);
        assertEquals(300, testNPCRaceService.getTrueSpeed());
        testNPCRaceService.setFinishTime(400);
        assertEquals(400, testNPCRaceService.getFinishTime());
    }

}
