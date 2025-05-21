package seng201.team0.gui;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;
import seng201.team0.services.UpgradesService;
import java.util.List;

/**
 * The controller class for the CarSetupScreen, manages the different elements of the screen and links it with necessary behaviours
 * Also links actions to shop and car service features such as installing parts
 *
 * @author Hannah and Katelyn
 */
public class GarageController extends ScreenController {
    /// FXML features of the garage
    @FXML
    private Button backButton;
    @FXML
    private Label carNameLabel;
    @FXML
    private Label speedLabel;
    @FXML
    private Label handlingLabel;
    @FXML
    private Label fuelLabel;
    @FXML
    private Label reliabilityLabel;
    @FXML
    private Label statusLabel;
    @FXML
    private Label upgradesLabel;
    @FXML
    private Button ownedCar1;
    @FXML
    private Button ownedCar2;
    @FXML
    private Button ownedCar3;
    @FXML
    private Button ownedCar4;
    @FXML
    private Button ownedCar5;
    @FXML
    private Button upgradeCar;
    @FXML
    private Button RaceWithCar;
    @FXML
    private Button raceCarButton;
    @FXML
    private Button part1;
    @FXML
    private Button part2;
    @FXML
    private Button part3;
    @FXML
    private Button part4;
    @FXML
    private Label part1OwnedLabel;
    @FXML
    private Label part2OwnedLabel;
    @FXML
    private Label part3OwnedLabel;
    @FXML
    private Label part4OwnedLabel;

    ///selectedCar - the most recently clicked car
    private Car selectedCar;
    /// selectedPart - the most recently clicked part
    private Part selectedPart;
    /// selectedRaceCar - the car chosen by player or default as the car they will race with
    private static Car selectedRaceCar;
    /**
     * ownedCarsButtons, partsButtons:
     * lists of related buttons for easier access when implementing button actions
     */
    private List<Button> ownedCarsButtons;
    private List<Button> partButtons;

    /**
     * upgradesService - a new instance of the UpgradesService Class used to determine if an attempted upgrade is valid*/
    private final UpgradesService upgradesService = new UpgradesService();


    /**
     * onBackClicked() asks race manager to prepare and set up the main screen
     */
    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    /**
     * onCarButtonClicked() sets selectedCar as the car clicked
     * calls updateStats() with the selected car
     * sets the background colour of the selected car button to pink for better visibility
     * sets the non-selected car buttons to have a default background colour
     *
     * @param carIndex - the index of the car that is clicked
     * @author Katelyn
     */
    public void onCarButtonClicked(int carIndex) { /*tut 2 */
        selectedCar = ShopService.getOwnedCars().get(carIndex);
        updateCarStats(selectedCar);
        for(int i = 0; i < ownedCarsButtons.size(); i++) {
            if(i == carIndex) {
                ownedCarsButtons.get(i).setStyle("-fx-background-color: yellowgreen;");
            } else {
                ownedCarsButtons.get(i).setStyle("-fx-background-color: lightgrey;");
            }
            raceCarButton.setStyle("-fx-background-color: lightgrey;");
        }
    }

    /**
     * onPartButtonClicked() sets the selectedPart  as the part clicked
     * calls updatePartStats() with the selected part
     * sets the background colour of the selected part button to pink for better visibility
     * sets the non-selected part buttons to have a default background colour
     * @param partIndex - the index of the part that is clicked
     * @author Katelyn
     */
    public void onPartButtonClicked(int partIndex) {
        selectedPart = ShopService.getAllParts().get(partIndex);
        updatePartStats(selectedPart);
        for(int i = 0; i < partButtons.size(); i++) {
            if(i == partIndex) {
                partButtons.get(i).setStyle("-fx-background-color: yellowgreen;");
            } else {
                partButtons.get(i).setStyle("-fx-background-color: lightgrey;");
            }
        }
    }

    /**
     * updateCarStats() updates the screen with the selected car's stats
     * sets the carNameLabel text to display the selected car's name
     * sets the speedLabel text to display the selected car's top speed
     * sets the handlingLabel text to display the selected car's handling
     * sets the fuelLabel text to display the selected car's fuel economy
     * sets the reliabilityLabel text to display the selected car's reliability
     * sets the upgradesLabel text to display the selected car's upgrades
     *
     * @param car - the currently selected car
     */
    public void updateCarStats(Car car) {
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
        upgradesLabel.setText(String.format("Upgrades installed: %s", car.getUpgrades()));
        statusLabel.setText(String.format("Status: %s", car.getBroken() ? "Broken" : "Functional"));
        if (selectedCar.getBroken()) {
            RaceWithCar.setText("Repair? [$500]");
            RaceWithCar.setOnAction(event -> onRepairRequested(car));
        } else {
            RaceWithCar.setText("Race with this car");
            RaceWithCar.setOnAction(event -> {onRaceWithCarClicked();});
        }
    }

