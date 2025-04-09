package seng201.team0.models;
import java.util.ArrayList;

public class Car {
    private int speed;
    private  int handling;
    private float reliability; /* might chance to double */
    private int fuelEconomy;
    private int cost;
    private String name; /* optional so may remove later */
    ArrayList<String> upgrades = new ArrayList<>(); /* for storing upgrades. not sure if this is the best way, but we can figure out later */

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

    public static void main(String[] args){ /*kept complaining about things not being used also useful for testing for now but will remove later*/
        Car car = new Car();
        car.setFuelEconomy(10);
        System.out.println(car.getFuelEconomy());
        car.setCost(103251);
        System.out.println(car.getCost());
        car.setHandling(69824);
        System.out.println(car.getHandling());
        car.setReliability(1.5f);
        System.out.println(car.getReliability());
        car.setName("car");
        System.out.println(car.getName());
        car.setSpeed(45437);
        System.out.println(car.getSpeed());
        car.getUpgrades().add("upgrade");
        System.out.println(car.getUpgrades());
        car.getUpgrades().remove("upgrade");
        System.out.println(car.getUpgrades());
        car.getUpgrades().add("upgrade");
        car.addUpgrade("upgrade");
        car.removeUpgrade("upgrade");
        car.setUpgrades(null);

    }
}
