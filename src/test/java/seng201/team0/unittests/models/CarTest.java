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
        assertTrue(testCar.isOwned());

    }
    @Test
    public void testBuyPrice() {
        testCar = new Car("TestCar", 250, "Good", 2, 450, 3500);
        assertEquals(3500, testCar.getCost());
    }

    @Test
    public void testSellPrice() {
        testCar = new Car("TestCar", 250, "Good", 2, 450, 3500);
        int sellPrice = (int) (3500 * 0.7);
        assertEquals(sellPrice, testCar.getSellPrice());
    }
    @Test
    public void testSell() {
        int money = ShopService.getMoney();
        testCar.sell();
        assertEquals(money + testCar.getSellPrice(), ShopService.getMoney());
        assertTrue(ShopService.getUnownedCars().contains(testCar));
        assertFalse(ShopService.getOwnedCars().contains(testCar));
        assertFalse(testCar.isOwned());
    }

    @Test
    public void testSetDescription() {
        testCar.setBroken(true);
        String testDescriptionBroken = String.format("This %s is currently broken and needs repair. It is usually a racing car " +
                        "with a top speed of %s, %s handling, and a fuel efficiency of %skm per tank."
                , testCar.getName(), testCar.getSpeed(), testCar.getHandling(), testCar.getFuelEconomy());
        testCar.setDescription();
        assertEquals(testDescriptionBroken, testCar.getDescription());

        testCar.setBroken(false);
        String testDescription = String.format("%s is a racing car with a top speed of %s, %s handling, " +
                        "and a fuel efficiency of %skm per tank. Oosh! What a car..."
                , testCar.getName(), testCar.getSpeed(), testCar.getHandling(), testCar.getFuelEconomy());
        testCar.setDescription();
        assertEquals(testDescription, testCar.getDescription());
    }

    @Test
    public void getReliabilityStringTest() {
        testCar.setReliabilityForString(5);
        assertEquals("Poor", testCar.getReliabilityString());

        testCar.setReliabilityForString(4);
        assertEquals("Okay", testCar.getReliabilityString());

        testCar.setReliabilityForString(3);
        assertEquals("Good", testCar.getReliabilityString());

        testCar.setReliabilityForString(2);
        assertEquals("Great", testCar.getReliabilityString());

        testCar.setReliabilityForString(1);
        assertEquals("Excellent", testCar.getReliabilityString());

        testCar.setReliabilityForString(0);
        assertEquals("Unknown", testCar.getReliabilityString());
    }

    @Test
    public void testGetBroken() {
        testCar.setBroken(true);
        assertTrue(testCar.getBroken());
        testCar.setBroken(false);
        assertFalse(testCar.getBroken());
    }
}
