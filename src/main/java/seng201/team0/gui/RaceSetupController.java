package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.models.Race;
import seng201.team0.services.RaceService;

import java.util.List;

import static java.util.Collections.shuffle;

public class RaceSetupController extends ScreenController {

    @FXML
    private Button backButton;
    @FXML
    private Label introLabel;
    @FXML
    private Button race1Button;
    @FXML
    private Button race2Button;
    @FXML
    private Button race3Button;
    @FXML
    private Button route1Button;
    @FXML
    private Button route2Button;
    @FXML
    private Label durationLabel;
    @FXML
    private Label entryLabel;
    @FXML
    private Label prizeLabel;
    private final List<Race> races = getRaceManager().getDefaultRaces();
    private int selectedRaceIndex = -1;

    public RaceSetupController(RaceManager raceManager) {
        super(raceManager);
    }

    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    private void updateStats(Race race) {
        durationLabel.setText(String.format("Duration: %s hours", race.getDuration()));
        entryLabel.setText(String.format("Entries: %s", race.getEntries()));
        prizeLabel.setText(String.format("1st Place Prize: $%,d", race.getPrizeMoney()));
        introLabel.setText(race.getName());
    }

    private void onRaceButtonClicked(List<Button> raceButtons, int raceIndex) {
        selectedRaceIndex = raceIndex;
        updateStats(races.get(raceIndex));
        raceButtons.forEach(button -> {
            if (button == raceButtons.get(raceIndex)) {
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: pink;");
            } else {
                button.setStyle("-fx-background-color: grey;");
            }
        });
    }

    public void initialize() {
        shuffle(races);
        List<Button> raceButtons = List.of(race1Button, race2Button, race3Button);
        List<Button> routeButtons = List.of(route1Button, route2Button);
        backButton.setOnAction(event -> onBackClicked());
        ///for loop @author seng201 teaching team
        for (int i = 0; i < raceButtons.size(); i++) {
            raceButtons.get(i).setText(races.get(i).getName());
            int buttonIndex = i; // variables used within lambdas must be final
            raceButtons.get(i).setOnAction(event -> onRaceButtonClicked(raceButtons, buttonIndex));
        }
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/RaceSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race Setup";
    }
}
