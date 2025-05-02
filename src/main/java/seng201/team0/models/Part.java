package seng201.team0.models;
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
        this.improvingValue = improvingValue;
        this.cost = COST[random.nextInt(COST.length)];
        setDescription(name);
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
    public void setDescription(String partName) {
        switch (partName) {
            case "Suspension":
                this.description = String.format("The %s is a part that will improve your cars' reliability by a " +
                        "small amount, resulting in a reduced risk of breaking down", name);
                break;
            case "Fuel Tank":
                this.description = String.format("The %s is a part that will improve your cars' travel-able distance " +
                        "by %s kilometres.", name, improvingValue);
                break;
            case "Turbo Boost":
                this.description = String.format("The %s is a part that will improve your cars' top speed " +
                        "by %s kilometres an hour.", name, improvingValue);
                break;
            case "Tires":
                this.description = String.format("The %s are parts that will improve your cars' handling by a noticeable " +
                        "amount, making it easier to steer with accuracy", name);
                break;
        }
    }

    public String getDescription() {
        return description;
    }

    public String getPartFeature() {
        return carFeature;
    }

    public double getImprovingValue() {
        return improvingValue;
    }

}
