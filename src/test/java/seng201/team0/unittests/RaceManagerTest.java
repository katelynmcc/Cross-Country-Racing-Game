package seng201.team0.unittests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RaceManagerTest {
    private RaceManager testRaceManager;
    private Car testcar;
    private final List<Car> testDefaultCars = new ArrayList<>();
    private final List<Part> testDefaultParts = new ArrayList<>();

    @BeforeEach
    public void setupTest() {
        testRaceManager = new RaceManager();
        testcar =  new Car("Mazda Miata", "/images/mazda.png");
    }

    @Test
    public void testGettersSetters() {
        testRaceManager.setRaceCar(testcar);
        assertEquals(testcar, testRaceManager.getRaceCar());

//        testRaceManager.getDefaultRaces();
//        testRaceManager.getAveragePlacing();
//        testRaceManager.getSeasonLength();
//        testRaceManager.getTotalPrizeMoney();
//        testRaceManager.updateTotalPrizeMoney();
//        testRaceManager.getNPCNames();
//        testRaceManager.formatTime();

    }

    @Test
    public void testOnUserSetupComplete() {
        testRaceManager.onUserSetupComplete("TestName", 5);
        assertEquals("TestName", testRaceManager.getName());
        assertEquals(0, testRaceManager.getRacesEntered());
        testDefaultCars.addAll(List.of(new Car("Toyota MR2", "/images/toyota.png"),
                new Car("Mazda Miata", "/images/mazda.png"),
                new Car("Jeep Cherokee", "/images/jeep.png"),
                new Car("Aston Martin", "/images/astonMartin.png"),
                new Car("Ferrari F40", "/images/ferrari.png"),
                new Car("Subaru Forester", "/images/subaru.png"),
                new Car("Ford Mustang", "/images/ford.png")));
        assertEquals(testDefaultCars, testRaceManager.getDefaultCars());
        testDefaultParts.addAll(List.of(new Part("Suspension", "reliability", .2, "/images/suspension.png"),   /* needs to be able to handle different data types also may need different print statements that include units. */
                new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png"),
                new Part("Turbo Boost", "top speed", 60, "/images/turbo.png"),
                new Part("Tires", "handling", 1, "/images/tire.png")));
        assertEquals(testDefaultParts, testRaceManager.getDefaultParts());
    }

    @Test
    public void testOnCarSetupComplete() {
        testRaceManager.onCarSetupComplete(testDefaultCars);
        assertEquals(testDefaultCars, testRaceManager.getRaceCar());
    }
}
