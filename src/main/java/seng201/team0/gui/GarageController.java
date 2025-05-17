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

import java.util.List;
import java.util.Objects;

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
    public Car selectedCar;
    public Part selectedPart;
    private List<Button> ownedCarsButtons;
    private List<Button> partButtons;
    private static Car selectedRaceCar;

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
        speedLabel.setText(String.format("Speed: %skm/hr, %b, %s", car.getSpeed(), car.isUpgradable(), car.getSpeedIndex()));
        handlingLabel.setText(String.format("Hand: %s, %b, %s", car.getHandling(), car.isUpgradable(), car.getHandlingIndex()));
        fuelLabel.setText(String.format("Fuel %skm/tank, %b, %s", car.getFuelEconomy(), car.isUpgradable(), car.getFuelIndex()));
        reliabilityLabel.setText(String.format("R: %s, %b, %s", car.getReliabilityString(), car.isUpgradable(), car.getReliabilityIndex()));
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
        updatePartButtons();
        selectedRaceCar = ShopService.getOwnedCars().getFirst(); /*sets default race car to first owned car so that race can be opened without opening garage first*/
        setSelectedRaceCar(selectedRaceCar);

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

                Label nameLabel = new Label(part.getName());
                nameLabel.setWrapText(true);
                nameLabel.setMaxWidth(100);
                nameLabel.setAlignment(Pos.CENTER);
                nameLabel.setTextAlignment(TextAlignment.CENTER);

                VBox vbox = new VBox(imageView, nameLabel);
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

                Label nameLabel = new Label(ownedCar.getName());
                nameLabel.setWrapText(true);
                nameLabel.setMaxWidth(100);
                nameLabel.setAlignment(Pos.CENTER);
                nameLabel.setTextAlignment(TextAlignment.CENTER);

                VBox vbox = new VBox(imageView, nameLabel);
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
        if (selectedCar != null) {
            upgrade(selectedCar, selectedPart);
            if (selectedCar.isUpgradable()) {
                selectedCar.addUpgrade(String.valueOf(selectedPart.getName()));
                selectedPart.use();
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
        selectedRaceCar = car;
        raceCarButton.setText(selectedRaceCar.getName());
        getRaceManager().setRaceCar(selectedRaceCar);
    }
    public void OnRaceCarClicked() {
        updateCarStats(selectedRaceCar);
    }
    public void upgrade(Car car, Part part){ /*upgrades car*/
        String feature = part.getPartFeature();
        if (car.isUpgradable()) {
            switch (feature) {
                case "fuel economy":
                    if (!car.getFuelIsMax()){
                        car.setFuelEconomy(car.getFuelIndex() + 1);
                    }
                    break;
                case "top speed":
                    if (!car.getSpeedIsMax()) {
                        car.setSpeed(car.getSpeedIndex() + 1);
                    }
                    break;
                case "handling":
                    if (!car.getHandlingIsMax()) {
                        car.setHandling(car.getHandlingIndex() + 1);
                    }
                    break;
                case "reliability":
                    if (!car.getReliabilityIsMax()){
                        String prevReliability = car.getReliabilityString();
                        car.setReliability(car.getReliabilityIndex() + 1);
                        if(Objects.equals(car.getReliabilityString(), prevReliability)) {
                            car.setReliability(car.getReliabilityIndex() + 1);

                        }
                        System.out.println(car.getReliabilityString());
                        System.out.println(prevReliability);
                    }
                    break;

            }
        } else {
            upgradesLabel.setText(String.format("This car already has max %s", part.getPartFeature()));
    }
        upgradesLabel.setText(String.format("Upgrades installed: %s", car.getUpgrades()));
}}
