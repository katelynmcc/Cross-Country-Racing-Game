package seng201.team0.models;

import seng201.team0.services.CarService;
import seng201.team0.services.ShopService;

import java.util.ArrayList;
import java.util.Random;

/**
 * a car that has speed, fuel capacity, and other attributes. Can be bought and sold
 *
 * @author Katelyn and Hannah
 */
public class Car implements Purchasable {
    /** variables for each of the car stats, speed, handling, reliability and fuel economy*/
    private int speed;  private String handling;  private int reliability; private int fuelEconomy;
    /** variables that store the indexes of each of the stats from the arrays*/
    private int speedIndex;  private int handlingIndex; private int reliabilityIndex; private int fuelIndex;
    /** booleans for each of the cars stats that stores whether each stat is at its max value or not*/
    private boolean speedIsMax; private boolean handlingIsMax;
    private boolean reliabilityIsMax;private boolean fuelIsMax;
    /** variables that contain the cars name, buy price, description and the car's image*/
    private String name; private int buyPrice; private String description; private final String carImage;
    /** booleans that store whether the car is broken and if the car is owned*/
    private boolean isBroken; private boolean owned = false;
    /** ArrayList that contains the upgrades used on a car*/
    private final ArrayList<String> upgrades = new ArrayList<>();

    /** ArrayLists that contain the possible values for each of the cars stats*/
    private static final int[] SPEED = {150, 165, 180, 185, 190, 205, 210, 235, 250}; //this is km/Hour
    private static final String[] HANDLING = {"Poor", "Okay", "Good", "Great", "Excellent"};
    private static final int[] RELIABILITY = {5, 5, 4, 4, 3, 3, 2, 2, 1};
    private static final int[] FUEL_ECONOMY = {415, 430, 445, 480, 505, 525, 555, 570, 585}; //this is travel-able distance on a full tank in km


