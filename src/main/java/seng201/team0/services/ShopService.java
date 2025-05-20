package seng201.team0.services;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import seng201.team0.models.Car;
import seng201.team0.models.Part;

import java.util.List;

public class ShopService { /*added owned and unowned lists */

    private static final ObservableList<Car> unownedCars = FXCollections.observableArrayList();
    private static final ObservableList<Car> ownedCars = FXCollections.observableArrayList();
    private static final ObservableList<Car> allCars = FXCollections.observableArrayList();
    private static final ObservableList<Part> unownedParts = FXCollections.observableArrayList();
    private static final ObservableList<Part> ownedParts = FXCollections.observableArrayList();
    private static final ObservableList<Part> allParts = FXCollections.observableArrayList();
    private static boolean initialized = false;
    private static int money;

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
}
