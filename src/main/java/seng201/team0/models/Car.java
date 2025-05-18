package seng201.team0.models;

import seng201.team0.gui.CarSetupController;
import seng201.team0.services.CarService;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Random;

public class Car implements Purchasable {
    private int speed; private int speedIndex; private boolean speedIsMax;
    private String handling; private int handlingIndex; private boolean handlingIsMax;
    private int reliability; private int reliabilityIndex; private boolean reliabilityIsMax;
    private int fuelEconomy; private int fuelIndex; private boolean fuelIsMax;
    private int buyPrice; private String description; private final String carImage;
    private String name; private boolean isBroken; private boolean owned = false; private boolean upgradable;
    private ArrayList<String> upgrades = new ArrayList<>();
    private boolean speedUpgradable; private boolean handlingUpgradeable; private boolean reliabilityUpgradeable; private boolean fuelUpgradeable;


    private static final int[] SPEED = {150, 165, 180, 185, 190, 205, 210, 235, 250}; //this is km/Hour
    private static final String[] HANDLING = {"Poor", "Okay", "Good", "Great", "Excellent"};
    private static final int[] RELIABILITY = {5, 5, 4, 4, 3, 3, 2, 2, 1};
    private static final int[] FUEL_ECONOMY = {400, 450, 500, 525, 550, 575, 600, 650, 700}; //this is travel-able distance on a full tank in km