    /**
     * Car constructor used for testing
     * @param name name of the car
     * @param speed how far the car drives per hr
     * @param handling handling of the car
     * @param reliability reliability of the car
     * @param fuelEconomy distance the car is able to travel on a full tank
     * @param buyPrice how much the car costs
     */
    public Car(String name, int speed, String handling, int reliability, int fuelEconomy, int buyPrice) {
        this.name = name;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
        this.buyPrice = buyPrice;
        this.carImage = "/images/ford.png";
    }
    /** Non-Player Car Constructor*/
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
        this.speed = random.nextInt(190, 250); //CarService.carRandomizerInt(this, SPEED, difficulty, random, "speed"); /*added feature to check if fully upgraded */
        this.handling = CarService.carRandomizerString(this, HANDLING, difficulty, random);
        this.reliability = CarService.carRandomizerInt(this, RELIABILITY, difficulty, random, "reliability");
        this.fuelEconomy = CarService.carRandomizerInt(this, FUEL_ECONOMY, difficulty, random, "fuelEconomy");
        this.description = String.format("%s is a racing car with a top speed of %s, %s handling, and a fuel efficiency of %skm per tank. Oosh! What a car..."
                , name, speed, handling, fuelEconomy);
        this.isBroken = false;
        this.carImage = "/images/ford.png";
    }
    /**
     * Player Car Constructor
     * @param name the name of the car
     * @param imageURL the file location of the image of this car
     */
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

    /** buy function sets the car's owned value to true and moves the car from the unowned list to the owned list*/
    public void buy() {
        this.owned = true;
        ShopService.setMoney(ShopService.getMoney() - this.getCost());
        ShopService.getOwnedCars().add(this);
        ShopService.getUnownedCars().remove(this);
    }
    /** sell function sets the car's owned value to false and moves the car from the owned list to the unowned list*/
    public void sell() {
        this.owned = false;
        ShopService.setMoney(ShopService.getMoney() + this.getSellPrice());
        ShopService.getUnownedCars().add(this);
        ShopService.getOwnedCars().remove(this);
    }
    /** sets the description of the car based on whether it is broken or not*/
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
    /** gets description*/
    public String getDescription() {return description;}
    /**
     * gets the car's top speed
     * @return the speed of the car
     */
    public int getSpeed() {return speed;}

    /**
     *  Sets the car's speed by taking an integer chosenValue as input
     *  and sets the speed to the corresponding index in the array SPEED.
     *  it also sets the speedIndex value to the chosenValue and
     *  sets speedIsMax using the chosenValue as input
     *  @param chosenValue is a random index value with a range determined by the difficulty,
     *                    which is used to assign the speed from the set SPEED*/
    public void setSpeed(int chosenValue) {
        this.speed = SPEED[chosenValue];
        setSpeedIndex(chosenValue);
        setSpeedIsMax(chosenValue);
        }

    /**
     * getter for the index of the cars current speed value
     * @return index of current speed value
     */
    public int getSpeedIndex(){return speedIndex;}

    /**
     * setter for the index of the cars speed value
     * @param chosenValue index of the speed value
     */
    public void setSpeedIndex(int chosenValue) {this.speedIndex = chosenValue;}

    /**
     * checks whether the speed is at the highest value achievable
     * @return boolean is the speed maxed out
     */
    public boolean getSpeedIsMax(){return speedIsMax;}

    /**
     * sets the cars speed index to the highest possible level
     * @param speedIndex the speed index expected to be highest - if error in this number, will not set to true
     */
    public void setSpeedIsMax(int speedIndex){this.speedIsMax = speedIndex == 8;}

    /**
     * getter for cars current handling
     * @return the handling in string form
     */
    public String getHandling() {return handling;}

    /**
     * setter for car handling
     * @param chosenValue the value which will be set the cars new handling
     */
    public void setHandling(int chosenValue) {
        this.handling = HANDLING[chosenValue];
        setHandlingIndex(chosenValue);
        setHandlingIsMax(chosenValue);
        }

    /**
     * getter for the index of the cars current handling value
     * @return index of current handling value
     */
    public int getHandlingIndex() {return handlingIndex;}

    /**
     * setter for the index of the cars handling value
     * @param chosenValue index of the handling value
     */
    public void setHandlingIndex(int chosenValue) {this.handlingIndex = chosenValue;}

    /**
     * checks whether the handling is at the highest value achievable
     * @return boolean is the handling maxed out
     */
    public boolean getHandlingIsMax(){return handlingIsMax;}

    /**
     * sets the cars handling index to the highest possible level
     * @param handlingIndex the handling index expected to be highest - if error in this number, will not set to true
     */
    public void setHandlingIsMax(int handlingIndex) {this.handlingIsMax = handlingIndex == 4;}

    /**
     * getter for cars current reliability
     * @return the reliability in string form
     */
    public int getReliability() {return reliability;}

    /**
     * getter for reliability in its conceptual string form
     * @return string form of the cars conceptual reliability
     */
    public String getReliabilityString() {
        if (reliability == 5) {
            return "Poor";
        } else if (reliability == 4) {
            return "Okay";
        } else if (reliability == 3){
            return "Good";
        } else if (reliability == 2){
            return "Great";
        } else if (reliability == 1) {
            return "Excellent";
        } else {
            return "Unknown";
        }
    }

    /**
     * a method used in testing to set the reliability
     * @param value the integer value of reliability desired
     */
    public void setReliabilityForString(int value) {
        this.reliability = value;
    }

    /**
     * setter for car reliability
     * @param chosenValue the value which will be set the cars new reliability
     */
    public void setReliability(int chosenValue) {
        this.reliability = RELIABILITY[chosenValue];
        setReliabilityIndex(chosenValue);
        setReliabilityIsMax(chosenValue);
        }

    /**
     * getter for the index of the cars current reliability value
     * @return index of current reliability value
     */
    public int getReliabilityIndex() {return reliabilityIndex;}

    /**
     * setter for the index of the cars reliability value
     * @param chosenValue index of the reliability value
     */
    public void setReliabilityIndex(int chosenValue) {this.reliabilityIndex = chosenValue;}

    /**
     * checks whether the reliability is at the highest value achievable
     * @return boolean is the reliability maxed out
     */
    public boolean getReliabilityIsMax(){return reliabilityIsMax;}

    /**
     * sets the cars reliability index to the highest possible level
     * @param reliabilityIndex the reliability index expected to be highest - if error in this number, will not set to true
     */
    public void setReliabilityIsMax(int reliabilityIndex){this.reliabilityIsMax = reliabilityIndex == 8;}

    /**
     * getter for cars current reliability
     * @return the reliability in string form
     */
    public int getFuelEconomy() {return fuelEconomy;}

    /**
     * setter for car handling
     * @param chosenValue the value which will be set the cars new handling
     */
    public void setFuelEconomy(int chosenValue) {
        this.fuelEconomy = FUEL_ECONOMY[chosenValue];
        setFuelIndex(chosenValue);
        setFuelIsMax(chosenValue);
        }

    /**
     * getter for the index of the cars current fuel value
     * @return index of current fuel value
     */
    public int getFuelIndex() {return fuelIndex;}

    /**
     * setter for the index of the cars fuel value
     * @param chosenValue index of the fuel value
     */
    public void setFuelIndex(int chosenValue) {this.fuelIndex = chosenValue;}

    /**
     * checks whether the fuel is at the highest value achievable
     * @return boolean is the fuel maxed out
     */
    public boolean getFuelIsMax(){return fuelIsMax;}

    /**
     * sets the cars fuel index to the highest possible level
     * @param fuelIndex the fuel index expected to be highest - if error in this number, will not set to true
     */
    public void setFuelIsMax(int fuelIndex){this.fuelIsMax = fuelIndex == 8;}

    /**
     * setter for car broken status
     * @param bool true or false of whether the car is broken
     */
    public void setBroken(boolean bool) {this.isBroken = bool;}

    /**
     * getter for functional status of car
     * @return boolean true or false
     */
    public boolean getBroken() {return this.isBroken;}

    /**
     * getter for the cost of the car
     * @return price as an integer
     */
    public int getCost() {return buyPrice;}

    /**
     * getter for the name of the car
     * @return the name of the car as a string
     */
    public String getName() {return name;}

    /**
     * setter for the name of the car - used for testing
     * @param name string name of the car
     */
    public void setName(String name) {this.name = name;}

    /**
     * getter for the image url of the car
     * @return string of filepath to image
     */
    public String getImage() {return carImage;}

    /**
     * adds a string name of an upgrade to a list of the cars installed upgrades
     * @param upgrade string name of upgrade
     */
    public void addUpgrade(String upgrade) {this.upgrades.add(upgrade);}

    /**
     * sets the sell cost of the car to be 70% of the buy price + $50 per upgraded installed
     * @return integer the calculated sell price of the car
     * */
    public int getSellPrice() {return (int) (buyPrice * 0.7) + 50 * upgrades.toArray().length;}

    /**
     * checker for whether the car is owned by the player
     * @return boolean true or false
     */
    public boolean isOwned() {return owned;}

    /**
     * getter for the cars' list of current upgrades
     * @return ArrayList of current upgrades
     */
    public ArrayList<String> getUpgrades() {return upgrades;}
}
