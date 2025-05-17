package gui;

import javafx.scene.control.Label;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.RaceManager;
import seng201.team0.gui.GarageController;
import seng201.team0.models.Car;
import seng201.team0.models.Part;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;

public class GarageControllerTest {
    private GarageController controller;
    private Car testCar1;
    private Car testCar2;
    private Car testCar3;
    private Part testSuspension;
    private Part testFuelTank;
    private Part testTurboBoost;
    private Part testTires;

    @BeforeEach
    public void setUp() {
        RaceManager mockRacemanager = mock(RaceManager.class);
        controller = new GarageController(mockRacemanager);
        controller.upgradesLabel = new Label();

        testCar1 = new Car("TestCar1", 250, "Great", 1, 700, 3500); /*handling can upgrade 1*/
        testCar2 = new Car("TestCar2", 250, "Excellent", 3, 700, 3500); /*reliability check*/
        testCar3 = new Car("TestCar3", 210, "Good", 3, 525, 3500);

        testSuspension = new Part("Suspension", "reliability", .2, "/images/suspension.png");
        testFuelTank = new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png");
        testTurboBoost = new Part("Turbo Boost", "top speed", 60, "/images/turbo.png");
        testTires = new Part("Tires", "handling", 1, "/images/tire.png");

    }

    @Test
    public void testApplyUpgrade(){
        controller.selectedCar = testCar1;
        controller.selectedPart = testTires;
        controller.upgrade(testCar1, testTires);

        assertEquals(3, testCar1.getHandlingIndex());
        assertTrue(testCar1.getUpgrades().contains("Tires"));
    }

    @Test
    public void testUpgradeMaxFails() {
        testCar1.setSpeedIsMax(true);
        testCar1.setSpeedIndex(8);
        controller.selectedCar = testCar1;
        controller.selectedPart = testTurboBoost;
        controller.upgrade(testCar1, testTurboBoost);


        assertEquals("This car already has max top speed", controller.upgradesLabel.getText());
    }

}
