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
import seng201.team0.services.NPCRaceService;
import seng201.team0.services.NameService;
import seng201.team0.services.RaceService;
//import seng201.team0.services.RacerThread;


public class RaceController extends ScreenController implements RaceListener{

    private final String backgroundImage;
    private final Race race;
    private final Route route;
    private final Car car;
    private final RaceService raceService;
    private final NPCRaceService otherRacersRaceSerivce;
    private int fuelStopsPassed = 1;
    @FXML
    public GridPane background;
    @FXML
    public ProgressBar raceProgressBar;
    @FXML
    private Label raceNameLabel;
    @FXML
    private Label raceDetailLabel;
    @FXML
    private Label moneyLabel;
    @FXML
    private Label speedLabel;
    @FXML
    private Label fuelLabel;
    @FXML
    private Label timeLabel;
    @FXML
    private Label timeLeftLabel;
    @FXML
    private Button yesButton;
    @FXML
    private Button noButton;
    @FXML
    private Label distanceLabel;
    @FXML
    private Label notificationLabel;
    @FXML
    private Label detailLabel;

    public RaceController(RaceManager raceManager, Race race, Route route, Car car) {
        super(raceManager);
        this.otherRacersRaceSerivce = new NPCRaceService(raceManager, race, route);
        this.raceService = new RaceService(raceManager, race, route, car, this);
        backgroundImage = race.getImageURL();
        this.race = race;
        this.route = route;
        this.car = car;
    }

