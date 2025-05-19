package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.services.NameService;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class NameServiceTest {
    private String name;

    @BeforeEach
    public void setupTest() {
        NameService testNameService = new NameService();

    }
    @Test
    public void checkNameTest() {
        name = "ValidTestName";
        assertTrue(NameService.checkName(name));

        name = "InvalidTestNameTooLong";
        assertFalse(NameService.checkName(name));

        name = "InvalidTestName1";
        assertFalse(NameService.checkName(name));

        name = "InvalidTestName!";
        assertFalse(NameService.checkName(name));

        name = "tn";
        assertFalse(NameService.checkName(name));
    }
}
