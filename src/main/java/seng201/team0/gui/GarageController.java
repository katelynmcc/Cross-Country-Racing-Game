package seng201.team0.gui;

import javafx.collections.ListChangeListener;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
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
    private Button backButton;
    private List<Button> ownedCarButtons;

    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    public GarageController(RaceManager raceManager) {super(raceManager);}

    public void initialize() { /* put the owned cars on the buttons*/
        backButton.setOnAction(event -> onBackClicked());
        ownedCarButtons = List.of(ownedCar1, ownedCar2, ownedCar3, ownedCar4, ownedCar5);
        updateOwnedCarButtons();
        ShopService.getOwnedCars().addListener((ListChangeListener<Car>) change -> updateOwnedCarButtons());
    }
    public void updateOwnedCarButtons(){
        ObservableList<Car> ownedCars = ShopService.getOwnedCars();
        for(int i = 0; i < ownedCarButtons.size(); i++) {
            if(i < ownedCars.size()) {
                ownedCarButtons.get(i).setText(ownedCars.get(i).getName());
                ownedCarButtons.get(i).setDisable(false);
            }else {
                ownedCarButtons.get(i).setText("");
                ownedCarButtons.get(i).setDisable(true);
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

    public void onOwnedCar1Clicked(ActionEvent actionEvent) {
    }

    public void onOwnedCar2Clicked(ActionEvent actionEvent) {
    }

    public void onOwnedCar3Clicked(ActionEvent actionEvent) {
    }

    public void onOwnedCar4Clicked(ActionEvent actionEvent) {
    }

    public void onOwnedCar5Clicked(ActionEvent actionEvent) {
    }
}
