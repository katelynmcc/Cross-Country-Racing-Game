package seng201.team0.models;
import java.util.ArrayList;

public class Race { /* change based on UML */
    private int hours;
    private int entries;
    private int prizeMoney;
    ArrayList<String> routes = new ArrayList<>();

    public int getHours() {
        return hours;
    }
    public void setHours(int hours) {
        this.hours = hours;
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
