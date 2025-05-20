package seng201.team0.gui;

import javafx.collections.FXCollections;
import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.services.NameService;
import seng201.team0.services.ShopService;
import java.util.List;

/** Controls the shop screen
 * @author Katelyn and Hannah
 * */
public class ShopController extends ScreenController {

    /** Buttons for the shop screen*/
    @FXML
    private Button backButton;
    @FXML
    private Button buyButton;
    @FXML
    private Button sellButton;

    /** Labels for the shop screen*/
    @FXML
    public Label moneyLabel;
    @FXML
    private Label fundsLabel;
    @FXML
    private Label infoLabel;
    @FXML
    private Label priceLabel;
    @FXML
    private Label itemNameLabel;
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

    /** ListViews for the shop screen*/
    @FXML
    private ListView<Part> partList;
    @FXML
    private ListView<Car> carList;

    /** TabPane and Tabs for the shop screen*/
    @FXML
    private TabPane tabPane;
    @FXML
    private Tab carTab;
    @FXML
    private Tab partTab;

    /** keeps track of selected Car and selected Part*/
    private  Car selectedCar; private int selectedCarIndex;
    private Part selectedPart; private int selectedPartIndex;

    /** keeps track of the player's money */
    private int money;


    /***/
    public ShopController(RaceManager raceManager) { super(raceManager); }

