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

/**
 * The controller class for the RaceSetupScreen, manages the different elements of the screen and links it with necessary behaviours.
 *
 * @author Hannah and Katelyn
 */
public class RaceSetupController extends ScreenController {

    /// FXML screen elements
    @FXML
    private GridPane background;
    @FXML
    private Label speedLabel;
    @FXML
    private Label carNameLabel;
    @FXML
    private Label handlingLabel;
    @FXML
    private Label reliabilityLabel;
    @FXML
    private Label fuelLabel;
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
    @FXML
    private Label sDifficultyLabel;
    @FXML
    private Label brokenCarLabel;
    @FXML
    private Button goRaceButton;
    /// the list of default races that could appear on the screen, used to assign races to buttons
    private final List<Race> races = getRaceManager().getDefaultRaces();
    /// the index of the most recently clicked race of the list of races
    private int selectedRaceIndex = -1;
    /// the race that the player has chosen to race, used to put details of race on, and pass to next screen
    private Race selectedRace;
    /// route the player has chosen to race, used to display details, and pass to next screen
    private Route selectedRoute;

    /**
     * Constructs the controller and links it with the race manager.
     *
     * @param raceManager - the games hub of player and game flow information
     */
    public RaceSetupController(RaceManager raceManager) {
        super(raceManager);
    }

    /**
     * Asks race manager to prepare and set up the main screen
     */
    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    /**
     * Updates the stat box with the details of a provided race
     *
     * @param race the race that details of will be displayed
     */
    private void updateStats(Race race) {
        background.setStyle(String.format("-fx-background-image: url('%s');", race.getImageURL()));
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
    }

    /**
     * updates the selected race stat box with the provided race and route details
     *
     * @param race the race that details of will be displayed
     * @param route the route that details of will be displayed
     */
    private void updateRaceStats(Race race, Route route) {
        sRaceLabel.setText(race.getName());
        sPrizeLabel.setText(String.format("Prize: $%,d", race.getPrizeMoney()));
        sRouteLabel.setText(route.getName());
        sDifficultyLabel.setText(String.format("Difficulty: %s", route.getDifficulty()));
    }

    /**
     * sets selectedRaceIndex to the selected button index in raceButtons, calls for stat updates,
     * and changes the appearance of the selected button
     *
     * @param raceButtons a list of the available buttons
     * @param raceIndex the index of the button clicked in the raceButtons list
     * @param routeButtons the route buttons, which need to be reset as unselected
     */
    private void onRaceButtonClicked(List<Button> raceButtons, int raceIndex, List<Button> routeButtons) {
        selectedRaceIndex = raceIndex;
        updateStats(races.get(raceIndex));
        raceButtons.forEach(button -> {
            if (button == raceButtons.get(raceIndex)) {
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: lightskyblue; -fx-text-fill: black");
            } else {
                button.setStyle("-fx-background-color: grey; -fx-text-fill: white");
            }
        });
        route1Button.setDisable(false);
        route2Button.setDisable(false);
        routeButtons.forEach(button -> button.setStyle("-fx-background-color: grey;"));
        }

    /**
     * updates the selectedRace and Route attributes to newly selected route,
     * displays stats in mini stat box and does button visual reaction
     *
     * @param routeButtons a list of the route buttons
     * @param routeIndex the index of the selected button within the routeButtons list
     */
    private void onSelectRouteClicked(List<Button> routeButtons, int routeIndex) {
        if (getRaceManager().getRaceCar().getBroken()) {
            brokenCarLabel.setVisible(true);
            brokenCarLabel.setText("Your car is broken!");
        } else {
            goRaceButton.setDisable(false);
        }
        selectedRace = races.get(selectedRaceIndex);
        selectedRoute = selectedRace.getRoute(routeIndex);
        updateRaceStats(selectedRace, selectedRoute);
        routeButtons.forEach(button -> {
            if (button == routeButtons.get(routeIndex)) {
                button.setStyle("-fx-border-color: black; -fx-border-radius: 3; -fx-background-color: lightskyblue; -fx-text-fill: black");
            } else {
                button.setStyle("-fx-background-color: grey;");
            }
        });
    }

    /**
     * sets the stats for the selected car stat box
     *
     * @param car the route that details of will be displayed
     */
    private void updateCarStats(Car car){
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/Tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
    }

    /**
     * groups relevant buttons together, sets the background image, and initial details known before anything is selected
     * connects buttons to method behaviours
     */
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
        updateCarStats(getRaceManager().getRaceCar());
        route1Button.setDisable(true);
        route2Button.setDisable(true);
        goRaceButton.setDisable(true);
        goRaceButton.setOnAction(event -> onGoRaceButtonClicked());
        onRaceButtonClicked(raceButtons, 0, routeButtons);
    }

    /**
     * Asks race manager to prepare and set up the race screen
     */
    public void onGoRaceButtonClicked() {
        getRaceManager().startRace(selectedRace, selectedRoute);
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
