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
    /** Observable Lists that contain:
     * unownedCars - all the cars that are not yet owned
     * ownedCars - all the owned cars
     * allCars - all the cars, both owned and unowned
     * unownedParts - all the unowned parts
     * ownedParts - all the owned parts that are not yet used
     * allParts - all the parts
     * */
    private static final ObservableList<Car> unownedCars = FXCollections.observableArrayList();
    private static final ObservableList<Car> ownedCars = FXCollections.observableArrayList();
    private static final ObservableList<Car> allCars = FXCollections.observableArrayList();
    private static final ObservableList<Part> unownedParts = FXCollections.observableArrayList();
    private static final ObservableList<Part> ownedParts = FXCollections.observableArrayList();
    private static final ObservableList<Part> allParts = FXCollections.observableArrayList();
    /** boolean initialized checks that the Lists have been initialized
     * int money keeps track of the player's bank balance*/
    private static boolean initialized = false;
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
    /** getters and setters for the lists and money*/
    public static ObservableList<Car> getOwnedCars() {return ownedCars;}
    public static ObservableList<Car> getUnownedCars() {return unownedCars;}
    public static ObservableList<Car> getAllCars() {return allCars;}
    public static void setAllCars(List<Car> cars) {allCars.addAll(cars);}
    public static ObservableList<Part> getOwnedParts() {return ownedParts;}
    public static ObservableList<Part> getUnownedParts() {return unownedParts;}
    public static ObservableList<Part> getAllParts() {return allParts;}
    public static void setAllParts(List<Part> parts) {allParts.addAll(parts);}
    public static int getMoney() {return money;}
    public static void setMoney(int setMoney) {money = setMoney;}
    public static void setInitialized(boolean init) {initialized = init;}
}