    public Car(String name, int speed, String handling, int reliability, int fuelEconomy, int buyPrice) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.buyPrice = buyPrice;
        this.carImage = "/images/car.png";
    }
    public Car() {
        Random random = new Random();
        this.name = "Another Racer's cool car";
        int playerDifficulty = Difficulty.getDifficulty();
        int difficulty;
        if (playerDifficulty == 0) {
            difficulty = 2;
        } else if (playerDifficulty == 1){
            difficulty = playerDifficulty;
        } else {
            difficulty = 0;
        }
        this.speed = CarService.carRandomizerInt(this, SPEED, difficulty, random, "speed"); /*added feature to check if fully upgraded */
        this.handling = CarService.carRandomizerString(this, HANDLING, difficulty, random);
        this.reliability = CarService.carRandomizerInt(this, RELIABILITY, difficulty, random, "reliability");
        this.fuelEconomy = CarService.carRandomizerInt(this, FUEL_ECONOMY, difficulty, random, "fuelEconomy");
        this.buyPrice = CarService.priceCalculator(difficulty);
        this.description = String.format("%s is a racing car with a top speed of %s, %s handling, and a fuel efficiency of %skm per tank. Oosh! What a car..."
                , name, speed, handling, fuelEconomy);
        this.isBroken = false;
        this.carImage = "/images/car.png";
    }
    public Car(String name, String imageURL) {
        Random random = new Random();
        this.name = name;
        int difficulty = Difficulty.getDifficulty();
        this.speed = CarService.carRandomizerInt(this, SPEED, difficulty, random, "speed"); /*added feature to check if fully upgraded */
        this.handling = CarService.carRandomizerString(this, HANDLING, difficulty, random);
        this.reliability = CarService.carRandomizerInt(this, RELIABILITY, difficulty, random, "reliability");
        this.fuelEconomy = CarService.carRandomizerInt(this, FUEL_ECONOMY, difficulty, random, "fuelEconomy");
        this.buyPrice = CarService.priceCalculator(difficulty);
        setDescription();
        this.isBroken = false;
        this.carImage = imageURL;
    }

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
    public String getDescription() {return description;}


    /* getters and setters for the variables */
    public int getSpeed() {return speed;}
    public void setSpeed(int chosenValue) {
        this.speed = SPEED[chosenValue];
        setSpeedIsMax(speed);
        setSpeedIndex(chosenValue);
        }
    public int getSpeedIndex(){return speedIndex;}
    public void setSpeedIndex(int chosenValue) {this.speedIndex = chosenValue;}
    public boolean getSpeedIsMax(){return speedIsMax;}
    public void setSpeedIsMax(boolean chosenValue) {this.speedIsMax = chosenValue;}
    public void setSpeedIsMax(int speed){
        if (speed == 250){
            this.speedUpgradable = false;
            this.speedIsMax = true;
        } else {
            this.speedUpgradable = true;
            this.speedIsMax = false;
        }

    }

    public String getHandling() {return handling;}
    public void setHandling(int chosenValue) {
        this.handling = HANDLING[chosenValue];
        setHandlingIndex(chosenValue);
        setHandlingIsMax(handlingIndex);
        }
    public int getHandlingIndex() {return handlingIndex;}
    public void setHandlingIndex(int chosenValue) {this.handlingIndex = chosenValue;}
    public boolean getHandlingIsMax(){return handlingIsMax;}
    public void setHandlingIsMax(boolean handlingIsMax) {this.handlingIsMax = handlingIsMax;}
    public void setHandlingIsMax(int handlingIndex) {
        if (handlingIndex == 4) {
            this.handlingUpgradeable = false;
            this.handlingIsMax = true;
        } else {
            this.handlingUpgradeable = true;
            this.handlingIsMax = false;
        }
    }

    public int getReliability() {return reliability;}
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
    public void setReliability(int chosenValue) {
        this.reliability = RELIABILITY[chosenValue];
        setReliabilityIsMax(reliability);
        setReliabilityIndex(chosenValue);
        }
    public int getReliabilityIndex() {return reliabilityIndex;}
    public void setReliabilityIndex(int chosenValue) {this.reliabilityIndex = chosenValue;}
    public boolean getReliabilityIsMax(){return reliabilityIsMax;}
    public void setReliabilityIsMax(boolean reliabilityIsMax) {this.reliabilityIsMax = reliabilityIsMax;}
    public void setReliabilityIsMax(int reliability){
        if(reliability == 1){
            this.reliabilityUpgradeable = false;
            this.reliabilityIsMax = true;
        } else {
            this.reliabilityUpgradeable = true;
            this.reliabilityIsMax = false;
        }

    }

    public int getFuelEconomy() {return fuelEconomy;}
    public void setFuelEconomy(int chosenValue) {
        this.fuelEconomy = FUEL_ECONOMY[chosenValue];
        setFuelIsMax(fuelEconomy);
        setFuelIndex(chosenValue);
        }
    public int getFuelIndex() {return fuelIndex;}
    public void setFuelIndex(int chosenValue) {this.fuelIndex = chosenValue;}
    public boolean getFuelIsMax(){return fuelIsMax;}
    public void setFuelIsMax(boolean fuelIsMax) {}
    public void setFuelIsMax(int fuelEconomy){
        if(fuelEconomy == 700){
            this.fuelUpgradeable = false;
            this.fuelIsMax = true;
        } else {
            this.fuelUpgradeable = true;
            this.fuelIsMax = false;
        }
    }

    public void setBroken(boolean broken) {this.isBroken = broken;}
    public int getCost() {return buyPrice;}
    public void setCost(int cost) {this.buyPrice = cost;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getImage() {return carImage;}
    public void addUpgrade(String upgrade) {this.upgrades.add(upgrade);}
    public int getSellPrice() {return (int) (buyPrice * 0.7) + 50 * upgrades.toArray().length;}
    public boolean isOwned() {return owned;}
    public boolean isUpgradable(){return upgradable;}
    public void setIsUpgradable(Car selectedCar, Part selectedpart){
        String feature = selectedpart.getPartFeature();
        switch (feature) {
            case "fuel economy":
                if (fuelUpgradeable) {
                    this.upgradable = true;
                    System.out.println("Fuel Economy is upgraded");
                } else {
                    this.upgradable = false;
                    System.out.println("Fuel Economy is not upgraded");
                }
                break;
            case "top speed":
                if (speedUpgradable) {
                    this.upgradable = true;
                    System.out.println("Top Speed is upgraded");
                } else {
                    this.upgradable = false;
                    System.out.println("Top Speed is not upgraded");
                }
                break;
            case "handling":
                if (handlingUpgradeable) {
                    this.upgradable = true;
                    System.out.println("Handling is upgraded");
                } else {
                    this.upgradable = false;
                    System.out.println("Handling is not upgraded");
                }
                break;
            case "reliability":
                if (reliabilityUpgradeable) {
                    this.upgradable = true;
                    System.out.println("Reliability is upgraded");
                } else {
                    this.upgradable = false;
                    System.out.println("Reliability is not upgraded");
                }
                break;
        }
    }
    public ArrayList<String> getUpgrades() {return upgrades;}
}
