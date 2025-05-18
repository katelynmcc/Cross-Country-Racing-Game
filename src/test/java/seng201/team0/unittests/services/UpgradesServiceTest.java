package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.UpgradesService;

import static org.junit.jupiter.api.Assertions.*;

public class UpgradesServiceTest {
    private UpgradesService testUpgradesService;
    private Car testCar1;
    private Part testSuspension;
    private Part testFuelTank;
    private Part testTurboBoost;
    private Part testTires;

    @BeforeEach
    public void setupTest() {
        // Use CounterService directly
        testUpgradesService = new UpgradesService();
        testCar1 = new Car("TestCar", 250, "Excellent", 1, 700, 3500);
        testSuspension = new Part("Suspension", "reliability", .2, "/images/suspension.png");
        testFuelTank = new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png");
        testTurboBoost = new Part("Turbo Boost", "top speed", 60, "/images/turbo.png");
        testTires = new Part("Tires", "handling", 1, "/images/tire.png");

    }

    @Test
    public void testUpgrade() {
        testUpgradesService.upgrade(testCar1, testSuspension);
        testUpgradesService.upgrade(testCar1, testFuelTank);
        testUpgradesService.upgrade(testCar1, testTurboBoost);
        testUpgradesService.upgrade(testCar1, testTires);
        testCar1.setHandlingIsMax(true);
        testCar1.setFuelIsMax(true);
        testCar1.setReliabilityIsMax(true);
        assertFalse(testUpgradesService.getUpgraded());
    }
}
