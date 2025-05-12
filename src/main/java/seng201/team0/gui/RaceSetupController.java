package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.List;

import static java.util.Collections.shuffle;

public class RaceSetupController extends ScreenController {

    @FXML
    public GridPane background;
    @FXML
    public Label speedLabel;
    @FXML
    public Label carNameLabel;
    @FXML
    public Label handlingLabel;
    @FXML
    public Label reliabilityLabel;
    @FXML
    public Label fuelLabel;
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
    @FXML
    private Label route1Label;
    @FXML
    private Label route2Label;
    @FXML
    private Label desc1Label;
    @FXML
    private Label desc2Label;
    @FXML
    private Label dist1Label;
    @FXML
    private Label dist2Label;
    @FXML
    private Label fuel1Label;
    @FXML
    private Label fuel2Label;
    @FXML
    private Label diff1Label;
    @FXML
    private Label diff2Label;
    @FXML
    private Label sRaceLabel;
    @FXML
    private Label sPrizeLabel;
    @FXML
    private Label sRouteLabel;
    private final List<Race> races = getRaceManager().getDefaultRaces();
    private int selectedRaceIndex = -1;
    private Race selectedRace;
    private Route selectedRoute;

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
        for (int i = 0; i < 2; i++) {
            Route route = race.getRoute(i);
            if (i == 0) {
                route1Label.setText(route.getName());
                desc1Label.setText(route.getDescription());
                dist1Label.setText(String.format("Distance: %skm", route.getDistance()));
                fuel1Label.setText(String.format("Fuel Stops: %s", route.getFuelStops()));
                diff1Label.setText(String.format("Difficulty: %s", route.getDifficulty()));
            } else {
                route2Label.setText(route.getName());
                desc2Label.setText(route.getDescription());
                dist2Label.setText(String.format("Distance: %skm", route.getDistance()));
                fuel2Label.setText(String.format("Fuel Stops: %s", route.getFuelStops()));
                diff2Label.setText(String.format("Difficulty: %s", route.getDifficulty()));
            }
        }
        /*changes background image based on race*/
        if (race.getName() == "Copper Canyon") { /* changes background image base on what race is selected. needs tweaking or can be removed, but it's a proof of concept*/
            background.setStyle("-fx-background-image: url('images/highway-stretching-across-the-desert-md(1).png');");
        } else if (race.getName() == "Chocolate Hills"){
            background.setStyle("-fx-background-image: url('images/plainroad.png');");
        } else if (race.getName() == "Italian Alps") {
            background.setStyle("-fx-background-image: url('images/scenic-country-roads-surrounded-by-nature-lg_resized_resized.png');");
        } else {
            background.setStyle("-fx-background-image: url('images/paved-asphalt-road-leading-to-cityscape-md.png');");
        }
    }

    private void updateRaceStats(Race race, Route route) {
        sRaceLabel.setText(race.getName());
        sPrizeLabel.setText(String.format("Prize: $%,d", race.getPrizeMoney()));
        sRouteLabel.setText(route.getName());

    }

    private void onRaceButtonClicked(List<Button> raceButtons, int raceIndex, List<Button> routeButtons) {
        selectedRaceIndex = raceIndex;
        updateStats(races.get(raceIndex));
        raceButtons.forEach(button -> {
            if (button == raceButtons.get(raceIndex)) {
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: pink;");
            } else {
                button.setStyle("-fx-background-color: grey;");
            }
        });
        routeButtons.forEach(button -> { button.setStyle("-fx-background-color: grey;"); });
        }

    private void onSelectRouteClicked(List<Button> routeButtons, int routeIndex) {
        selectedRace = races.get(selectedRaceIndex);
        selectedRoute = selectedRace.getRoute(routeIndex);
        updateRaceStats(selectedRace, selectedRoute);
        routeButtons.forEach(button -> {
            if (button == routeButtons.get(routeIndex)) {
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: pink;");
            } else {
                button.setStyle("-fx-background-color: grey;");
            }
        });
    }

    private void updateCarStats(Car car){ /*updates race car stats*/
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/Tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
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
            raceButtons.get(i).setOnAction(event -> onRaceButtonClicked(raceButtons, buttonIndex, routeButtons));
        }
        for (int i = 0; i < routeButtons.size(); i++) {
            int buttonIndex = i; // variables used within lambdas must be final
            routeButtons.get(i).setOnAction(event -> onSelectRouteClicked(routeButtons, buttonIndex));
        }
        updateCarStats(GarageController.getSelectedRaceCar());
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
