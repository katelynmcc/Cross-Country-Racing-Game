package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Difficulty;
import seng201.team0.services.CarService;

import java.util.Objects;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CarServiceTest {
    private CarService testCarService;
    private Car testCar;
    private int price;

    @BeforeEach
    public void setUpTest() {
        testCarService = new CarService();
    }

    @Test
    public void testSpeedAssignmentEasy() {
        Difficulty.setDifficulty(0);
        testCar = new Car("TestCar", "/images/toyota.png");
        int speed = testCar.getSpeed();
        assertTrue(speed <= 250 && speed >= 205);
    }

    @Test
    public void testSpeedAssignmentNormal() {
        Difficulty.setDifficulty(1);
        testCar = new Car("TestCar", "/images/toyota.png");
        int speed = testCar.getSpeed();
        assertTrue(speed <= 210 && speed >= 180);
    }

    @Test
    public void testSpeedAssignmentHard() {
        Difficulty.setDifficulty(2);
        testCar = new Car("TestCar", "/images/toyota.png");
        int speed = testCar.getSpeed();
        assertTrue(speed <= 185 && speed >= 150);
    }

    @Test
    public void testFuelAssignmentEasy() {
        Difficulty.setDifficulty(0);
        testCar = new Car("TestCar", "/images/toyota.png");
        int fuel = testCar.getFuelEconomy();
        assertTrue(fuel <= 700 && fuel >= 575);
    }

    @Test
    public void testFuelAssignmentNormal() {
        Difficulty.setDifficulty(1);
        testCar = new Car("TestCar", "/images/toyota.png");
        int fuel = testCar.getFuelEconomy();
        assertTrue(fuel <= 600 && fuel >= 500);
    }

    @Test
    public void testFuelAssignmentHard() {
        Difficulty.setDifficulty(2);
        testCar = new Car("TestCar", "/images/toyota.png");
        int fuel = testCar.getFuelEconomy();
        assertTrue(fuel <= 525 && fuel >= 400);
    }

    @Test
    public void testReliabilityAssignmentEasy() {
        Difficulty.setDifficulty(0);
        testCar = new Car("TestCar", "/images/toyota.png");
        int reliability = testCar.getReliability();
        assertTrue(reliability <= 3 && reliability >= 1);
    }

    @Test
    public void testReliabilityAssignmentNormal() {
        Difficulty.setDifficulty(1);
        testCar = new Car("TestCar", "/images/toyota.png");
        int reliability = testCar.getReliability();
        assertTrue(reliability <= 4 && reliability >= 2);
    }

    @Test
    public void testReliabilityAssignmentHard() {
        Difficulty.setDifficulty(2);
        testCar = new Car("TestCar", "/images/toyota.png");
        int reliability = testCar.getReliability();
        assertTrue(reliability <= 5 && reliability >= 4);
    }

    @Test
    public void testHandlingAssignmentEasy() {
        Difficulty.setDifficulty(0);
        testCar = new Car("TestCar", "/images/toyota.png");
        String handling = testCar.getHandling();
        assertTrue(Objects.equals(handling, "Excellent") || Objects.equals(handling, "Great"));
    }

    @Test
    public void testHandlingAssignmentNormal() {
        Difficulty.setDifficulty(1);
        testCar = new Car("TestCar", "/images/toyota.png");
        String handling = testCar.getHandling();
        assertTrue(Objects.equals(handling, "Okay") || Objects.equals(handling, "Great") || Objects.equals(handling, "Good"));
    }

    @Test
    public void testHandlingAssignmentHard() {
        Difficulty.setDifficulty(2);
        testCar = new Car("TestCar", "/images/toyota.png");
        String handling = testCar.getHandling();
        assertTrue(Objects.equals(handling, "Okay") || Objects.equals(handling, "Poor"));
    }

    @Test
    public void testPriceCalculatorEasy() {
        testCarService.setStatCounter(17);
        price = CarService.priceCalculator(0);
        assertEquals(1000, price);

        testCarService.setStatCounter(19);
        price = CarService.priceCalculator(0);
        assertEquals(1000, price);

        testCarService.setStatCounter(20);
        price = CarService.priceCalculator(0);
        assertEquals(2000, price);

        testCarService.setStatCounter(21);
        price = CarService.priceCalculator(0);
        assertEquals(2000, price);

        testCarService.setStatCounter(22);
        price = CarService.priceCalculator(0);
        assertEquals(3500, price);

        testCarService.setStatCounter(23);
        price = CarService.priceCalculator(0);
        assertEquals(3500, price);

        testCarService.setStatCounter(24);
        price = CarService.priceCalculator(0);
        assertEquals(4750, price);
    }


    @Test
    public void testPriceCalculatorNormal() {
        testCarService.setStatCounter(5);
        price = CarService.priceCalculator(1);
        assertEquals(3500, price);

        testCarService.setStatCounter(10);
        price = CarService.priceCalculator(1);
        assertEquals(3500, price);

        testCarService.setStatCounter(13);
        price = CarService.priceCalculator(1);
        assertEquals(4750, price);

        testCarService.setStatCounter(14);
        price = CarService.priceCalculator(1);
        assertEquals(4750, price);

        testCarService.setStatCounter(16);
        price = CarService.priceCalculator(1);
        assertEquals(5000, price);

        testCarService.setStatCounter(17);
        price = CarService.priceCalculator(1);
        assertEquals(5000, price);

        testCarService.setStatCounter(18);
        price = CarService.priceCalculator(1);
        assertEquals(6250, price);
    }

    @Test
    public void testPriceCalculatorHard() {
        testCarService.setStatCounter(3);
        price = CarService.priceCalculator(2);
        assertEquals(6250, price);

        testCarService.setStatCounter(4);
        price = CarService.priceCalculator(2);
        assertEquals(6250, price);

        testCarService.setStatCounter(5);
        price = CarService.priceCalculator(2);
        assertEquals(7500, price);

        testCarService.setStatCounter(6);
        price = CarService.priceCalculator(2);
        assertEquals(7500, price);

        testCarService.setStatCounter(7);
        price = CarService.priceCalculator(2);
        assertEquals(8000, price);

        testCarService.setStatCounter(8);
        price = CarService.priceCalculator(2);
        assertEquals(8000, price);

        testCarService.setStatCounter(9);
        price = CarService.priceCalculator(2);
        assertEquals(10000, price);
    }


}
