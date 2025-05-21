package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import seng201.team0.RaceManager;
import seng201.team0.models.Race;
import seng201.team0.models.Route;
import seng201.team0.services.NameService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * The controller class for the ResultsScreen, manages the different elements of the screen and links it with necessary behaviours
 *
 * @author Hannah
 */
public class ResultsController extends ScreenController {

    /// url of the image associated with the race the player is competing in, will become the screen background
    private final String backgroundImage;
    /// the race the player is competing in
    private final Race race;
    /// the route the player is on
    private final Route route;
    /// list of racers who competed n the race and finished, sorted by time
    private final List<String> leaderboard = new ArrayList<>();
    /// the players place in the race based on their time. Unfinished racers have a place of 0
    private int placing;
    /// the time taken by the player to complete the race
    private String playerTime;
    /// the money won from completing the race, is a calculation of placing and 1st place prize
    private int prizeMoney;
    /// if race unfinished, the reason why the player did not complete the race. Displayed to player
    private final String reasonFailed;
    /// checker to early exit out of while loop if a placing has been assigned
    private boolean placeAssigned = false;
    /// FXML for screen elements
    @FXML
    private GridPane background;
    @FXML
    private Label raceNameLabel;
    @FXML
    private Label raceDetailLabel;
    @FXML
    private Button okButton;
    @FXML
    private Label timeLabel;
    @FXML
    private Label infoLabel;
    @FXML
    private Label prizeLabel;
    @FXML
    private Label placeLabel;
    @FXML
    private Label place1Label;
    @FXML
    private Label place2Label;
    @FXML
    private Label place3Label;
    @FXML
    private Label place4Label;
    @FXML
    private Label place5Label;
    @FXML
    private Label place6Label;
    @FXML
    private Label place7Label;
    @FXML
    private Label place8Label;
    @FXML
    private Label place9Label;
    @FXML
    private Label place10Label;

    /**
     * Creates an instance of a ScreenController with the given {@link RaceManager}
     *
     * @param raceManager The race manager used by this ScreenController
     * @param route the route the player just attempted
     * @param race the race the player just attempted
     * @param reasonFailed the reason why, if they failed to complete the race
     * @param finishTimes a Map of racer id's paired with their finish times
     */
    protected ResultsController(RaceManager raceManager, Race race, Route route, Map<Integer, Integer> finishTimes, String reasonFailed) {
        super(raceManager);
        backgroundImage = race.getImageURL();
        this.race = race;
        this.route = route;
        this.reasonFailed = reasonFailed;
        finishTimes.entrySet().stream()
            .sorted(Map.Entry.comparingByValue())
            .forEach(entry -> {
                if (entry.getKey() == 0) {
                    if (entry.getValue() < race.getDuration() * 60 && entry.getValue() > 1) {
                        playerTime = String.format("%d:%02d", entry.getValue() / 60, entry.getValue() % 60);
                        leaderboard.add(String.format("[%s] %s",
                                playerTime, NameService.capitalize(raceManager.getName())));
                    }
                } else if (entry.getValue() < race.getDuration() * 60) {
                    /// didn't finish race, so don't get a placing or prize
                    leaderboard.add(String.format("[%d:%02d] %s",
                            entry.getValue() / 60, entry.getValue() % 60, raceManager.getNPCNames().get(entry.getKey())));
                }
            });
    }

    /**
     * sets all the race placings on the leaderboard with correct suffix
     *
     * @param leaderboardLabels list of labels that make up the leaderboard placings
     * @param index the position in the list of labels and leaderboard lists
     */
    public void displayLeaderboard(List<Label> leaderboardLabels, int index) {
        switch (index) {
            case 0:
                leaderboardLabels.get(index).setText("1st : " + leaderboard.get(index));
                break;
            case 1:
                leaderboardLabels.get(index).setText("2nd : " + leaderboard.get(index));
                break;
            case 2:
                leaderboardLabels.get(index).setText("3rd : " + leaderboard.get(index));
                break;
            case 3: case 4: case 5: case 6: case 7: case 8: case 9:
                leaderboardLabels.get(index).setText(index + 1 + "th : " + leaderboard.get(index));
                break;
        }
    }

    /**
     * sets the racers personal race stats, such as their place and time,
     * and if they did not finish the race, the reason why
     *
     * @param reasonFailed the reason why the player did not finish the race
     */
    public void setStats(String reasonFailed) {
        if (placeAssigned) {
            placeLabel.setText(String.format("Placing: %d", placing));
            timeLabel.setText(String.format("Time: %s out of %d:00 hours", playerTime, race.getDuration()));
        } else {
            placeLabel.setText("Placing: did not place");
            timeLabel.setText(String.format("Time: race unfinished", playerTime, race.getDuration()));
            infoLabel.setText(reasonFailed);
        }
        prizeLabel.setText(String.format("Prize: $%,d", prizeMoney));
    }

    /**
     * Asks race manager to prepare and set up the main screen
     */
    public void onOKClicked() {
        getRaceManager().onResultsRead(prizeMoney, placing);
    }

    /**
     * Sets the background image, displays information, and connects button to method behaviour
     */
    public void initialize() {
        background.setStyle(String.format("-fx-background-image: url('%s');", backgroundImage));
        raceNameLabel.setText(String.format("%s, %s", race.getName(), route.getName()));
        raceDetailLabel.setText(String.format("%s terrain", NameService.capitalize(route.getTerrainName())));
        List<Label> leaderboardLabels = List.of(place1Label, place2Label, place3Label, place4Label, place5Label, place6Label,
                place7Label, place8Label, place9Label, place10Label);
        for (int i = 0; i < leaderboardLabels.size() && i < leaderboard.size(); i++) {
            displayLeaderboard(leaderboardLabels, i);
        }
        int i = 0;
        while (i < leaderboard.size() && !placeAssigned) {
            System.out.println(leaderboard.get(i));
            if (leaderboard.get(i).endsWith(NameService.capitalize(getRaceManager().getName()))) {
                placing = i + 1;
                placeAssigned = true;
                prizeMoney = race.getPrizeMoney()/placing;
                if (i < leaderboardLabels.size()) {
                    leaderboardLabels.get(i).setStyle("-fx-font-weight: bold;"); }
            }
            i++;
        }
        setStats(reasonFailed);
        okButton.setOnAction(event -> onOKClicked());
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/ResultScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Results";
    }
}
