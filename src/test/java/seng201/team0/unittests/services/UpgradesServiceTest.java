package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.UpgradesService;

import static org.junit.jupiter.api.Assertions.*;

public class UpgradesServiceTest {
    private UpgradesService testUpgradesService;
    private Car testCar;
    private Part testSuspension;
    private Part testFuelTank;
    private Part testTurboBoost;
    private Part testTires;

    @BeforeEach
    public void setupTest() {
        testUpgradesService = new UpgradesService();
        testCar = new Car("TestCar1", 250, "Excellent", 1, 585, 3500);
        testSuspension = new Part("Suspension", "reliability", .2, "/images/suspension.png");
        testFuelTank = new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png");
        testTurboBoost = new Part("Turbo Boost", "top speed", 60, "/images/turbo.png");
        testTires = new Part("Tires", "handling", 1, "/images/tire.png");

    }

    @Test
    public void testUpgradeMaxSpeed() {
        testCar.setSpeedIsMax(8);
        testUpgradesService.upgrade(testCar, testTurboBoost);
        assertFalse(testUpgradesService.getUpgraded());
        assertFalse(testCar.getUpgrades().contains("Turbo Boost"));
    }

    @Test
    public void testUpgradeMaxReliability() {
        testCar.setReliabilityIsMax(8);
        testUpgradesService.upgrade(testCar, testSuspension);
        assertFalse(testUpgradesService.getUpgraded());
        assertFalse(testCar.getUpgrades().contains("Suspension"));
    }

    @Test
    public void testUpgradeMaxFuel() {
        testCar.setFuelIsMax(8);
        testUpgradesService.upgrade(testCar, testFuelTank);
        assertFalse(testUpgradesService.getUpgraded());
        assertFalse(testCar.getUpgrades().contains("Fuel Tank"));
    }

    @Test
    public void testUpgradeMaxHandling() {
        testCar.setHandlingIsMax(4);
        testUpgradesService.upgrade(testCar, testTires);
        assertFalse(testUpgradesService.getUpgraded());
        assertFalse(testCar.getUpgrades().contains("Tires"));
    }

    @Test
    public void testUpgradeSpeed() {
        testCar.setSpeed(7);
        testUpgradesService.upgrade(testCar, testTurboBoost);
        assertTrue(testUpgradesService.getUpgraded());
        assertTrue(testCar.getUpgrades().contains("Turbo Boost"));
    }

    @Test
    public void testUpgradeHandling() {
        testCar.setHandling(3);
        testUpgradesService.upgrade(testCar, testTires);
        assertTrue(testUpgradesService.getUpgraded());
        assertTrue(testCar.getUpgrades().contains("Tires"));
    }

    @Test
    public void testUpgradeFuel() {
        testCar.setFuelEconomy(7);
        testUpgradesService.upgrade(testCar, testFuelTank);
        assertTrue(testUpgradesService.getUpgraded());
        assertTrue(testCar.getUpgrades().contains("Fuel Tank"));
    }

    @Test
    public void testUpgradeReliabilityUpperIndex() {
        testCar.setReliability(7);
        testUpgradesService.upgrade(testCar, testSuspension);
        assertTrue(testUpgradesService.getUpgraded());
        assertTrue(testCar.getUpgrades().contains("Suspension"));
    }

    @Test
    public void testUpgradeReliabilityLowerIndex() {
        testCar.setReliability(6);
        int prevValue = testCar.getReliability();
        testUpgradesService.upgrade(testCar, testSuspension);
        int newValue = testCar.getReliability();
        assertNotEquals(prevValue, newValue);
        assertTrue(testUpgradesService.getUpgraded());
        assertTrue(testCar.getUpgrades().contains("Suspension"));
    }

    @Test
    public void HandlingErrorTest() {

    }
    }



