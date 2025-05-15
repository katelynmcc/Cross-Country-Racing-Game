package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.scene.layout.GridPane;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.RaceListener;
import seng201.team0.models.Route;
import seng201.team0.services.RaceService;
//import seng201.team0.services.RacerThread;

import java.util.Observable;
import java.util.Observer;

public class RaceController extends ScreenController implements RaceListener {

    private final String backgroundImage;
    private final Race race;
    private final Route route;
    private final Car car;
    private final RaceService raceService;
    @FXML
    public GridPane background;
    @FXML
    public ProgressBar raceProgressBar;
    @FXML
    private Label raceNameLabel;
    @FXML
    private Label speedLabel;
    @FXML
    private Label fuelLabel;
    @FXML
    private Label timeLabel;
    @FXML
    private Label timeLeftLabel;
    @FXML
    private Button goButton;
    @FXML
    private Label distanceLabel;

    public RaceController(RaceManager raceManager, Race race, Route route, Car car) {
        super(raceManager);
        this.raceService = new RaceService(race, route, car, this);
        backgroundImage = race.getImageURL();
        this.race = race;
        this.route = route;
        this.car = car;
    }

    public void initialize() throws InterruptedException {
        background.setStyle(String.format("-fx-background-image: url('%s');", backgroundImage));
        raceNameLabel.setText(String.format("%s, %s", race.getName(), route.getName()));
        speedLabel.setText(String.format("Speed: %skm/h", car.getSpeed()));
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/RaceScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race Screen";
    }

    public RaceService getRaceService() {
        return raceService;
    }

    @Override
    public void onDistanceUpdate(double distanceProgress) {
        if (distanceProgress > 1) {
            raceProgressBar.setProgress(distanceProgress);
           // System.out.println("Race progress: " + distanceProgress);
            distanceLabel.setText(String.format("%1$skm travelled out of %1$skm", route.getDistance()));
            goButton.setVisible(true);
            goButton.setText("See results");
            //in future will automatically open race end stat screen
            goButton.setOnAction(event -> {getRaceManager().onReturnToMainRequested();});
        } else {
            raceProgressBar.setProgress(distanceProgress);
            System.out.println("Race progress: " + distanceProgress);
            distanceLabel.setText(String.format("%,dkm travelled out of %,dkm", (int) (distanceProgress * route.getDistance()), route.getDistance()));
        }
    }

    @Override
    public void onFuelChange(double newFuelLevel) {
        fuelLabel.setText(String.format("Fuel: %skm remaining", newFuelLevel));
    }

    @Override
    public void onTimePassed(int timePassed) {
        timeLabel.setText(String.format("Time Passed: %d:%02d hours%n", timePassed / 60, timePassed % 60));
        timeLeftLabel.setText(String.format("Time Left: %d:%02d hours%n", race.getDuration() - (timePassed / 60), (race.getDuration() * 60 - timePassed) % 60));
    }


}
