package seng201.team0.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import seng201.team0.models.Car;
import seng201.team0.models.Part;

import java.util.List;
/**
 * keeps track of the lists of cars and parts and also tracks the money
 *
 * @author Katelyn
 */
public class ShopService {
    /** Observable Lists unowned cars - a list of unowned cars */
    private static final ObservableList<Car> unownedCars = FXCollections.observableArrayList();
    /** Observable Lists owned cars - a list of owned cars */
    private static final ObservableList<Car> ownedCars = FXCollections.observableArrayList();
    /** Observable Lists all cars - a list of all cars */
    private static final ObservableList<Car> allCars = FXCollections.observableArrayList();
    /** Observable Lists unowned parts - a list of unowned parts*/
    private static final ObservableList<Part> unownedParts = FXCollections.observableArrayList();
    /** Observable Lists owned parts - a list of owned parts*/
    private static final ObservableList<Part> ownedParts = FXCollections.observableArrayList();
    /** Observable Lists all parts - a list of all parts*/
    private static final ObservableList<Part> allParts = FXCollections.observableArrayList();
    /** boolean initialized checks that the Lists have been initialized*/
    private static boolean initialized = false;
    /** int money keeps track of the player's bank balance*/
    private static int money;

    /**
     * initialize() sets up lists
     * sets up the unownedCars list to contain all the cars
     * sets up the unownedParts lists to contain 4 of each part
     * sets the initialized boolean to true
     */
    public static void initialize() {
       if (!initialized) {
           unownedCars.addAll(allCars);
           unownedParts.addAll(allParts);
           unownedParts.addAll(allParts);
           unownedParts.addAll(allParts);
           unownedParts.addAll(allParts);
           unownedParts.addAll(allParts);
           initialized = true;
       }
    }
    /** getter for the observable list getOwnedCars
     * @return ownedCars - list of the owned cars*/
    public static ObservableList<Car> getOwnedCars() {return ownedCars;}
    /** getter for the observable list getUnownedCars
     * @return unownedCars - list of the unowned cars*/
    public static ObservableList<Car> getUnownedCars() {return unownedCars;}
    /** getter for the observable list getAllCars
     * @return allCars - list of the all cars*/
    public static ObservableList<Car> getAllCars() {return allCars;}
    /** setter for the observable list getAllCars
     * @param cars - a list of cars */
    public static void setAllCars(List<Car> cars) {allCars.addAll(cars);}
    /** getter for the observable list getOwnedParts
     * @return ownedParts - list of the owned parts*/
    public static ObservableList<Part> getOwnedParts() {return ownedParts;}
    /** getter for the observable list getUnownedParts
     * @return unownedParts - list of the unowned parts*/
    public static ObservableList<Part> getUnownedParts() {return unownedParts;}
    /** getter for the observable list getAllParts
     * @return allParts - list of the all parts*/
    public static ObservableList<Part> getAllParts() {return allParts;}
    /** setter for the observable list getAllParts
     * @param parts- a list of parts */
    public static void setAllParts(List<Part> parts) {allParts.addAll(parts);}
    /** getter for the integer money
     * @return money - the players bank balance*/
    public static int getMoney() {return money;}
    /** setter for the integer money
     * @param setMoney - the value that money should be set to*/
    public static void setMoney(int setMoney) {money = setMoney;}
    /** setter for the boolean initialized
     * @param init - the boolean value that initialized should be set to*/
    public static void setInitialized(boolean init) {initialized = init;}
}
