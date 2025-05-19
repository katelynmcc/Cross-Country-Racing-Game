package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Car;

public class CarTest {
    private Car testCar;

    @BeforeEach
    public void setupTest() {
        Car testCar = new Car();
    }

    @Test
    public void testBuy() {
        testCar.buy();

    }
}
