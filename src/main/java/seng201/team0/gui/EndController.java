package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.services.NameService;

/**
 * The controller class for the EndScreen, manages the different elements of the screen and links it with necessary behaviours
 *
 * @author Hannah
 */
public class EndController extends ScreenController {

    /**
     * FXML attributes of the screen
     */
    @FXML
    private Label nameLabel;
    @FXML
    private Label infoLabel;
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

    /**
     * Constructs the controller and links it with the race manager
     *
     * @param raceManager - the games hub of player and game flow information
     */
    public EndController(RaceManager raceManager) {super(raceManager);}

    /**
     * setPlacing() takes the users numerical placing and adds the correct string additions, e.g. 1 would become 1st,
     * then sets the placingLabel with the result
     *
     * @param placing players numerical placing to be interpreted and set as a number
     */
    public void setPlacing(int placing) {
        String placingString = switch (placing) {
            case 0 -> "no complete races";
            case 1, 21, 31 -> String.format("%sst place", placing);
            case 2, 22, 32 -> String.format("%snd place", placing);
            case 3, 33, 34 -> String.format("%srd place", placing);
            default -> String.format("%sth place", placing);
        };
        placingLabel.setText("Average Placing: " + placingString);
    }

    /**
     * displays the reason why the game has ended for the player.
     */
    public void setExplanation() {
        if (getRaceManager().getNumWorkingCars() < 1) {
            infoLabel.setText("You had no working cars and not enough money to replace or repair them...");
        } else {
            infoLabel.setText(String.format("You competed in all %s races of the season!", getRaceManager().getSeasonLength()));
        }
    }

    /**
     * initialize() sets the basic information that needs to be displayed on opening the screen and links buttons to their related behaviours
     */
    public void initialize() {
        nameLabel.setText(NameService.capitalize(getRaceManager().getName()));
        seasonLabel.setText("Season Length: " + getRaceManager().getSeasonLength());
        raceParticpatedLabel.setText("Races Entered: " + getRaceManager().getRacesEntered());
        setPlacing(getRaceManager().getAveragePlacing());
        totalMoneyWonLabel.setText(String.format("Total Prize Money Won: $%,d", getRaceManager().getTotalPrizeMoney()));
        quitButton.setOnAction(event -> getRaceManager().onQuitRequested());
        setExplanation();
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
