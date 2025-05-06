package seng201.team0.models;
import java.util.ArrayList;
import java.util.Random;

// https://creazilla.com/media/digital-illustration/10000118696/highway-stretching-across-the-desert
// https://creazilla.com/media/digital-illustration/10000118725/path-to-success-depicted-as-a-road
// https://creazilla.com/media/digital-illustration/10000118726/paved-asphalt-road-leading-to-cityscape
// https://creazilla.com/media/digital-illustration/10000118739/scenic-country-roads-surrounded-by-nature


public class Race { /* change based on UML */
    private String name;
    private int duration;
    private int entries;
    private int prizeMoney;
    ArrayList<String> routes = new ArrayList<>();

    public Race(String name, int duration, int prizeMoney ) {
        Random random = new Random();
        entries = random.nextInt(50 - 10);
        this.name = name;
        this.duration = duration;
        this.prizeMoney = prizeMoney;
    }

    public int getDuration() {
        return duration;
    }

    public String getName() {
        return name;
    }
    public void setDuration(int hours) {
        this.duration = hours;
    }
    public int getEntries() {
        return entries;
    }
    public void setEntries(int entries) {
        this.entries = entries;
    }
    public int getPrizeMoney() {
        return prizeMoney;
    }
    public void setPrizeMoney(int prizeMoney) {
        this.prizeMoney = prizeMoney;
    }
    public ArrayList<String> getRoutes() {
        return routes;
    }
    public void setRoutes(ArrayList<String> routes) {
        this.routes = routes;
    }
    public void addRoute(String route) {
        routes.add(route);
    }
    public void removeRoute(String route) {
        routes.remove(route);
    }

}
