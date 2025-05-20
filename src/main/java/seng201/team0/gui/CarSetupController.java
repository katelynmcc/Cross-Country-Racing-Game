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


/**
 * The controller class for the CarSetupScreen, manages the different elements of the screen and links it with necessary behaviours
 *
 * @author Hannah and Katelyn
 */
public class CarSetupController extends ScreenController {
    /// fxml attributes represent features of the screen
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
    /// gets the user's name from the raceManager to simplify access through the controller
    private final String name = getRaceManager().getName();
    /// used to identify which car the player is buying or selling
    private Car selectedCar;

    /**
     * Constructs the controller and links it with the race manager
     *
     * @param raceManager - the games hub of player and game flow information
     */
    public CarSetupController(RaceManager raceManager) { super(raceManager); }

    /**
     * onBuyClicked() sets controller behaviour when a player clicks the buy button
     *
     * @author Katelyn
     */
    public void onBuyClicked() {
        int money = getRaceManager().getMoney();
        /// if player has selected a car they don't own and has enough money, it will be bought
        if (selectedCar != null && !selectedCar.isOwned() && money >= selectedCar.getCost()) {
            getRaceManager().setMoney(money - selectedCar.getCost());
            selectedCar.buy();
            buyButton.setDisable(true);
            continueButton.setDisable(false); ///buying at least 1 car is required to continue
        } else {
            fundsLabel.setText("Insufficient funds");
        }
        moneyLabel.setText(String.format("Money : $%,d", getRaceManager().getMoney()));
        //limited to 3 cars at this stage???
    }

    /**
     * onCarClicked() updates the stats view to correspond to the car clicked, and sets the car as the selectedCar
     * It also enables the buy button only if the car is unowned and the player owns a maximum of 2 cars.
     *
     * @param cars list of default cars available for purchase
     * @param carIndex index of selected car in list of cars.
     */
    public void onCarClicked(List<Car> cars, int carIndex) {
        buyButton.setDisable(true);
        updateCarStats(cars.get(carIndex));
        selectedCar = cars.get(carIndex);
        fundsLabel.setText("");
        if (ShopService.getOwnedCars().size() < 3 && !ShopService.getOwnedCars().contains(selectedCar)) { /* prevents player from buying more than 3 cars*/
            buyButton.setDisable(false);
        }
    }

    /**
     * updateCarStats() sets the car stats to correspond to the car provided
     *
     * @param car the users currently selected car
     *
     * @author Hannah
     */
    public void updateCarStats(Car car) {
        carNameLabel.setText(car.getName());
        speedLabel.setText(String.format("Top Speed: %skm/hr", car.getSpeed()));
        handlingLabel.setText(String.format("Handling: %s", car.getHandling()));
        fuelLabel.setText(String.format("Fuel Economy: %skm/tank", car.getFuelEconomy()));
        reliabilityLabel.setText(String.format("Reliability: %s", car.getReliabilityString()));
        carPriceLabel.setText(String.format("$%,d", car.getCost()));
    }

    /**
     * initialize() sets the basic information that needs to be displayed on opening the screen
     */
    public void initialize() {
        greetingLabel.setText( NameService.capitalize(name) + ", choose you car!");
        moneyLabel.setText(String.format("BANK $%,d", getRaceManager().getMoney()));
        buyButton.setDisable(true);
        /// the continue button is abled after a car is successfully bought, so the player cannot do this until at least one car is owned
        continueButton.setOnAction(event -> onContinueClicked());
        ///This ListView Initialisation
        ///@author seng201 teaching team & edits by Hannah
        carList.setCellFactory(new CarCellFactory());
        carList.setItems(ShopService.getAllCars());/*changed to go through shopService*/
        carList.getSelectionModel().setSelectionMode(SelectionMode.MULTIPLE);
        carList.getSelectionModel().getSelectedItems().addListener((ListChangeListener<Car>) r -> {
            onCarClicked(ShopService.getAllCars(), carList.getSelectionModel().getSelectedIndices().getFirst());

        });
        buyButton.setOnAction(event -> onBuyClicked());
        continueButton.setDisable(true); ///buying at least 1 car is required to continue
    }

    /**
     * onContinueClicked() asks race manager to prepare and set up the next screen
     */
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
