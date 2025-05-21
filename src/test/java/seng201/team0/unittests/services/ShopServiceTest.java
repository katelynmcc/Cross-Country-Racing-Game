package seng201.team0.unittests.services;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ShopServiceTest {
    private final List<Car> testDefaultCars = new ArrayList<>();
    private final List<Part> testDefaultParts = new ArrayList<>();
    private final List<Car> testOwnedCars = new ArrayList<>();
    private final List<Car> testUnownedCars = new ArrayList<>();
    private final List<Part> testOwnedParts = new ArrayList<>();
    private final List<Part> testUnownedParts = new ArrayList<>();
    @BeforeEach
    public void setupTest() {
        testDefaultCars.addAll(List.of(new Car("Toyota MR2", "/images/toyota.png"),
                new Car("Mazda Miata", "/images/mazda.png"),
                new Car("Jeep Cherokee", "/images/jeep.png"),
                new Car("Ferrari F40", "/images/ferrari.png"),
                new Car("Ford Mustang", "/images/ford.png")));
        testDefaultParts.addAll(List.of(new Part("Suspension", "reliability", .2, "/images/suspension.png"),   /* needs to be able to handle different data types also may need different print statements that include units. */
                new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png"),
                new Part("Turbo Boost", "top speed", 60, "/images/turbo.png"),
                new Part("Tires", "handling", 1, "/images/tire.png")));

    }
    @Test
    public void setAllCars() {
        ShopService.setAllCars(testDefaultCars);
        assertEquals(testDefaultCars, ShopService.getAllCars());
    }

    @Test
    public void setAllParts() {
        ShopService.setAllParts(testDefaultParts);
        assertEquals(testDefaultParts, ShopService.getAllParts());
    }

    @Test
    public void testInitialize() {
        testUnownedCars.addAll(testDefaultCars);
        testUnownedParts.addAll(testDefaultParts);
        testUnownedParts.addAll(testDefaultParts);
        testUnownedParts.addAll(testDefaultParts);
        testUnownedParts.addAll(testDefaultParts);
        testUnownedParts.addAll(testDefaultParts);
        ShopService.setInitialized(false);
        ShopService.setAllCars(testDefaultCars);
        ShopService.setAllParts(testDefaultParts);
        ShopService.initialize();
        assertEquals(testUnownedCars, ShopService.getUnownedCars());
        assertEquals(testUnownedParts, ShopService.getUnownedParts());
    }

    @Test
    public void testMoney() {
        ShopService.setMoney(1000);
        assertEquals(1000, ShopService.getMoney());
    }

    @AfterEach
    public void resetTest() {
        ShopService.getAllCars().clear();
        ShopService.getOwnedCars().clear();
        ShopService.getUnownedCars().clear();
        ShopService.getAllParts().clear();
        ShopService.getOwnedParts().clear();
        ShopService.getUnownedParts().clear();
    }

}
