package seng201.team0.models;
import java.util.ArrayList;
import java.util.Random;

public class Part { /* edit later based on what is decided */
    private String name;
    private int cost;
    private final double sellPrice = cost * .7;
    private static final int[] COST = {50, 100, 175, 250, 300, 400};
    private String description;
    private double improvingValue;
    private String carFeature;

    public Part(String name, String carFeature, double improvingValue) {
        Random random = new Random();
        this.carFeature = carFeature;
        this.name = name;
        this.cost = COST[random.nextInt(COST.length)];
        this.description = String.format("%s is a part that will improve your cars %s by %s", name, carFeature, improvingValue);
        System.out.println(description);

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
    public String getDescription() {
        return description;
    }
    public void setDescription(String description) {
        this.description = description;
    }

}
