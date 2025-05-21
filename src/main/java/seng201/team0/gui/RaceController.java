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
import seng201.team0.services.NameService;
import seng201.team0.services.RaceService;
import seng201.team0.services.ShopService;

import java.util.Objects;

/**
 * The controller class for the RaceScreen, manages the different elements of the screen and links it with necessary behaviours.
 * Is a listener to the RaceService where the player race logic takes place.
 *
 * @author Hannah
 */
public class RaceController extends ScreenController implements RaceListener{
    /// url of the image associated with the race the player is competing in, will become the screen background
    private final String backgroundImage;
    /// the race the player is competing in
    private final Race race;
    /// the route the player is on
    private final Route route;
    ///  the car the player is racing with
    private final Car car;
    /// the service that runs the race logic
    private final RaceService raceService;
    /// the number of fuel stops passed, is used to determine when the player has reached the final fuel stop
    private int fuelStopsPassed = 1;
    /// fxml elements of the screen
    @FXML
    private GridPane background;
    @FXML
    private ProgressBar raceProgressBar;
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

    /**
     * Constructs the controller and links it with the race manager. Also receive information about the route and car
     *
     * @param raceManager - the games hub of player and game flow information
     * @param race - the race the player is competing in, used for info like duration
     * @param route - the route the player is competing on, used for details e.g. name, terrain,
     * @param car - the car that is racing, used for information such as speed
     */
    public RaceController(RaceManager raceManager, Race race, Route route, Car car) {
        super(raceManager);
        this.raceService = new RaceService(race, route, car, this);
        backgroundImage = race.getImageURL();
        this.race = race;
        this.route = route;
        this.car = car;
    }

    /**
     * sets the background image, and initial details known before the race starts.
     */
    public void initialize() {
        background.setStyle(String.format("-fx-background-image: url('%s');", backgroundImage));
        raceNameLabel.setText(String.format("%s, %s", race.getName(), route.getName()));
        raceDetailLabel.setText(String.format("%s terrain", NameService.capitalize(route.getTerrainName())));
        speedLabel.setText(String.format("Speed: %skm/h", car.getSpeed()));
        moneyLabel.setText(String.format("Money: $%,d", ShopService.getMoney()));
    }

    /**
     * updates progress bar and distance label as user progresses through race
     * a method from the listener interface
     *
     * @param distanceProgress distance the racer travelled so far
     */
    @Override
    public void onDistanceUpdate(double distanceProgress) {
        raceProgressBar.setProgress(distanceProgress/route.getDistance());
        distanceLabel.setText(String.format("%,dkm travelled out of %,dkm", (int) distanceProgress, route.getDistance()));
    }

    /**
     * updates fuel label when it changes
     * a method from the listener interface
     *
     * @param newFuelLevel the new fuel level
     */
    @Override
    public void onFuelChange(double newFuelLevel) {
        fuelLabel.setText(String.format("Fuel: %.1fkm remaining", newFuelLevel));
    }

    /**
     * updates the time trackers on the screen as race time passes
     * a method from the listener interface
     *
     * @param timePassed the amount of time that has passed in the race
     */
    @Override
    public void onTimePassed(int timePassed) {
        timeLabel.setText(String.format("Time Passed: %d:%02d hours%n", timePassed / 60, timePassed % 60));
        timeLeftLabel.setText(String.format("Time Left: %.0f:%02d hours%n", Math.floor(race.getDuration() - ((double) timePassed / 60)), (race.getDuration() * 60 - timePassed) % 60));
    }

    /**
     * alerts racer of a fuel stop and asks whether they'd like to fuel up, alongside the associated costs
     * a method from the listener interface
     *
     * @param distanceProgress distance the racer travelled so far, used to communicate the next fuelStop distance if relevant
     */
    @Override
    public void askForRefuel(double distanceProgress) {
        showNotifications();
        if (fuelStopsPassed < route.getFuelStops()) {
            notificationLabel.setText(String.format("A fuel stop!\nThe next fuel stop is %.1fkm away... Would you like to fuel up now?", 350 - (distanceProgress % 350)));
            fuelStopsPassed++;
        } else {
            notificationLabel.setText("A fuel stop!\nThis is the last fuel stop on this route... Would you like to fuel up now?");
        }
        detailLabel.setText("Fuel up [ Cost: $50\tTime: 18 minutes ]");
        yesButton.setText("Fill me up!");
        yesButton.setOnAction(event -> getRaceService().refuel());
        noButton.setText("No thanks");
        noButton.setOnAction(event -> {
            getRaceService().noAction();
            hideNotifications();
        });
        fuelStopsPassed++;
    }

    /**
     * removes fuel stop notifications
     */
    @Override
    public void refueledCar() {
        moneyLabel.setText(String.format("Money: $%,d", ShopService.getMoney()));
        hideNotifications();
    }

    /**
     * alerts player that they have run out of fuel and can't complete race.
     * a method from the listener interface
     */
    @Override
    public void notifyNoFuel() {
        showNotifications();
        noButton.setVisible(false);
        detailLabel.setVisible(false);
        notificationLabel.setText("You have run out of Fuel!\nUnfortunately, you cannot complete this race...");
        fuelLabel.setText("Fuel: empty!");
        yesButton.setText("See results");
        yesButton.setOnAction(event -> getRaceManager().onRaceComplete(race, route, "You ran out of fuel, and had to forfeit the race."));
    }

