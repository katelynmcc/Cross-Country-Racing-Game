package seng201.team0.gui;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;
import seng201.team0.services.UpgradesService;

import java.util.List;
import java.util.Objects;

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
    public Label carNameLabel; public Label speedLabel; public Label handlingLabel; public Label fuelLabel; public Label reliabilityLabel; public Label upgradesLabel;
    public Button ownedCar1; public Button ownedCar2; public Button ownedCar3; public Button ownedCar4; public Button ownedCar5;
    public Button upgradeCar; public Button RaceWithCar; public Button raceCarButton;
    public Button part1; public Button part2; public Button part3; public Button part4;
    public Label part1OwnedLabel; public Label part2OwnedLabel; public Label part3OwnedLabel; public Label part4OwnedLabel;

    /**
     * selectedCar - the most recently clicked car
     * selectedPart - the most recently clicked part
     * selectedRaceCar - the car chosen by player or default as the car they will race with
     */
    public Car selectedCar; public Part selectedPart; private static Car selectedRaceCar;
    /**
     * ownedCarsButtons, partsButtons:
     * lists of related buttons for easier access when implementing button actions
     */
    private List<Button> ownedCarsButtons;
    private List<Button> partButtons;


    private UpgradesService upgradesService = new UpgradesService();


    /**
     * onBackClicked() asks race manager to prepare and set up the main screen
     */
    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    /**
     * onCarButtonClicked()
     *
     * @param carIndex
     */
    public void onCarButtonClicked(int carIndex) { /*tut 2 */
        selectedCar = ShopService.getOwnedCars().get(carIndex);
        updateCarStats(selectedCar);
        for(int i = 0; i < ownedCarsButtons.size(); i++) {
            if(i == carIndex) {
                ownedCarsButtons.get(i).setStyle("-fx-background-color: pink;");
            } else {
                ownedCarsButtons.get(i).setStyle("");
            }
        }
    }

    public void onPartButtonClicked(int partIndex) { /*sets selected part to pink*/
        selectedPart = ShopService.getAllParts().get(partIndex);
        updatePartStats(selectedPart);
        for(int i = 0; i < partButtons.size(); i++) {
            if(i == partIndex) {
                partButtons.get(i).setStyle("-fx-background-color: pink;");
            } else {
                partButtons.get(i).setStyle("");
            }
        }
    }

    public void updateCarStats(Car car) { /*updates car stats*/
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
        upgradesLabel.setText(String.format("Upgrades installed: %s", car.getUpgrades()));
    }//move


    public void updatePartStats(Part part) { /*updates part stats*/
        carNameLabel.setText(part.getName());
        speedLabel.setText(String.format("This part will improve your car's %s",part.getPartFeature()));
        handlingLabel.setText(String.format("improves %s",part.getPartFeature()));
        fuelLabel.setText(String.format(" %s", part.getDescription()));
        reliabilityLabel.setText(String.format("You own %s of these", part.getAmountOwned()));
        upgradesLabel.setText("");
    }

    public GarageController(RaceManager raceManager) {super(raceManager);}

    public void initialize() { /* modelled off tutorial 2*/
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
        selectedRaceCar = ShopService.getOwnedCars().getFirst(); /*sets default race car to first owned car so that race can be opened without opening garage first*/
        setSelectedRaceCar(selectedRaceCar);
        onCarButtonClicked(0);

    }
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
            }
        }
    }
    public void updatePartOwnedLabels() { /*sets labels to show how many of a part is owned*/
        part1OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().getFirst().getAmountOwned()));
        part2OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(1).getAmountOwned()));
        part3OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(2).getAmountOwned()));
        part4OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(3).getAmountOwned()));
    }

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
    /*upgrades car if part owned and not used*/
    public void onUpgradeCarClicked() {
        if (selectedCar != null && ShopService.getOwnedParts().contains(selectedPart)) { // move to car or upgradesService
            upgradesService.upgrade(selectedCar, selectedPart);
            if (upgradesService.getUpgraded()) {
                onCarButtonClicked(ShopService.getOwnedCars().indexOf(selectedCar));
            } else if (upgradesService.getHandlingError()){
                upgradesLabel.setText("Car already has max handling");
            } else {
                upgradesLabel.setText(String.format("This car already has max %s", selectedPart.getPartFeature()));
            }
            updatePartOwnedLabels();
        } else {
            upgradesLabel.setText("You don't own any of this part");
        }
    }
    public void onRaceWithCarClicked() {
        selectedRaceCar = selectedCar;
        setSelectedRaceCar(selectedRaceCar);
    }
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
    public void OnRaceCarClicked() {
        updateCarStats(selectedRaceCar);
    }

}
