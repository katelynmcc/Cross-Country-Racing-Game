package gui;

import org.junit.jupiter.api.BeforeEach;
import seng201.team0.RaceManager;
import seng201.team0.gui.GarageController;
import static org.mockito.Mockito.*;

public class GarageControllerTest {
    private GarageController controller;

    @BeforeEach
    public void setUp() {
        RaceManager mockRacemanager = mock(RaceManager.class);
        controller = new GarageController(mockRacemanager);
        controller.upgradesLabel = new label();

        Testcar1 = new Car("TestCar1", 250, "Great", 1, 700, 3500); /*handling can upgrade 1*/
        TestCar2 = new Car("TestCar2", 250, "Excellent", 3, 700, 3500); /*reliability check*/
        TestCar3 = new Car("TestCar3", 210, "Good", 3, 525, 3500);

        TestSuspension = new Part("Suspension", "reliability", .2, "/images/suspension.png");
        TestFuelTank = new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png");
        TestTurboBoost = new Part("Turbo Boost", "top speed", 60, "/images/turbo.png");
        TestTires = new Part("Tires", "handling", 1, "/images/tire.png");

    }

}
