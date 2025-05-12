package seng201.team0.gui;

import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;

import java.util.List;

public class GarageController extends ScreenController {
    @FXML
    public Label carNameLabel;
    @FXML
    public Label speedLabel;
    @FXML
    public Label handlingLabel;
    @FXML
    public Label fuelLabel;
    @FXML
    public Label reliabilityLabel;
    @FXML
    public Button buyButton;
    @FXML
    public Button buyButton1;
    @FXML
    public Button ownedCar1;
    @FXML
    public Button ownedCar2;
    @FXML
    public Button ownedCar3;
    @FXML
    public Button ownedCar4;
    @FXML
    public Button ownedCar5;
    @FXML
    public Button upgradeCar;
    @FXML
    public Button RaceWithCar;
    @FXML
    public Button raceCarButton;
    @FXML
    public Button part1;
    public Button part2;
    @FXML
    public Button part3;
    @FXML
    public Button part4;
    @FXML
    public Label part1OwnedLabel;
    @FXML
    public Label part2OwnedLabel;
    @FXML
    public Label part3OwnedLabel;
    @FXML
    public Label part4OwnedLabel;
    @FXML
    public Label upgradesLabel;
    @FXML
    private Button backButton;
    private int carIndex;
    private Car selectedCar;
    private Part selectedPart;
    private List<Button> ownedCarsButtons;
    private List<Button> partButtons;
    private static Car selectedRaceCar;
    private boolean upgradeable = true;

    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }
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
    }
    public void updatePartStats(Part part) { /*updates part stats*/
        carNameLabel.setText(part.getName());
        speedLabel.setText(String.format("This part will improve your car's %s",part.getPartFeature()));
        handlingLabel.setText(String.format("improves %s by %s",part.getPartFeature(), part.getImprovingValue()));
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
        selectedRaceCar = ShopService.getOwnedCars().getFirst(); /*sets default racecar to first owned car so that race can be opened without opening garage first*/
        setSelectedRaceCar(selectedRaceCar);

    }
    public void updateOwnedCarButtons(){
        ObservableList<Car> ownedCars = ShopService.getOwnedCars();
        for(int i = 0; i < ownedCarsButtons.size(); i++) {
            if(i < ownedCars.size()) {
                ownedCarsButtons.get(i).setText(ownedCars.get(i).getName());
                ownedCarsButtons.get(i).setDisable(false);
            } else {
                ownedCarsButtons.get(i).setText("");
                ownedCarsButtons.get(i).setDisable(true);
            }
        }
    }
    public void updatePartOwnedLabels() { /*sets labels to show how many of a part is owned*/
        part1OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().getFirst().getAmountOwned()));
        part2OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(1).getAmountOwned()));
        part3OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(2).getAmountOwned()));
        part4OwnedLabel.setText(String.format("Owned: %s", ShopService.getAllParts().get(3).getAmountOwned()));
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
        if (ShopService.getOwnedParts().contains(selectedPart)) {
            upgrade(selectedCar, selectedPart);
            if (upgradeable) {
                selectedCar.addUpgrade(String.valueOf(selectedPart.getName()));
                selectedPart.use();
            }

            updatePartOwnedLabels();
        } else {
            upgradesLabel.setText("You don't own any of this part");
        }

    }
    /*race car*/
    public static Car getSelectedRaceCar() {
        return selectedRaceCar;
    }

    public void onRaceWithCarClicked() {
        selectedRaceCar = selectedCar;
        setSelectedRaceCar(selectedRaceCar);
    }
    public void setSelectedRaceCar(Car car){
        selectedRaceCar = car;
        raceCarButton.setText(selectedRaceCar.getName());
    }
    public void OnRaceCarClicked() {
        updateCarStats(selectedRaceCar);
    }
    public void upgrade(Car car, Part part){ /*upgrades car*/
        upgradeable = true;
        if (part.getPartFeature() == "fuel economy" && !Car.getFuelIsMax()){
            car.setFuelEconomy((int) (car.getFuelEconomy() + part.getImprovingValue()));
        } else if (part.getPartFeature() == "top speed" && !Car.getSpeedIsMax()) {
            car.setSpeed((int) (car.getSpeed() + part.getImprovingValue()));
        } else if (part.getPartFeature() == "handling" && !Car.getHandlingIsMax()) {
            car.setHandling((int) (car.getHandlingIndex() + part.getImprovingValue()));
        } else {
            upgradesLabel.setText(String.format("This car already has max %s", part.getPartFeature()));
            upgradeable = false;
        }
    }

}
