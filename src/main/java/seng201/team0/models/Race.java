package seng201.team0.models;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

// https://creazilla.com/media/digital-illustration/10000118696/highway-stretching-across-the-desert
// https://creazilla.com/media/digital-illustration/10000118725/path-to-success-depicted-as-a-road
// https://creazilla.com/media/digital-illustration/10000118726/paved-asphalt-road-leading-to-cityscape
// https://creazilla.com/media/digital-illustration/10000118739/scenic-country-roads-surrounded-by-nature

/**
 * a class that defines details of a race, such as the duration, number of entries, and prizes
 *
 * @author Katelyn and Hannah
 */
public class Race { /* change based on UML */
    /// the name of the race
    private final String name;
    /// the duration (in hours) of the race. is used by route to calculate an appropriate range of distance
    private final int duration;
    /// the number of 'entries' to the race
    private final int entries;
    /// the prize value of the race, what the player will receive a portion of for placing
    private final int prizeMoney;
    /// list of 2 possible routes the player may choose within the race
    private final List<Route> routes = new ArrayList<>();
    /// the image associated within the race, used to set the background
    private final String roadImage;

    /**
     * constructor, randomly assigns
     * @param name name of the race (illustrates a location)
     * @param duration how long the player will have to complete the race (in hours)
     * @param imageURL the image associated with the race
     */
    public Race(String name, int duration, String imageURL) {
        Random random = new Random();
        entries = random.nextInt(40) + 10;
        this.name = name;
        this.duration = duration;
        this.prizeMoney = (random.nextInt(1000) + 1500);
        this.roadImage = imageURL;
        routes.addAll(List.of(new Route(duration, random.nextInt(4), "Option One"), new Route(duration, random.nextInt(4), "Option Two")));
    }

    /**
     * fetches the image associated with the race for visual purposes
     * @return the filepath to the image
     */
    public String getImageURL() {
        return roadImage;
    }

    /**
     * getter for the duration of the race
     * @return the duration of the race as an integer
     */
    public int getDuration() {
        return duration;
    }

    /**
     * getter for the race name, for display purposes
     * @return the name of the race as a string
     */
    public String getName() {
        return name;
    }

    /**
     * getter for the number of entries of a race
     * @return the number of entries as an integer
     */
    public int getEntries() {
        return entries;
    }

    /**
     * getter for the amount of money a player can earn from placing
     * @return the prize money as an integer
     */
    public int getPrizeMoney() {
        return prizeMoney;
    }

    /**
     * getter for one of the routes belonging to this race
     * @param index the index of the route of interest (out of 0, 1)
     * @return the route of interest
     */
    public Route getRoute(int index) {
        return routes.get(index);
    }

    /**
     * getter for all the routes belonging to this race
     * @return a list of routes of size 2
     */
    public List<Route> getRoutes() {
        return routes;
    }

}
