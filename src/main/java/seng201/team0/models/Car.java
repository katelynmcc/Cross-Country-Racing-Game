package seng201.team0.models;
import java.util.ArrayList;

public class Car implements Purchasable {
    private boolean owned = false;
    private int speed;
    private int handling;
    private double reliability; /* might change to double */
    private int fuelEconomy;
    private int buyPrice;
    private final double sellPrice = buyPrice * .7;
    private String name;
    private final String description;/* optional so may remove later */
    private ArrayList<String> upgrades = new ArrayList<>(); /* for storing upgrades. not sure if this is the best way, but we can figure out later */


    /**
     * Constructor of Car
     * @author Hannah
     */
    public Car(String name, String desc, int buyPrice, int speed, int handling, double reliability, int fuelEconomy) {
        this.name = name;
        this.description = desc;
        this.buyPrice = buyPrice;
        this.speed = speed;
        this.handling = handling;
        this.reliability = reliability;
        this.fuelEconomy = fuelEconomy;
    }

    /* compulsory methods */
    public void buy() {
        this.owned = true;
        //should change car status in default to "Owned" and add the car to the RaceManager ownedCars list
    }

    public void sell() {
        this.owned = false;
        //should change car status to unowned and remove the car from the RaceManager ownedCars list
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
    public int getHandling() {
        return handling;
    }
    public void setHandling(int handling) {
        this.handling = handling;
    }
    public double getReliability() {
        return reliability;
    }
    public void setReliability(float reliability) {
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

}
