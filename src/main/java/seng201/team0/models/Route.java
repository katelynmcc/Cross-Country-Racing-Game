package seng201.team0.models;

import java.util.Random;

/**
 * Route class
 *
 * @author Hnaah and Katelyn
 */
public class Route {
    /// the name of the route, for visual purposes
    private String name;
    /// fun descriptions of the possible terrain
    private static final String[] TERRAIN_FUN = {"Smooth Sailing", "High's and Low's", "Tough Tracks", "Slip'n'Slide"};
    ///a description of the route
    private String description;
    /// how long the route is (kms)
    private int distance;
    /// the number of fuel stops along the way
    private int fuelStops;
    /// the possible route terrains, dictates things like likeliness of weather events, stranded travellers, and car speed via handling
    private static final String[] TERRAIN = {"flat", "hilly", "off-road", "icy"};
    ///  the index value of the terrain, for calculative purposes
    private int terrain;
    /// the difficulty of the route
    private final String difficulty;

    /**
     * constructor of a route
     *
     * @param duration the time available to complete the route
     * @param terrainNum the index of the terrain of this route
     * @param name the name of the route
     */
    public Route(int duration, int terrainNum, String name) {
        Random random = new Random();
        //this.name = NAME[idNum];
        this.name = name;
        int distanceBase = 200 * (duration/2);
        this.distance = random.nextInt((distanceBase), distanceBase + (distanceBase/5) * 2);
        this.fuelStops = (distance - 50) / 350;
        this.terrain = terrainNum;
        this.difficulty = generateDifficulty();
        this.description = generateDescription();
    }

    /**
     * calculates the difficulty of the race taking into consideration the distance and terrain
     * @return string representation of the difficulty
     */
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

    /**
     * creates a description for the route based on the name, distance, and terrain
     * @return string of the route description
     */
    public String generateDescription() {
        return String.format("%s is a %,dkm long route that traverses %s terrain. Some may call it '%s'",
                name, distance, TERRAIN[terrain], TERRAIN_FUN[terrain]);
    }

    /**
     * getter for the route name
     * @return string of the route name
     */
    public String getName() {
        return name;
    }

    /**
     * setter for the route name - used for testing
     * @param name string of the route name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * getter for the route description
     * @return string of the route description
     */
    public String getDescription() {
        return description;
    }

    /**
     * setter for the route description
     * @param description the description to be assigned to the route
     */
    public void setDescription(String description) {
        this.description = description;
    }

    /**
     * getter for the route distance
     * @return integer of the route distance (in kms)
     */
    public int getDistance() {
        return distance;
    }

    /**
     * setter for the route distance
     * @param distance the distance to be set to this route
     */
    public void setDistance(int distance) {
        this.distance = distance;
    }

    /**
     * getter for number fo fuels stops
     * @return integer of the number of fuels stops in this route
     */
    public int getFuelStops() {
        return fuelStops;
    }

    /**
     * setter for the number of fuels stops ton this route
     * @param fuelStops desired number of fuel stops
     */
    public void setFuelStops(int fuelStops) {
        this.fuelStops = fuelStops;
    }

    /**
     * getter for the difficulty of this route
     * @return string representation of the difficulty
     */
    public String getDifficulty() {
        return difficulty;
    }

    /**
     * getter for the terrain of the route
     * @return integer representation of the route terrain
     */
    public int getTerrain() { return terrain;}

    /**
     * setter for the terrain of the route
     * @param setTerrain the desired integer representation of the terrain
     */
    public void setTerrain(int setTerrain) {this.terrain = setTerrain;}

    /**
     * getter for the name of the terrain of the route
     * @return string name of route terrain
     */
    public String getTerrainName() {return TERRAIN[terrain];}
    /**
     * getter for the fun name of the terrain of the route
     * @return string fun name of route terrain
     */
    public String getTerrainFunName(){return TERRAIN_FUN[terrain];}

}
