package seng201.team0.unittests.services;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import seng201.team0.models.Race;
import seng201.team0.services.NPCRaceService;

public class NPCRaceServiceTest {
    private Race testRace;
    private NPCRaceService testNPCRaceService;
    @BeforeEach
    public void setupTest() {
        testRace = new Race("Sahara Desert", 14, "/images/desert_road.png");
        testNPCRaceService = new NPCRaceService(testRace, testRace.getRoute(0));
    }

    @Test
    public void testNPCRaceServiceRace() {

    }
}
