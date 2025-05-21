package seng201.team0.models;

import java.util.Random;

/**
 * Route class
 */
public class Route {
    private String name;
    private static final String[] NAME = {"Smooth Sailing", "High's and Low's", "Tough Tracks", "Slip'n'Slide"};
    private String description;
    private int distance;
    private int fuelStops;
    private static final String[] TERRAIN = {"flat", "hilly", "off-road", "icy"};
    private int terrain;
    private final String difficulty;

    public Route(int duration, int idNum) {
        Random random = new Random();
        this.name = NAME[idNum];
        int distanceBase = 200 * (duration/2);
        this.distance = random.nextInt((distanceBase), distanceBase + (distanceBase/5) * 2);
        this.fuelStops = (distance - 50) / 350;
        this.terrain = idNum;
        this.difficulty = generateDifficulty();
        this.description = generateDescription();
    }

    public String generateDifficulty() {
        int diffStat = 0;
        diffStat += terrain;
        diffStat += distance / 500;
        return switch (diffStat) {
            case 0, 1 -> "Easy";
            case 2, 3, 4 -> "Moderate";
            case 5, 6 -> "Extreme";
            default -> "Unknown";
        };
    }

    public String generateDescription() {
        return String.format("%s is a %,dkm long route that traverses %s terrain.",
                name, distance, TERRAIN[terrain]);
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
    public String getDifficulty() {
        return difficulty;
    }
    public int getTerrain() { return terrain;}
    public void setTerrain(int setTerrain) {this.terrain = setTerrain;}
    public String getTerrainName() {return TERRAIN[terrain];}


}
