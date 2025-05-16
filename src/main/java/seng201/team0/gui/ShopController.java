package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.NameService;
import seng201.team0.services.ShopService;

import java.util.List;

public class ShopController extends ScreenController {

    @FXML
    public Button buyButton;
    @FXML
    public Label moneyLabel;
    @FXML
    public Label fundsLabel;
    @FXML
    public Label infoLabel;
    public Button sellButton;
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
/* to keep track of what is selected*/
    private  Car selectedCar;
    private Part selectedPart;
    private int selectedCarIndex;



    public ShopController(RaceManager raceManager) { super(raceManager); }
    public void onCarClicked(List<Car> cars, int carIndex) { /* much like the CarSetUp functionality but changed the buy button to sell if it is already owned and back again if sold*/
        selectedCar = null;
        selectedPart = null;
        fundsLabel.setText("");
        selectedCar = cars.get(carIndex);
        selectedCarIndex = carIndex;
        updateCarStats(selectedCar);
        if(cars.get(carIndex).isOwned()) {
            priceLabel.setText(String.valueOf(selectedCar.getSellPrice())); /*display sell price when selling*/
            sellButton.setDisable(false);
            buyButton.setDisable(true);
        } else {
            buyButton.setDisable(false);
            sellButton.setDisable(true);
        }


    }
    public void onPartClicked(List<Part> parts, int partIndex) { /* checks that a part is avalible to buy and allows it to be bought or has it up to sell*/

        selectedCar = null;
        fundsLabel.setText("");
        selectedPart = parts.get(partIndex);
        updatePartStats(parts.get(partIndex));
        buyButton.setDisable(false);
        boolean blocked = selectedPart.getBlocked();
        if(ShopService.getOwnedParts().contains(selectedPart)) {
            sellButton.setDisable(false);
            priceLabel.setText(String.format("$%s", selectedPart.getSellPrice()));
        } else if (ShopService.getAllParts().contains(selectedPart) && !blocked){
            buyButton.setDisable(false);
        } else {
            buyButton.setDisable(true);
            infoLabel.setText("You can only buy 5 of each part");
        }

    }
    private void onBackClicked() {
        getRaceManager().onReturnToMainRequested();
    }

    public void updatePartStats(Part part) { /* edited to make the onClick functional*/
        itemNameLabel.setText(part.getName());
        priceLabel.setText(String.format("$%,d", part.getCost()));
        descLabel.setText(part.getDescription());
        trait1Label.setText(String.format("Improves: %s", NameService.capitalize(part.getPartFeature())));
        trait2Label.setText("");
        trait3Label.setText(String.format("Scale of Enhancement: %d", (int) part.getImprovingValue()));
        trait4Label.setText("");
    }

    public void updateCarStats(Car car) { /* edited to make the onClick functional*/
        itemNameLabel.setText(car.getName());
        priceLabel.setText(String.format("$%,d", car.getCost()));
        descLabel.setText(car.getDescription());
        trait1Label.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        trait2Label.setText(String.format("Handling: %s", car.getHandling()));
        trait3Label.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        trait4Label.setText(String.format("Reliability: %s", car.getReliabilityString()));
    }

    public void initialize() { /* edited to make the onClick functional and to go through ShopService*/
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
        carList.setItems(ShopService.getAllcars());
        // Handling user input with ListViews
        // By default a user can only select one item, though we can allow multiple with
        partList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        carList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        // Add a listener that runs when the selection changes (and just prints it for now)
        carList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            onCarClicked(ShopService.getAllcars(), carList.getSelectionModel().getSelectedIndices().getFirst());
        });
        partList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Part>) r -> {
            onPartClicked(ShopService.getAllParts(), partList.getSelectionModel().getSelectedIndices().getFirst());
        });
        moneyLabel.setText(String.format("Money : $%,d", getRaceManager().getMoney()));
        buyButton.setDisable(true);
        sellButton.setDisable(true);
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/ShopScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Shop";
    }

    public void setSelectedCar(Car car) {
        this.selectedCar = car;
    }
    public void onBuyClicked() {
        int money = getRaceManager().getMoney();/*checks car or part isOwned and either buys or sells it*/
        if (selectedCar != null) {
            if (!selectedCar.isOwned() && money >= selectedCar.getCost()) {
                getRaceManager().setMoney(money - selectedCar.getCost());
                selectedCar.buy();
                buyButton.setDisable(true);
                onCarClicked(ShopService.getAllcars(), selectedCarIndex);
            } else {
                fundsLabel.setText("Insufficient funds");
            }

        } else if (selectedPart != null) {
            if (!ShopService.getOwnedParts().contains(selectedPart) && money >= selectedPart.getCost()) {
                getRaceManager().setMoney(money - selectedPart.getCost());
                selectedPart.buy();
                buyButton.setDisable(true);
            } else {
                fundsLabel.setText("Insufficient funds");
            }
        }

        moneyLabel.setText(String.format("Money : $%,d", getRaceManager().getMoney()));
        }

    public void onSellClicked(ActionEvent actionEvent) {
        int money = getRaceManager().getMoney();
        if (selectedCar != null) {
            if (selectedCar.isOwned()){
                getRaceManager().setMoney(money + selectedCar.getSellPrice());
                selectedCar.sell();
                sellButton.setDisable(true);
                onCarClicked(ShopService.getAllcars(), selectedCarIndex);
            }

        } else if (selectedPart != null) {
             if (ShopService.getOwnedParts().contains(selectedPart)){
                getRaceManager().setMoney(money + selectedPart.getSellPrice());
                selectedPart.sell();
                buyButton.setDisable(true);
        }

    }
        moneyLabel.setText(String.format("Money : $%,d", getRaceManager().getMoney()));
}
}
