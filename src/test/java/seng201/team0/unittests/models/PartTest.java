package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;

import static org.junit.jupiter.api.Assertions.*;

public class PartTest {
    private Part testPart;
    private String testDescription;
    private int money;

    @BeforeEach
    public void setupTest() {
        testPart = new Part("Turbo Boost", "speed", 2.0, "car");
    }

    @Test
    public void testBuyPart() {
        testPart.buy();
        assertTrue(ShopService.getOwnedParts().contains(testPart));
        assertFalse(ShopService.getUnownedParts().contains(testPart));
    }

    @Test
    public void testSellPart() {
        testPart.sell();
        assertTrue(ShopService.getUnownedParts().contains(testPart));
        assertFalse(ShopService.getOwnedParts().contains(testPart));
    }

    @Test
    public void testBuyPrice() {
        testPart.setCost(100);
        assertEquals(100, testPart.getCost());
    }

    @Test
    public void testSellPrice() {
        testPart.setCost(100);
        int sellPrice = (int) (100 * 0.7);
        assertEquals(sellPrice, testPart.getSellPrice());
    }

    @Test
    public void testUsePart() {
        testPart.use();
        assertFalse(ShopService.getOwnedParts().contains(testPart));
    }

    @Test
    public void testSetDescription() {
        testPart.setDescription("Turbo Boost");
        testDescription =  String.format("The %s is a part that will improve your cars' top speed " +
                "by %s kilometres an hour.", testPart.getName(), testPart.getImprovingValue());
        assertEquals(testDescription, testPart.getDescription());

        testPart.setDescription("Suspension");
        testDescription = String.format("The %s is a part that will improve your cars' reliability by a " +
                "small amount, resulting in a reduced risk of breaking down", testPart.getName());
        assertEquals(testDescription, testPart.getDescription());

        testPart.setDescription("Tires");
        testDescription = String.format("The %s are parts that will improve your cars' handling by a noticeable " +
                "amount, making it easier to steer with accuracy", testPart.getName());
        assertEquals(testDescription, testPart.getDescription());

        testPart.setDescription("Fuel Tank");
        testDescription = String.format("The %s is a part that will improve your cars' travel-able distance " +
                "by %s kilometres.", testPart.getName(), testPart.getImprovingValue());
        assertEquals(testDescription, testPart.getDescription());
    }

    @Test
    public void testGetPartStats() {
        assertEquals("Turbo Boost", testPart.getName());
        assertEquals("car", testPart.getImageURL());
        testPart.setName("TestPart");
        assertEquals("TestPart", testPart.getName());
    }
}
