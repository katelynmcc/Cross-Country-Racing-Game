package seng201.team0.gui;

import javafx.collections.ListChangeListener;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.SelectionMode;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.services.NameService;
import seng201.team0.services.ShopService;

import java.util.List;

public class CarSetupController extends ScreenController {
    @FXML
    public Label fundsLabel; /* added a label to alert player to insufficient funds when attempting to buy cars*/
    @FXML
    private Label greetingLabel;
    @FXML
    private Label moneyLabel;
    @FXML
    private Button buyButton;
    @FXML
    private Button continueButton;
    @FXML
    private ListView<Car> carList;
    @FXML
    private Label carNameLabel;
    @FXML
    private Label carPriceLabel;
    @FXML
    private Label speedLabel;
    @FXML
    private Label handlingLabel;
    @FXML
    private Label fuelLabel;
    @FXML
    private Label reliabilityLabel;
    private final String name = getRaceManager().getName();
    private Car selectedCar; /* used for buying and selling specific cars */

    public CarSetupController(RaceManager raceManager) { super(raceManager); }

    public void onBuyClicked() { /* set up buy functionality so that when a car is selected and it is unowned it will be added to owned cars and there is enough money it will be added to owned cars and removed from the list. if there is not enough money the player is alerted. money is updated to reflect the purchase */
        int money = getRaceManager().getMoney();
        if (selectedCar != null && !selectedCar.isOwned() && money >= selectedCar.getCost()) {
            getRaceManager().setMoney(money - selectedCar.getCost());
            selectedCar.buy();
            buyButton.setDisable(true);

        } else {
            fundsLabel.setText("Insufficient funds");
        }
        moneyLabel.setText(String.format("Money : $%,d", getRaceManager().getMoney()));
        continueButton.setDisable(false); /*buying at least 1 car is required to continue*/


        //links to a shop service for buying and ownership
        //updates the money view
        //updates the car to "owned" in listView
        //limited to 3 cars at this stage
    }

    public void onCarClicked(List<Car> cars, int carIndex) {
        buyButton.setDisable(true);
        updateCarStats(cars.get(carIndex));
        selectedCar = cars.get(carIndex);
        fundsLabel.setText(""); /* removes insufficient funds alert when a new item is selected */
        if (ShopService.getOwnedCars().size() < 3 && !ShopService.getOwnedCars().contains(selectedCar)) { /* prevents player from buying more than 3 cars*/
            buyButton.setDisable(false);
        }
        }

    public void updateCarStats(Car car) {
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
        carPriceLabel.setText(String.format("$%,d", car.getCost()));
    }

    public void initialize() {
        greetingLabel.setText( NameService.capitalize(name) + ", choose you car!");
        moneyLabel.setText(String.format("BANK $%,d", getRaceManager().getMoney()));
        buyButton.setDisable(true);
        continueButton.setOnAction(event -> onContinueClicked());
        //should only work if at least one car is owned!
        /**
         * This ListView Initialisation authored by seng201 teaching team & Hannah
         */
        // Initializing the ListView
        carList.setCellFactory(new CarCellFactory());
        carList.setItems(ShopService.getAllCars());/*changed to go through shopService*/

        // Handling user input with ListViews
        // By default a user can only select one item, though we can allow multiple with
        carList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        // Add a listener that runs when the selection changes (and just prints it for now)
        carList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            onCarClicked(ShopService.getAllCars(), carList.getSelectionModel().getSelectedIndices().getFirst());/*changed to go through shopService*/

            /**
             * next is assigning buttons to their functions
             * @author Hannah
             */
            buyButton.setOnAction(event -> onBuyClicked());
        });
        continueButton.setDisable(true); /*buying at least 1 car is required to continue*/

    }
    /*adds and removed cars from lists*/
    public static void addUnownedCar(Car car) {
        ShopService.getUnownedCars().add(car);
    }

    public static void removeUnownedCar(Car car) {
        ShopService.getUnownedCars().remove(car);
    }

    public static void addOwnedCar(Car car) {
        ShopService.getOwnedCars().add(car);
    }

    public static void removeOwnedCar(Car car) {
        ShopService.getOwnedCars().remove(car);
    }

    private void onContinueClicked() {
        getRaceManager().onCarSetupComplete(ShopService.getOwnedCars()); /*changed to go through shop service*/
    }

    @Override
    protected String getFXMLFile() {
        return "/fxml/CarSetupScreen.fxml";
    }

    @Override
    protected String getTitle() {
        return "Choose your Car!";
    }

}