    /**
     * updatePartStats() updates the screen with the selected part's stats
     * sets the carNameLabel text to display the selected part's name
     * sets the speedLabel text to display the selected part's part feature
     * sets the handlingLabel text to display the selected part's part feature
     * sets the fuelLabel text to display the selected part's description
     * sets the reliabilityLabel text to display the amount of the selected part that is owned by the player
     * sets the upgradesLabel text to nothing
     *
     * @param part - the currently selected part
     */
    public void updatePartStats(Part part) {
        carNameLabel.setText(part.getName());
        speedLabel.setText(String.format("This part will improve your car's %s",part.getPartFeature()));
        handlingLabel.setText(String.format("improves %s",part.getPartFeature()));
        fuelLabel.setText(String.format(" %s", part.getDescription()));
        reliabilityLabel.setText(String.format("You own %s of these", part.getAmountOwned()));
        upgradesLabel.setText("");
    }
    /**
     * Constructs the controller and links it with the race manager
     *
     * @param raceManager - the games hub of player and game flow information
     */
    public GarageController(RaceManager raceManager) {super(raceManager);}

    /**
     * initialize() groups related buttons together and links buttons to their behaviours, sets up listeners
     * calls updatePartOwnedLabels() to display the amount of each part that is owned
     * calls updateOwnedCarButtons() to display up the owned car in the garage
     * calls updatePartButtons() to display the parts in the garage
     * sets the selected race car to be the first car that was purchased by default
     * calls onCarButtonClicked() with an index of 0 to update the screen with the selected car as the first owned car
     * @author Katelyn
     */
    public void initialize() {
        backButton.setOnAction(event -> onBackClicked());
        ownedCarsButtons = List.of(ownedCar1, ownedCar2, ownedCar3, ownedCar4, ownedCar5);
        for (int i = 0; i < ownedCarsButtons.size(); i++) {
            int buttonIndex = i;
            ownedCarsButtons.get(i).setOnAction(event -> onCarButtonClicked(buttonIndex));
        }
        partButtons = List.of(part1, part2, part3, part4);
        for (int i = 0; i < partButtons.size(); i++) {
            int buttonIndex = i;
            partButtons.get(i).setOnAction(event -> onPartButtonClicked(buttonIndex));
        }
        updatePartOwnedLabels();
        updateOwnedCarButtons();
        updatePartButtons();
        selectedRaceCar = ShopService.getOwnedCars().getFirst();
        setSelectedRaceCar(selectedRaceCar);
        onCarButtonClicked(0);
        upgradeCar.setOnAction(event -> onUpgradeCarClicked());
    }

    /**
     *
     */
    private void onRepairRequested(Car car) {
        if (ShopService.getMoney() < 500) {
            RaceWithCar.setStyle("-fx-background-color: indianred;");
            upgradesLabel.setText("insufficient funds!");
        } else {
            ShopService.setMoney(ShopService.getMoney() - 500);
            updateCarStats(car);
            car.setBroken(false);
        }
    }


    /**
     * updatePartButtons() sets the part buttons to display the images of each of the parts
     * the button for a part will be disabled until the player owns at least one of that part
     *
     * @author Katelyn
     */
    public void updatePartButtons(){
        ObservableList<Part> parts = ShopService.getAllParts();
        for(int i = 0; i < partButtons.size(); i++) {
            Button partButton = partButtons.get(i);
            if(i < parts.size()) {
                Part part = parts.get(i);

                ImageView imageView = new ImageView(part.getImageURL());
                imageView.setPreserveRatio(true);
                imageView.setFitWidth(60);
                imageView.setFitHeight(57);

                VBox vbox = new VBox(imageView);
                vbox.setAlignment(Pos.CENTER);
                vbox.setSpacing(5);

                partButton.setGraphic(vbox);
                partButton.setDisable(false);

            } else {
                partButton.setGraphic(null);
                partButton.setDisable(true);
            }
            if(!ShopService.getOwnedParts().contains(parts.get(i))) {
                partButton.setDisable(true);
                partButton.setStyle("-fx-background-color: lightgrey;");
            }
        }
    }

