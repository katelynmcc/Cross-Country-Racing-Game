package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.services.NameService;

public class EndController extends ScreenController {

    @FXML
    private Label nameLabel;
    @FXML
    private Label seasonLabel;
    @FXML
    private Label raceParticpatedLabel;
    @FXML
    private Label placingLabel;
    @FXML
    private Label totalMoneyWonLabel;
    @FXML
    private Button quitButton;
    @FXML
    private Button playAgainButton;


    public EndController(RaceManager raceManager) {super(raceManager);}

    public void setPlacing(int placing) {
        String placingString = switch (placing) {
            case 1, 21, 31 -> String.format("%sst place", placing);
            case 2, 22, 32 -> String.format("%snd place", placing);
            case 3, 33, 34 -> String.format("%srd place", placing);
            default -> String.format("%sth place", placing);
        };
        placingLabel.setText("Average Placing: " + placingString);
    }

    public void initialize() {
        nameLabel.setText(NameService.capitalize(getRaceManager().getName()));
        seasonLabel.setText("Season Length: " + getRaceManager().getSeasonLength());
        raceParticpatedLabel.setText("Races Entered: " + getRaceManager().getRacesEntered());
        setPlacing(getRaceManager().getAveragePlacing());
        totalMoneyWonLabel.setText(String.format("TotalPrize Money Won: $%,d", getRaceManager().getTotalPrizeMoney()));
        quitButton.setOnAction(event -> getRaceManager().onQuitRequested());
        /// currently both will end the game
        playAgainButton.setOnAction(event -> {getRaceManager().onQuitRequested();});
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/EndScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "End Screen";
    }
}