    public void initialize() throws InterruptedException {
        background.setStyle(String.format("-fx-background-image: url('%s');", backgroundImage));
        raceNameLabel.setText(String.format("%s, %s", race.getName(), route.getName()));
        raceDetailLabel.setText(String.format("%s terrain", NameService.capitalize(route.getTerrainName())));
        speedLabel.setText(String.format("Speed: %skm/h", car.getSpeed()));
        moneyLabel.setText(String.format("Money: $%,d", getRaceManager().getMoney()));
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
    public NPCRaceService getOtherRaceService() {
        return otherRacersRaceSerivce;
    }

    @Override
    public void onDistanceUpdate(double distanceProgress) {
        raceProgressBar.setProgress(distanceProgress/route.getDistance());
        distanceLabel.setText(String.format("%,dkm travelled out of %,dkm", (int) distanceProgress, route.getDistance()));
    }

    @Override
    public void onFuelChange(double newFuelLevel) {
        fuelLabel.setText(String.format("Fuel: %.1fkm remaining", newFuelLevel));
    }

    @Override
    public void onTimePassed(int timePassed) {
        timeLabel.setText(String.format("Time Passed: %d:%02d hours%n", timePassed / 60, timePassed % 60));
        timeLeftLabel.setText(String.format("Time Left: %d:%02d hours%n", race.getDuration() - (timePassed / 60), (race.getDuration() * 60 - timePassed) % 60));
    }

    @Override
    public void noFuel() {
        notificationLabel.setText("You have run out of Fuel!\nUnfortunately, you cannot complete this race...");
        notificationLabel.setVisible(true);
        fuelLabel.setText("Fuel: empty!");
    }

    @Override
    public void askForRefuel(double distanceProgress) {
        showNotifications();
        if (fuelStopsPassed < route.getFuelStops()) {
            notificationLabel.setText(String.format("A fuel stop!\nThe next fuel stop is %.1fkm away... Would you like to fuel up now?", 350 - (distanceProgress % 350)));
        } else {
            notificationLabel.setText("A fuel stop!\nThis is the last fuel stop on this route... Would you like to fuel up now?");
        }
        detailLabel.setText("Fuel up [ Cost: $50\tTime: 18 minutes ]");
        yesButton.setText("Fill me up!");
        yesButton.setOnAction(event -> {
            getRaceService().refuel();
            moneyLabel.setText(String.format("Money: $%,d", getRaceManager().getMoney()));
            hideNotifications();
        });
        noButton.setText("No thanks");
        noButton.setOnAction(event -> {
            getRaceService().noAction();
            hideNotifications();
        });
        fuelStopsPassed++;
    }

    @Override
    public void notifyNoFuel() {
        showNotifications();
        noButton.setVisible(false);
        detailLabel.setVisible(false);
        notificationLabel.setText("You have run out of Fuel!\nUnfortunately, you cannot complete this race...");
        fuelLabel.setText("Fuel: empty!");
        yesButton.setText("See results");
        yesButton.setOnAction(event -> {getRaceManager().onRaceComplete(race, route, "You ran out of Fuel, and had to forfeit the race.");});
    }

    @Override
    public void carBreaksDown() {
        showNotifications();
        notificationLabel.setText("""
                Uh Oh! Your car broke down...
                You can pay for repairs and continue racing, or you can forfeit this race.""");
        detailLabel.setText("Repairs [ Cost: $500\tTime: 30 minutes ]");
        noButton.setText("Give up");
        noButton.setOnAction(event -> {
            raceService.dontFixCar();
            getRaceManager().onRaceComplete(race, route, "You forfeited this race because you chose not to fix your car after it broke down.");});
        yesButton.setText("Fix my car");
        yesButton.setOnAction(event -> {
            getRaceService().fixCar();
            moneyLabel.setText(String.format("Money: $%,d", getRaceManager().getMoney()));
            hideNotifications();
        });

    }

    @Override
    public void insufficientFunds(String cause) {
        showNotifications();
        switch (cause) {
            case "break":
                notificationLabel.setText("You don't have enough money to repair you car...\nSorry, you have to forfeit this race.");
                noButton.setVisible(false);
                detailLabel.setVisible(false);
                yesButton.setText("OK");
                yesButton.setOnAction(event -> {getRaceManager().onRaceComplete(race, route,
                            "You forfeited this race because you couldn't afford to fix your car after it broke down.");});
                break;
            case "fuel":
                notificationLabel.setText("You don't have enough money to refuel your car...");
                noButton.setVisible(false);
                detailLabel.setVisible(false);
                yesButton.setText("OK");
                yesButton.setOnAction(event -> {raceService.noAction();});
            }
        }


    @Override
    public void travellerAppears() {
        showNotifications();
        notificationLabel.setText("A hitcher hiker has appeared! They'll pay you $100 to take them with you, but will cause a delay of 30 minutes...");
        detailLabel.setText("Take Hitch Hiker [ Gain: $100\tLose: 30 minutes ]");
        noButton.setText("Leave them");
        noButton.setOnAction(event -> {
            raceService.noAction();
            hideNotifications();
        });
        yesButton.setText("Take them");
        yesButton.setOnAction(event -> {
            raceService.takeTraveller();
            moneyLabel.setText(String.format("Money: $%,d", getRaceManager().getMoney()));
            hideNotifications();});
    }

    @Override
    public void badWeatherEvent() {
        showNotifications();
        noButton.setVisible(false);
        detailLabel.setVisible(false);
        notificationLabel.setText("""
                Terrible weather has affected your route.
                You and all other cars on this route must retire""");
        yesButton.setText("OK");
        yesButton.setOnAction(event -> {getRaceManager().onRaceComplete(race, route, "There was a terrible storm that affected your route, so you had to retire form the race");});
    }

    @Override
    public void showStartMessage(int speed) {
        showNotifications();
        noButton.setVisible(false);
        notificationLabel.setText(String.format("Because this route is %s, you cannot drive at full speed.\nYour car's handling can mitigate this."
                , route.getTerrainName(), NameService.uncapitalize(car.getHandling())));
        detailLabel.setText(String.format("[ Top Speed: %s km/hr ]", speed));
        yesButton.setText("OK");
        yesButton.setOnAction(event -> {
            raceService.noAction();
            hideNotifications();});
    }

    @Override
    public void onRaceEnded() {
        raceProgressBar.setProgress(1);
        distanceLabel.setText(String.format("%1$skm travelled out of %1$skm", route.getDistance()));
        yesButton.setVisible(true);
        yesButton.setText("See results");
        //in future will automatically open race end stat screen
        yesButton.setOnAction(event -> {getRaceManager().onRaceComplete(race, route, "");});
    }

    private void hideNotifications() {
        yesButton.setVisible(false);
        noButton.setVisible(false);
        notificationLabel.setVisible(false);
        detailLabel.setVisible(false);
    }

    private void showNotifications() {
        notificationLabel.setVisible(true);
        detailLabel.setVisible(true);
        yesButton.setVisible(true);
        noButton.setVisible(true);
    }

}
