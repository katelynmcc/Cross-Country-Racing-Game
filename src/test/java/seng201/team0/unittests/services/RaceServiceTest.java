package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.RaceListener;
import seng201.team0.services.RaceService;
import seng201.team0.services.ShopService;
import javafx.application.Platform;

import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

import static org.junit.jupiter.api.Assertions.*;

public class RaceServiceTest {
    private RaceService testRaceService;
    private Race testRace;
    private Car testCar;
    private Map<Integer, Integer> testFinishTimes;
    private CountDownLatch testReadyLaunch;
    private CountDownLatch testStartLaunch;


    @BeforeEach
    public void setUpTest() {
        testRace = new Race("Sahara Desert", 14, "/images/desert_road.png");
        testCar = new Car("TestCar1", 250, "Excellent", 1, 585, 3500);
        testRaceService = new RaceService(testRace, testRace.getRoute(0), testCar);
        testRaceService.setTest(true);
    }
    @Test
    public void testRefuel() {
        ShopService.setMoney(500);
        testRaceService.refuel();
        assertEquals(450, ShopService.getMoney());
        assertEquals(testCar.getFuelEconomy(), testRaceService.getFuelLevel());

    }
    @Test
    public void testFixCar() {
        ShopService.setMoney(500);
        testRaceService.fixCar();
        assertEquals(0, ShopService.getMoney());

    }
    @Test
    public void testTakeTraveller() {
        ShopService.setMoney(500);
        testRaceService.setTimePassed(70);
        testRaceService.takeTraveller();
        assertEquals(600, ShopService.getMoney());
        assertEquals(100, testRaceService.getTimePassed());
    }

    @Test
    public void testRaceServiceConstructor() {
        assertEquals(testRace, testRaceService.getRace());
        assertEquals(testRace.getRoute(0), testRaceService.getRoute());
        assertEquals(testCar, testRaceService.getCar());
        double fuel = testRaceService.getCar().getFuelEconomy();
        assertEquals(fuel, testRaceService.getFuelLevel());
        assertEquals(0, testRaceService.getDistanceProgress());
        assertEquals(1, testRaceService.getFStopNum());
        assertFalse(testRaceService.getHasBrokenDown());
    }
    @Test
    public void testRaceServiceTimeConstructor() {
        testRaceService = new RaceService(testReadyLaunch, testStartLaunch);
        assertEquals(testReadyLaunch, testRaceService.getReadyLaunch());
        assertEquals(testStartLaunch, testRaceService.getStartLaunch());
    }

    @Test
    public void testGettersSetters() {
        testRaceService.setFinishTime(500);
        assertEquals(500, testRaceService.getFinishTime());
        testRaceService.setTimePassed(70);
        assertEquals(70, testRaceService.getTimePassed());
        testRaceService.setDistanceProgress(50);
        assertEquals(50, testRaceService.getDistanceProgress());
        testRaceService.setFStopNum(10);
        assertEquals(10, testRaceService.getFStopNum());
        testRaceService.setCar(testCar);
        assertEquals(testCar, testRaceService.getCar());
        testRaceService.setTest(false);
        assertFalse(testRaceService.isTest());
        testRaceService.setTest(true);
        assertTrue(testRaceService.isTest());
        testRaceService.setFuelLevel(200);
        assertEquals(200, testRaceService.getFuelLevel());
        testRaceService.setTrueSpeed(300);
        assertEquals(300, testRaceService.getTrueSpeed());
    }
}
