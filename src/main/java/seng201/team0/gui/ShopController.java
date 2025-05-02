package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.NameService;

import java.util.List;

public class ShopController extends ScreenController {

    @FXML
    private Button backButton;
    @FXML
    private ListView<Part> partList;
    @FXML
    private ListView<Car> carList;
    @FXML
    private TabPane tabPane;
    @FXML
    private Tab carTab;
    @FXML
    private Tab partTab;
    @FXML
    private Label itemNameLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private Label descLabel;
    @FXML
    private Label trait1Label;
    @FXML
    private Label trait2Label;
    @FXML
    private Label trait3Label;
    @FXML
    private Label trait4Label;


    public ShopController(RaceManager raceManager) { super(raceManager); }

    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    public void updatePartStats(List<Part> parts, int partIndex) {
        Part part = parts.get(partIndex);
        itemNameLabel.setText(part.getName());
        priceLabel.setText(String.format("$%,d", part.getCost()));
        descLabel.setText(part.getDescription());
        trait1Label.setText(String.format("Improves: %s", NameService.capitalize(part.getPartFeature())));
        trait2Label.setText("");
        trait3Label.setText(String.format("Scale of Enhancement: %d", (int) part.getImprovingValue()));
        trait4Label.setText("");
    }

    public void updateCarStats(List<Car> cars, int carIndex) {
        itemNameLabel.setText(cars.get(carIndex).getName());
        priceLabel.setText(String.format("$%,d", cars.get(carIndex).getCost()));
        descLabel.setText(cars.get(carIndex).getDescription());
        trait1Label.setText(String.format("Top Speed: %skm/hr", cars.get(carIndex).getSpeed()));
        trait2Label.setText(String.format("Handling: %s", cars.get(carIndex).getHandling()));
        trait3Label.setText(String.format("Fuel Economy: %skm/tank", cars.get(carIndex).getFuelEconomy()));
        trait4Label.setText(String.format("Reliability: %s", cars.get(carIndex).getReliabilityString()));
    }

    public void initialize() {
        backButton.setOnAction(event -> onBackClicked());

        /**
         * This ListView Initialisation authored by seng201 teaching team & Hannah
         */
        tabPane.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {

        });
        partTab.setContent(partList);
        carTab.setContent(carList);
        // Initializing the ListView

        partList.setCellFactory(new PartCellFactory());
        partList.setItems(FXCollections.observableArrayList(getRaceManager().getDefaultParts()));
        carList.setCellFactory(new CarCellFactory());
        carList.setItems(FXCollections.observableArrayList(getRaceManager().getDefaultCars()));

        // Handling user input with ListViews
        // By default a user can only select one item, though we can allow multiple with
        partList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        carList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        // Add a listener that runs when the selection changes (and just prints it for now)
        carList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            updateCarStats(getRaceManager().getDefaultCars(), carList.getSelectionModel().getSelectedIndices().getFirst());
        });
        partList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Part>) r -> {
            updatePartStats(getRaceManager().getDefaultParts(), partList.getSelectionModel().getSelectedIndices().getFirst());
        });


    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/ShopScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop";
    }
}
