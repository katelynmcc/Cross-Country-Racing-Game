package seng201.team0.unittests.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Name;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class NameTest {
    private Name testNameClass;

    @BeforeEach
    public void setupTest() {
        testNameClass = new Name();
    }

    @Test
    public void testName() {
        testNameClass.setName("TestName");
        assertEquals("TestName", testNameClass.getName());
    }
}
