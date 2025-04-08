package seng201.team0.models;
import java.util.ArrayList;

public class Car {
    private int speed;
    private  int handling;
    private float reliability; /* might chance to double */
    private int fuelEconomy;
    private int cost;
    private String name; /* optional so may remove later */
    ArrayList<String> upgrades = new ArrayList<String>(); /* for storing upgrades. not sure if this is the best way, but we can figure out later */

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
    public float getReliability() {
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
        return cost;
    }
    public void setCost(int cost) {
        this.cost = cost;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }


    public static void main(String[] args){
    }
}