    /**
     * @author Hannah
     * */
    public void initialize() {
        backButton.setOnAction(event -> onBackClicked());
        ///This ListView Initialisation authored by seng201 teaching team & Hannah
        tabPane.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue) -> {
        });
        partTab.setContent(partList);
        carTab.setContent(carList);
        // Initializing the ListView
        partList.setCellFactory(new PartCellFactory());
        partList.setItems(FXCollections.observableArrayList(getRaceManager().getDefaultParts()));
        carList.setCellFactory(new CarCellFactory());
        carList.setItems(ShopService.getAllCars());
        // Handling user input with ListViews
        // By default a user can only select one item, though we can allow multiple with
        partList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        carList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        // Add a listener that runs when the selection changes (and just prints it for now)
        carList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> onCarClicked(ShopService.getAllCars(), carList.getSelectionModel().getSelectedIndices().getFirst()));
        partList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Part>) r -> onPartClicked(ShopService.getAllParts(), partList.getSelectionModel().getSelectedIndices().getFirst()));
        moneyLabel.setText(String.format("Money : $%,d", ShopService.getMoney()));
        buyButton.setDisable(true);
        sellButton.setDisable(true);
        updateCarStats(ShopService.getAllCars().getFirst());
    }

    /** When a car from the ListView is clicked the car clicked is set to be selected car.
     * selected car and its index are stored as variables.
     * <p>
     * updateCarStats is called which updates the labels to display the selected car's stats such as top speed,
     * handling, fuel economy and reliability as well as its cost, name and description.
     * <p>
     * if the car is owned, the price label is updated to display the sell price, the funds label reset,
     * the sell button enabled and the buy button disabled.
     * <p>
     * if the car is not owned and money (getRaceManager.getMoney()) is more than or equal to the buy price of the car,
     * the buy button enabled, the sell button disabled and the funds label reset.
     * <p>
     * if the car is not owned and money is less than the car's buy price, the funds label displays "Insufficient funds!"
     * <p>
     * the info label is reset.
     *
     * @param cars List of cars
     * @param carIndex index of the car that is clicked used to track selected car
     * @author Katelyn
     * */
    public void onCarClicked(List<Car> cars, int carIndex) {
        money = ShopService.getMoney();
        selectedCar = cars.get(carIndex);
        selectedCarIndex = carIndex;
        updateCarStats(selectedCar);
        if(selectedCar.isOwned()) {
            priceLabel.setText(String.format("$%,d", selectedCar.getSellPrice()));
            sellButton.setDisable(false);
            buyButton.setDisable(true);
            fundsLabel.setText("");
        } else if (!selectedCar.isOwned() && money >= selectedCar.getCost()){
            buyButton.setDisable(false);
            sellButton.setDisable(true);
            fundsLabel.setText("");
        } else {
            fundsLabel.setText("Insufficient funds!");
        }
        infoLabel.setText("");
    }

    /** updates the labels with the selected car's stats*/
    public void updateCarStats(Car car) {
        itemNameLabel.setText(car.getName());
        priceLabel.setText(String.format("$%,d", car.getCost()));
        descLabel.setText(car.getDescription());
        trait1Label.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        trait2Label.setText(String.format("Handling: %s", car.getHandling()));
        trait3Label.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        trait4Label.setText(String.format("Reliability: %s", car.getReliabilityString()));
    }

    /**
     * @author Katelyn
     * */
    public void onPartClicked(List<Part> parts, int partIndex) {
        money = ShopService.getMoney();
        selectedCar = null;
        selectedPart = parts.get(partIndex);
        selectedPartIndex = partIndex;
        updatePartStats(parts.get(partIndex));
        buyButton.setDisable(false);
        if(!ShopService.getUnownedParts().contains(selectedPart) && ShopService.getOwnedParts().contains(selectedPart)) {
            buyButton.setDisable(true);
            sellButton.setDisable(false);
            fundsLabel.setText("");
            infoLabel.setText("You can only buy 5 of each part");
        } else if(!ShopService.getUnownedParts().contains(selectedPart) && !ShopService.getOwnedParts().contains(selectedPart)) {
            buyButton.setDisable(true);
            sellButton.setDisable(true);
            fundsLabel.setText("");
            infoLabel.setText("You can only buy 5 of each part");
        } else if(ShopService.getUnownedParts().contains(selectedPart) && ShopService.getOwnedParts().contains(selectedPart)  && money >= selectedPart.getCost()) {
            buyButton.setDisable(false);
            sellButton.setDisable(false);
            fundsLabel.setText("");
            infoLabel.setText("");
        } else if(ShopService.getUnownedParts().contains(selectedPart) && ShopService.getOwnedParts().contains(selectedPart)  && money < selectedPart.getCost()) {
            buyButton.setDisable(true);
            sellButton.setDisable(false);
            fundsLabel.setText("");
            infoLabel.setText("Insufficient funds!");
        } else if(ShopService.getUnownedParts().contains(selectedPart) && !ShopService.getOwnedParts().contains(selectedPart)) {
            buyButton.setDisable(false);
            sellButton.setDisable(true);
            fundsLabel.setText("");
            infoLabel.setText("");
        } else if (ShopService.getUnownedParts().contains(selectedPart) && money >= selectedPart.getCost()){
            buyButton.setDisable(false);
            fundsLabel.setText("");
            infoLabel.setText("");
        } else if(ShopService.getUnownedParts().contains(selectedPart) && money < selectedPart.getCost()){
            sellButton.setDisable(false);
            buyButton.setDisable(true);
            fundsLabel.setText("Insufficient funds!");
            infoLabel.setText("");
            priceLabel.setText(String.format("$%s", selectedPart.getSellPrice()));
        } else {
            buyButton.setDisable(true);
            fundsLabel.setText("");
            infoLabel.setText("");
        }
    }

    /** updates the labels with the selected part's stats*/
    public void updatePartStats(Part part) {
        itemNameLabel.setText(part.getName());
        priceLabel.setText(String.format("$%,d", part.getCost()));
        descLabel.setText(part.getDescription());
        trait1Label.setText(String.format("Improves: %s", NameService.capitalize(part.getPartFeature())));
        trait2Label.setText("");
        trait3Label.setText(String.format("Scale of Enhancement: %d", (int) part.getImprovingValue()));
        trait4Label.setText("");
    }

    /**
     * onBuyClicked() buys the selected car if the following conditions are met:
     * if the selected car is not null
     * if the selected car is owned and the players money is more than or equal to the selected car's buy price
     * calls ShopService.setMoney() to deduct the selected car's cost from the players money
     * calls selectedCar.buy() to buy the car / set it to be owned
     * disables the buy button
     * else sets the fundsLabel text to display "Insufficient funds"
     * refreshes the screen
     * <p>
     * if selected part is null
     * if the player does not own all the selected part and the player's money is more than or equal to the buy price of the selected part
     * calls ShopService.setMoney() to deduct the cost of the selected part from the players money
     * calls selectedPart.buy() to buy the part
     * disables the buy button once the part has been purchased
     * refreshes the screen
     * </p><p>
     * updates the moneyLabel to reflect the player's new bank balance
     *
     * @author Katelyn
     */
    public void onBuyClicked() {
        int money = ShopService.getMoney();
        if (selectedCar != null) {
            if (!selectedCar.isOwned() && money >= selectedCar.getCost()) {
                ShopService.setMoney(money - selectedCar.getCost());
                selectedCar.buy();
                buyButton.setDisable(true);
            } else {
                fundsLabel.setText("Insufficient funds");
            }
            onCarClicked(ShopService.getAllCars(), selectedCarIndex);
        } else if (selectedPart != null) {
            if (ShopService.getUnownedParts().contains(selectedPart) && money >= selectedPart.getCost()) {
                ShopService.setMoney(money - selectedPart.getCost());
                selectedPart.buy();
                buyButton.setDisable(true);
            } else if (ShopService.getUnownedParts().contains(selectedPart)) {
                fundsLabel.setText("Insufficient funds");
            } else {
                infoLabel.setText("You can only buy 5 of each part");
                buyButton.setDisable(true);
            }
            onPartClicked(ShopService.getAllParts(), selectedPartIndex);
        }
        moneyLabel.setText(String.format("Money : $%,d", ShopService.getMoney()));
    }

    /**
     * onSellClicked() sells the selected car or part if the following conditions are met:
     * if selected car is not null and selected car is owned
     * calls ShopService.setMoney() to add the sell price of the selected car to the players money
     * calls selectedCar.sell() to sell the car / set it as unowned
     * disables the sell button once the car has been sold
     * refreshes the screen
     * <p>
     * if the selected part is not null and the selected part is in ownedParts
     * calls ShopService.setMoney() to add the sell price of the selected part to the players money
     * calls selectedPart.sell() to sell the part / set the part as unowned
     * disables the sell button once the part has been sold
     * refreshes the screen
     * <p>
     * updates the money label to the players new money
     *
     * @author Katelyn
     */
    public void onSellClicked() {
        int money = ShopService.getMoney();
        if (selectedCar != null && selectedCar.isOwned()) {
            ShopService.setMoney(money + selectedCar.getSellPrice());
            selectedCar.sell();
            sellButton.setDisable(true);
            onCarClicked(ShopService.getAllCars(), selectedCarIndex);
        } else if (selectedPart != null && ShopService.getOwnedParts().contains(selectedPart)) {
            ShopService.setMoney(money + selectedPart.getSellPrice());
            selectedPart.sell();
            sellButton.setDisable(true);
            onPartClicked(ShopService.getAllParts(), selectedPartIndex);
        }
        moneyLabel.setText(String.format("Money : $%,d", ShopService.getMoney()));
    }

    /***/
    private void onBackClicked() {getRaceManager().onReturnToMainRequested();}

    /***/
    @Override
    protected String getFXMLFile() {return "/fxml/ShopScreen.fxml";}
    @Override
    protected String getTitle() {return "Shop";}
}