    /**
     * alerts racer that their car broke down. Gives them options to fix the car at a cost or forfeit the race
     * a method from the listener interface
     */
    @Override
    public void carBreaksDown() {
        showNotifications();
        notificationLabel.setText("""
                Uh Oh! Your car broke down...
                You can pay for repairs and continue racing, or you can forfeit this race.""");
        detailLabel.setText("Repairs [ Cost: $500\tTime: 30 minutes ]");
        noButton.setText("Give up");
        noButton.setOnAction(event -> {
            getRaceService().noAction();
            getRaceManager().onRaceComplete(race, route, "You forfeited this race because you chose not to fix your car after it broke down.");});
        yesButton.setText("Fix my car");
        yesButton.setOnAction(event -> getRaceService().fixCar());
    }

    /**
     * updates the money label and takes away notification
     */
    @Override
    public void fixedCar() {
        moneyLabel.setText(String.format("Money: $%,d", ShopService.getMoney()));
        hideNotifications();
    }

    /**
     * alerts that they do not have enough money to do something, and are unable to complete the race as a result
     * a method from the listener interface
     *
     * @param cause the reason why a player tried to spend money
     */
    @Override
    public void insufficientFunds(String cause) {
        System.out.println("insufficient funds because : " + cause);
        if (Objects.equals(cause, "break")) {
            System.out.println("made it inside if statement");
            noButton.setVisible(false);
            detailLabel.setVisible(false);
            notificationLabel.setText("You don't have enough money to repair you car...\nSorry, you have to forfeit this race.");
            yesButton.setText("OK");
            yesButton.setOnAction(event -> {
                //raceService.dontFixCar();
                getRaceManager().onRaceComplete(race, route,
                        "You forfeited this race because you couldn't afford to fix your car after it broke down.");
            });
        } else if (Objects.equals(cause, "fuel")) {
            notificationLabel.setText("You don't have enough money to refuel your car...");
            noButton.setVisible(false);
            detailLabel.setVisible(false);
            yesButton.setText("OK");
            yesButton.setOnAction(event -> raceService.noAction());
        }
    }

    /**
     * alerts the player when a stranded traveller has appeared. Gives them option to either take the traveller
     * and lose time but gain money, or do nothing.
     * a method from the listener interface
     */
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
            moneyLabel.setText(String.format("Money: $%,d", ShopService.getMoney()));
            hideNotifications();});
    }

    /**
     * alerts the player when a weather event has occurred
     * a method from the listener interface
     */
    @Override
    public void badWeatherEvent() {
        showNotifications();
        noButton.setVisible(false);
        detailLabel.setVisible(false);
        notificationLabel.setText("""
                Terrible weather has affected your route.
                You and all other cars on this route must retire""");
        yesButton.setText("OK");
        yesButton.setOnAction(event -> getRaceManager().onRaceComplete(race, route,
                "There was a terrible storm that affected your route, so you had to retire from the race"));
    }

    /**
     * alerts the player when they are racing on a route that will affect the speed at which they can drive,
     * either due to the terrain or their cars' handling
     * a method from the listener interface
     *
     * @param speed the reduced speed that the car will have to drive as
     */
    @Override
    public void showStartMessage(int speed) {
        showNotifications();
        noButton.setVisible(false);
        notificationLabel.setText(String.format("Because this route is %s, or your car does not have excellent " +
                        "handling, you cannot drive at full speed."
                , route.getTerrainName()));
        detailLabel.setText(String.format("[ New Top Speed: %s km/hr ]", speed));
        yesButton.setText("OK");
        yesButton.setOnAction(event -> {
            speedLabel.setText(String.format("Speed: %skm/h [-%skm/h]", speed, car.getSpeed() - speed));
            raceService.noAction();
            hideNotifications();});
    }

    /**
     * sets all status labels to reflect race completion, and present button to continue to the results screen
     * a method from the listener interface
     */
    @Override
    public void onRaceEnded() {
        raceProgressBar.setProgress(1);
        distanceLabel.setText(String.format("%1$skm travelled out of %1$skm", route.getDistance()));
        yesButton.setVisible(true);
        yesButton.setText("See results");
        //in future will automatically open race end stat screen
        yesButton.setOnAction(event -> getRaceManager().onRaceComplete(race, route, ""));
    }

    @Override
    public void noTimeLeft() {
        notificationLabel.setVisible(true);
        yesButton.setVisible(true);
        notificationLabel.setText("""
                You did not finish the race in the time provided.
                Maybe you picked up too many stranded travellers?""");
        yesButton.setText("OK");
        yesButton.setOnAction(event -> getRaceManager().onRaceComplete(race, route,
                "You ran out of time..."));
    }

    /**
     * method to hide all notification/event elements such as the alert box, and reaction buttons
     */
    private void hideNotifications() {
        yesButton.setVisible(false);
        noButton.setVisible(false);
        notificationLabel.setVisible(false);
        detailLabel.setVisible(false);
    }

    /**
     * method to show all notification/event elements such as the alert box, and reaction buttons
     */
    private void showNotifications() {
        notificationLabel.setVisible(true);
        detailLabel.setVisible(true);
        yesButton.setVisible(true);
        noButton.setVisible(true);
    }

    /**
     * a getter for the currently running raceService
     *
     * @return the raceService running the current race
     */
    public RaceService getRaceService() {
        return raceService;
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/RaceScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Race Screen";
    }
}
