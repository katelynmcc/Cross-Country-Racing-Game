package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import seng201.team0.RaceManager;
import seng201.team0.models.Race;
import seng201.team0.models.Route;


public class ResultsController extends ScreenController {

    private final String backgroundImage;
    private final Race race;
    private final Route route;
    @FXML
    public GridPane background;
    @FXML
    public Label raceNameLabel;
    @FXML
    public Label raceDetailLabel;
    @FXML
    public Button okButton;

    /**
     * Creates an instance of a ScreenController with the given {@link RaceManager}
     *
     * @param raceManager The race manager used by this ScreenController
     */
    protected ResultsController(RaceManager raceManager, Race race, Route route) {
        super(raceManager);
        backgroundImage = race.getImageURL();
        this.race = race;
        this.route = route;
    }



    public void initialize() {
        background.setStyle(String.format("-fx-background-image: url('%s');", backgroundImage));
        raceNameLabel.setText(String.format("%s, %s", race.getName(), route.getName()));
        raceDetailLabel.setText(String.format("%s terrain", route.getTerrainName()));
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
