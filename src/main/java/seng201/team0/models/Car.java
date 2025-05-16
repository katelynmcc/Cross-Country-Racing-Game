package seng201.team0.models;

import seng201.team0.gui.CarSetupController;
import seng201.team0.services.CarService;

import java.util.ArrayList;
import java.util.Random;

public class Car implements Purchasable {
    private boolean owned = false;
    private int speed;
    private String handling;
    private int reliability; /* might change to double */
    private int fuelEconomy;
    private int buyPrice;
    private int sellPrice;
    private static final int[] BUY_PRICE = {10000, 9000, 7500, 6250, 5000, 4750, 3500, 2000, 1000};
    private static final int[] FUEL_ECONOMY = {400, 450, 500, 525, 550, 575, 600, 650, 700}; //this is travel-able distance on a full tank in km
    private static final int[] SPEED = {150, 165, 180, 185, 190, 205, 210, 235, 250}; //this is km/Hour
    private static final String[] HANDLING = {"Poor", "Okay", "Good", "Great", "Excellent"};
    private static final int[] RELIABILITY = {5, 5, 4, 4, 3, 3, 2, 2, 1};
    private String name;
    private boolean isBroken;
    private String description;/* optional so may remove later */
    private ArrayList<String> upgrades = new ArrayList<>(); /* for storing upgrades. not sure if this is the best way, but we can figure out later */
    /* added these to check if a car is already fully upgraded*/
    private static int handlingIndex;
    private static boolean fuelIsMax;
    private static boolean speedIsMax;
    private static boolean handlingIsMax;
    private static boolean reliabilityIsMax;
    private final String carImage;


    public Car() {
        Random random = new Random();
        this.name = "Another Racer's cool car";
        int difficulty = 1;
        this.speed = CarService.carRandomizerInt(SPEED, difficulty, random, "speed"); /*added feature to check if fully upgraded */
        this.handling = CarService.carRandomizerString(HANDLING, difficulty, random);
        this.reliability = CarService.carRandomizerInt(RELIABILITY, difficulty, random, "reliability");
        this.fuelEconomy = CarService.carRandomizerInt(FUEL_ECONOMY, difficulty, random, "fuelEconomy");
        this.buyPrice = CarService.priceCalculator(difficulty);
        this.description = String.format("%s is a racing car with a top speed of %s, %s handling, and a fuel efficiency of %skm per tank. Oosh! What a car..."
                , name, speed, handling, fuelEconomy);
        this.isBroken = false;
        this.carImage = "/images/car.png";
    }

    /**
     * Constructor of Car
     * @author Hannah
     */
    public Car(String name, String imageURL) {
        Random random = new Random();
        this.name = name;
        int difficulty = Difficulty.getDifficulty();
        this.speed = CarService.carRandomizerInt(SPEED, difficulty, random, "speed"); /*added feature to check if fully upgraded */
        this.handling = CarService.carRandomizerString(HANDLING, difficulty, random);
        this.reliability = CarService.carRandomizerInt(RELIABILITY, difficulty, random, "reliability");
        this.fuelEconomy = CarService.carRandomizerInt(FUEL_ECONOMY, difficulty, random, "fuelEconomy");
        this.buyPrice = CarService.priceCalculator(difficulty);
        setDescription();
        this.isBroken = false;
        this.carImage = imageURL;
    }


    /* compulsory methods */
    public void buy() {
        this.owned = true;
        CarSetupController.addOwnedCar(this); /* when cars are bought the lists are updated accordingly*/
        CarSetupController.removeUnownedCar(this);
        //should change car status in default to "Owned" and add the car to the RaceManager ownedCars list
    }

    public void sell() {
        this.owned = false;
        CarSetupController.removeOwnedCar(this); /* when cars are sold the lists are updated accordingly*/
        CarSetupController.addUnownedCar(this);
        //should change car status to unowned and remove the car from the RaceManager ownedCars list
    }

    public void setDescription(Car this) {
        if (this.isBroken) {
            this.description = String.format("This %s is currently broken and needs repair. It is usually a racing car " +
                            "with a top speed of %s, %s handling, and a fuel efficiency of %skm per tank."
                    , name, speed, handling, fuelEconomy);
        } else {
            this.description = String.format("%s is a racing car with a top speed of %s, %s handling, " +
                            "and a fuel efficiency of %skm per tank. Oosh! What a car..."
                    , name, speed, handling, fuelEconomy);
        }
    }

    public String getDescription() {
        return description;
    }
    /* getters and setters for the variables */

    public int getSpeed() {
        return speed;
    }
    public void setSpeed(int speed) {
        this.speed = speed;
    }
    public String getHandling() {
        return handling;
    }
    public void setHandling(int chosenValue) {
        this.handling = HANDLING[chosenValue];
    }
    public double getReliability() {
        return reliability;
    }
    public String getReliabilityString() {
        if (reliability >= 5) {
            return "Poor";
        } else if (reliability == 4) {
            return "Okay";
        } else if (reliability == 3){
            return "Good";
        } else if (reliability == 2){
            return "Great";
        } else if (reliability >= 1) {
            return "Excellent";
        } else {
            return "Unknown";
        }
    }

    public void setBroken(boolean broken) {
        this.isBroken = broken;
    }
    public void setReliability(int reliability) {
        this.reliability = reliability;
    }
    public int getFuelEconomy() {
        return fuelEconomy;
    }
    public void setFuelEconomy(int fuelEconomy) {
        this.fuelEconomy = fuelEconomy;
    }
    public int getCost() {
        return buyPrice;
    }
    public void setCost(int cost) {
        this.buyPrice = cost;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public boolean isOwned() { /* makes it easier to access this */
        return owned;
    }

    public ArrayList<String> getUpgrades() {
        return upgrades;
    }
    public void setUpgrades(ArrayList<String> upgrades) {
        this.upgrades = upgrades;
    }
    public void addUpgrade(String upgrade) {
        this.upgrades.add(upgrade);
    }
    public void removeUpgrade(String upgrade) {
        this.upgrades.remove(upgrade);
    }
    public int getSellPrice() { /* calculates sell price of a car */
        sellPrice = (int) (buyPrice * 0.7);
        return sellPrice;
    }

    public String getImage() {
        return carImage;
    }
    /*checks if car is fully upgraded*/
    public int getHandlingIndex() {
        return handlingIndex;
    }
    public static void setHandlingIndex(int chosenValue) {
        handlingIndex = chosenValue;
    }
    public static boolean getFuelIsMax(){
        return fuelIsMax;
    }
    public static void setFuelIsMax(boolean bool){
        fuelIsMax = bool;
    }
    public static boolean getSpeedIsMax(){
        return speedIsMax;
    }
    public static void setSpeedIsMax(boolean bool){
        speedIsMax = bool;
    }
    public static boolean getReliabilityIsMax(){
        return reliabilityIsMax;
    }
    public static void setReliabilityIsMax(boolean bool){
        reliabilityIsMax = bool;
    }
    public static boolean getHandlingIsMax(){
        return handlingIsMax;
    }
    public static void setHandlingIsMax(boolean bool){
        handlingIsMax = bool;
    }

}
