package seng201.team0.models;

public class Route {
    private String name;
    private String description;
    private int distance;
    private int fuelStops;
    private int difficulty;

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
    public int getDistance() {
        return distance;
    }
    public void setDistance(int distance) {
        this.distance = distance;
    }
    public int getFuelStops() {
        return fuelStops;
    }
    public void setFuelStops(int fuelStops) {
        this.fuelStops = fuelStops;
    }
    public int getDifficulty() {
        return difficulty;
    }
    public void setDifficulty(int difficulty) {
        this.difficulty = difficulty;
    }

}
