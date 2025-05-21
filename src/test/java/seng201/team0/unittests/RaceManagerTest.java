package seng201.team0.unittests;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.Race;
import seng201.team0.services.ShopService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class RaceManagerTest {
    private RaceManager testRaceManager;
    private Car testCar;
    private final List<Car> testDefaultCars = new ArrayList<>();
    private final List<Part> testDefaultParts = new ArrayList<>();
    private final List<Race> testDefaultRaces = new ArrayList<>();
    private final List<String> testNPCNames = new ArrayList<>();
    @BeforeEach
    public void setupTest() {
        testRaceManager = new RaceManager();
        testCar =  new Car("Mazda Miata", "/images/mazda.png");
        testRaceManager.setTest(true);
        testRaceManager.setRaceCar(testCar);
    }

    @Test
    public void testGettersSetters() {
        testRaceManager.setRaceCar(testCar);
        assertEquals(testCar, testRaceManager.getRaceCar());
        testRaceManager.setSeasonLength(10);
        assertEquals(10, testRaceManager.getSeasonLength());

//        testRaceManager.getDefaultRaces();
        testRaceManager.setTotalPlace(4);
        assertEquals(4, testRaceManager.getTotalPlacing());
     //   testRaceManager.getAveragePlacing();
      //  testRaceManager.getSeasonLength();
      //  testRaceManager.getTotalPrizeMoney();
//        testRaceManager.updateTotalPrizeMoney();
//        testRaceManager.getNPCNames();
//        testRaceManager.formatTime();

    }

    @Test
    public void testOnUserSetupComplete() {
        testRaceManager.onUserSetupComplete("testName", 5);
        assertEquals("Testname", testRaceManager.getName());
        assertEquals(0, testRaceManager.getRacesEntered());
        testDefaultCars.addAll(List.of(new Car("Toyota MR2", "/images/toyota.png"),
                new Car("Mazda Miata", "/images/mazda.png"),
                new Car("Jeep Cherokee", "/images/jeep.png"),
                new Car("Aston Martin", "/images/astonMartin.png"),
                new Car("Ferrari F40", "/images/ferrari.png"),
                new Car("Subaru Forester", "/images/subaru.png"),
                new Car("Ford Mustang", "/images/ford.png")));
        assertEquals(testDefaultCars.getFirst().getName(), testRaceManager.getDefaultCars().getFirst().getName());
        assertEquals(testDefaultCars.get(1).getName(), testRaceManager.getDefaultCars().get(1).getName());
        assertEquals(testDefaultCars.get(2).getName(), testRaceManager.getDefaultCars().get(2).getName());
        assertEquals(testDefaultCars.get(3).getName(), testRaceManager.getDefaultCars().get(3).getName());
        assertEquals(testDefaultCars.get(4).getName(), testRaceManager.getDefaultCars().get(4).getName());
        assertEquals(testDefaultCars.get(5).getName(), testRaceManager.getDefaultCars().get(5).getName());
        assertEquals(testDefaultCars.getLast().getName(), testRaceManager.getDefaultCars().getLast().getName());
        testDefaultParts.addAll(List.of(new Part("Suspension", "reliability", .2, "/images/suspension.png"),   /* needs to be able to handle different data types also may need different print statements that include units. */
                new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png"),
                new Part("Turbo Boost", "top speed", 60, "/images/turbo.png"),
                new Part("Tires", "handling", 1, "/images/tire.png")));
        assertEquals(testDefaultParts.getFirst().getName(), testRaceManager.getDefaultParts().getFirst().getName());
        assertEquals(testDefaultParts.get(1).getName(), testRaceManager.getDefaultParts().get(1).getName());
        assertEquals(testDefaultParts.get(2).getName(), testRaceManager.getDefaultParts().get(2).getName());
        assertEquals(testDefaultParts.getLast().getName(), testRaceManager.getDefaultParts().getLast().getName());
    }

    @Test
    public void testSetupRace() {
        testRaceManager.setupRace();
        testDefaultRaces.addAll(List.of(new Race("Sahara Desert", 14, "/images/desert_road.png"),
                new Race("Italian Alps", 7, "/images/hilly_road.png"),
                new Race("Serengeti Plains", 11, "/images/plain_road.png"),
                new Race("Chocolate Hills", 4, "/images/hilly_road.png"),
                new Race("Copper Canyon",9, "/images/desert_road.png")));
        assertEquals(testDefaultRaces.getFirst().getName(), testRaceManager.getDefaultRaces().getFirst().getName());
        assertEquals(testDefaultRaces.get(1).getName(), testRaceManager.getDefaultRaces().get(1).getName());
        assertEquals(testDefaultRaces.get(2).getName(), testRaceManager.getDefaultRaces().get(2).getName());
        assertEquals(testDefaultRaces.get(3).getName(), testRaceManager.getDefaultRaces().get(3).getName());
        assertEquals(testDefaultRaces.getLast().getName(), testRaceManager.getDefaultRaces().getLast().getName());
    }

    @Test
    public void testOnResultsRead() {
        ShopService.setMoney(0);
         int testMoney = ShopService.getMoney();
         testRaceManager.setTotalPlacing(0);
         testRaceManager.setTotalPlacings(0);
         testRaceManager.onResultsRead(1000, 1);
         assertEquals(testMoney + 1000, ShopService.getMoney());
         assertEquals(1000, testRaceManager.getTotalPrizeMoney());

         assertEquals(1, testRaceManager.getTotalPlacing());
         assertEquals(1, testRaceManager.getTotalPlacings());

         int testWorkingCars = 0;
         ShopService.getOwnedCars().add(testCar);
//        testCar.setBroken(false);
//         assertEquals(testWorkingCars + 1, testRaceManager.getNumWorkingCars());

         testCar.setBroken(true);
         assertEquals(testWorkingCars, testRaceManager.getNumWorkingCars());

    }

    @Test
    public void formatTimeTest() {
        int testTime = 438;
        String time = String.format("Time Passed: %d:%02d hours%n", testTime / 60, testTime% 60);
        assertEquals(time, testRaceManager.formatTime(438));
    }
}
