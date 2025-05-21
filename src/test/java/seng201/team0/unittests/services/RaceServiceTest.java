package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.services.RaceService;
import seng201.team0.services.ShopService;

public class RaceServiceTest {
    private RaceService testRaceService;
    private Race testRace;
    private Car testCar;

    @BeforeEach
    public void setUpTest() {
        testRace = new Race("Sahara Desert", 14, "/images/desert_road.png");
        testCar = new Car("TestCar1", 250, "Excellent", 1, 585, 3500);

      //  testRaceService = new RaceService(testRace, testRace.getRoute(0), testCar, );
    }
    @Test
    public void testRefuel() {
        ShopService.setMoney(0);

    }
}