    /**
     * updatePartOwnedLabels() sets the ownedPartLabels to display the amount of each part that the player owns
     * part1OwnedLabel is set to display the amount of Suspension parts that the player owns
     * part2OwnedLabel is set to display the amount of Fuel Tank parts that the player owns
     * part3OwnedLabel is set to display the amount of Turbo Boost parts that the player owns
     * part4OwnedLabel is set to display the amount of Tires parts that the player owns
     *
     * @author Katelyn
     */
    public void updatePartOwnedLabels() {
        part1OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().getFirst().getAmountOwned()));
        part2OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(1).getAmountOwned()));
        part3OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(2).getAmountOwned()));
        part4OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(3).getAmountOwned()));
    }

    /**
     * updateOwnedCarButtons() sets the owned car buttons to display the images of the owned cars and enabled
     * if the number of owned cars is less than the number of buttons, the remaining buttons are set to have no image and disabled
     *
     * @author Katelyn
     */
    public void updateOwnedCarButtons(){
        ObservableList<Car> ownedCars = ShopService.getOwnedCars();
        for(int i = 0; i < ownedCarsButtons.size(); i++) {
            Button carButton = ownedCarsButtons.get(i);
            if(i < ownedCars.size()) {
                Car ownedCar = ownedCars.get(i);

                ImageView imageView = new ImageView(ownedCar.getImage());
                imageView.setPreserveRatio(true);
                imageView.setFitWidth(60);
                imageView.setFitHeight(57);

                VBox vbox = new VBox(imageView);
                vbox.setAlignment(Pos.CENTER);
                vbox.setSpacing(5);

                carButton.setGraphic(vbox);
                carButton.setDisable(false);

            } else {
                carButton.setGraphic(null);
                carButton.setDisable(true);
            }
        }
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/GarageScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Garage";
    }

    /**
     * onUpgradeCarClicked() calls upgradesService.upgrade() to upgrade the selected car using the selected part if the following conditions are met:
     * the selected car is not null
     * ownedParts contains the selected part
     * if upgrade returns a true value, the car has been upgraded and the screen is refreshed
     * else if upgrade returns a false value and a true handling error, the upgradesLabel's text is set to "Car already has max handling"
     * else the upgradesLabel's text is set to inform the user that the car feature that they are attempting to upgrade is already at it's max value
     * if the selected car is null or the ownedParts list does not contain any of the selected part, the upgradesLabel's text is set to "You don't own any of this part"
     * @author Katelyn
     */
    public void onUpgradeCarClicked() {
        if (selectedCar != null && ShopService.getOwnedParts().contains(selectedPart)) { // move to car or upgradesService
            upgradesService.upgrade(selectedCar, selectedPart);
            if (upgradesService.getUpgraded()) {
                updatePartOwnedLabels();
                updateCarStats(selectedCar);
            } else if (upgradesService.getHandlingError()){
                upgradesLabel.setText("Car already has max handling");
            } else {
                upgradesLabel.setText(String.format("This car already has max %s", selectedPart.getPartFeature()));
            }
            updatePartOwnedLabels();
            updatePartButtons();
        } else {
            upgradesLabel.setText("You don't own any of this part");
        }
    }

    /**
     * onRaceWithCarClicked() calls setSelectedRaceCar to set the selected car as the selected race car
     */
    public void onRaceWithCarClicked() {
        selectedRaceCar = selectedCar;
        setSelectedRaceCar(selectedRaceCar);
    }

    /**
     * setSelectedRaceCar() sets the selected car as the race car
     * uses an image view  and a vbox to display the race car's image on the raceCarButton
     *
     * @param car - selected car
     * @author Katelyn
     */
    public void setSelectedRaceCar(Car car){
        ImageView imageView = new ImageView(car.getImage());
        imageView.setPreserveRatio(true);
        imageView.setFitWidth(60);
        imageView.setFitHeight(57);

        VBox vbox = new VBox(imageView);
        vbox.setAlignment(Pos.CENTER);
        vbox.setSpacing(5);

        raceCarButton.setGraphic(vbox);
        raceCarButton.setDisable(false);

        selectedRaceCar = car;
        getRaceManager().setRaceCar(selectedRaceCar);
    }
    /**
     * OnRaceCarClicked() calls updateCarStats() with the currently selected car / race car
     */
    public void OnRaceCarClicked() {
        raceCarButton.setStyle("-fx-background-color: yellowgreen;");
        for (Button button : ownedCarsButtons) {
            button.setStyle("-fx-background-color: lightgrey;");
        }
        updateCarStats(selectedRaceCar);}

}
