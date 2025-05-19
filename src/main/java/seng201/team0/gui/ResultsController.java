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
import java.util.concurrent.ConcurrentHashMap;


public class ResultsController extends ScreenController {

    private final String backgroundImage;
    private final Race race;
    private final Route route;
    private final List<String> leaderboard = new ArrayList<String>();
    private int placing;
    private String playerTime;
    private int prizeMoney;
    private String reasonFailed;
    private boolean placeAssigned = false;
    @FXML
    public GridPane background;
    @FXML
    public Label raceNameLabel;
    @FXML
    public Label raceDetailLabel;
    @FXML
    public Button okButton;
    @FXML
    public Label timeLabel;
    @FXML
    public Label infoLabel;
    @FXML
    public Label prizeLabel;
    @FXML
    public Label placeLabel;
    @FXML
    public Label place1Label;
    @FXML
    public Label place2Label;
    @FXML
    public Label place3Label;
    @FXML
    public Label place4Label;
    @FXML
    public Label place5Label;
    @FXML
    public Label place6Label;
    @FXML
    public Label place7Label;
    @FXML
    public Label place8Label;
    @FXML
    public Label place9Label;
    @FXML
    public Label place10Label;


    /**
     * Creates an instance of a ScreenController with the given {@link RaceManager}
     *
     * @param raceManager The race manager used by this ScreenController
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
                    if (entry.getValue() < race.getDuration() * 60) {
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

    public void displayLeaderboard(List<Label> leaderboardLabels, int index) {
        //System.out.println(leaderboardLabels.size());
        //if (leaderboard.get(index).endsWith(NameService.capitalize(getRaceManager().getName()))) {
          //  leaderboardLabels.get(index).setStyle("-fx-font-weight: bold;");
        //}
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

    public void setStats(String reasonFailed) {
        if (placing == 0) {
            placeLabel.setText("Placing: did not place");
            timeLabel.setText(String.format("Time: race unfinished", playerTime, race.getDuration()));
            infoLabel.setText(reasonFailed);
        } else {
            placeLabel.setText(String.format("Placing: %d", placing));
            timeLabel.setText(String.format("Time: %s out of %d:00 hours", playerTime, race.getDuration()));
        }
        prizeLabel.setText(String.format("Prize: $%,d", prizeMoney));
    }

    public void onOKClicked() {
        getRaceManager().onResultsRead(prizeMoney, placing);
    }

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
       // System.out.println(leaderboard);
        while (i < leaderboard.size() && !placeAssigned) {
            System.out.println(leaderboard.get(i));
            if (leaderboard.get(i).endsWith(NameService.capitalize(getRaceManager().getName()))) {
                placing = i + 1;
                placeAssigned = true;
                prizeMoney = race.getPrizeMoney()/placing;
                if (i < 10) {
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
