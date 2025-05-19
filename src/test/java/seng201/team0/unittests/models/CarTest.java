package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.services.ShopService;

import static org.junit.jupiter.api.Assertions.*;

public class CarTest {
    private Car testCar;

    @BeforeEach
    public void setupTest() {
        testCar = new Car();
    }

    @Test
    public void testBuy() {
        testCar.buy();
        assertTrue(ShopService.getOwnedCars().contains(testCar));
        assertFalse(ShopService.getUnownedCars().contains(testCar));
    }
    @Test
    public void testSell() {
        testCar.sell();
        assertTrue(ShopService.getUnownedCars().contains(testCar));
        assertFalse(ShopService.getOwnedCars().contains(testCar));
    }

    @Test
    public void testSetDescription() {
        testCar.setIsBroken(true);
        String testDescription = String.format("This %s is currently broken and needs repair. It is usually a racing car " +
                        "with a top speed of %s, %s handling, and a fuel efficiency of %skm per tank."
                , testCar.getName(), testCar.getSpeed(), testCar.getHandling(), testCar.getFuelEconomy());
        testCar.setDescription();
        assertEquals(testDescription, testCar.getDescription());
    }
    //copy tests for car generation
}
