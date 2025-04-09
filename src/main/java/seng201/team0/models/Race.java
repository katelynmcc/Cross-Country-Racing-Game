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

    public static void main(String[] args) {
        Race race = new Race();
        race.setHours(1);
        race.setEntries(1);
        race.setPrizeMoney(1);
        race.setRoutes(new ArrayList<>());
        race.addRoute("Sun");
        race.addRoute("Moon");
        System.out.println(race.getHours());
        System.out.println(race.getEntries());
        System.out.println(race.getPrizeMoney());
        race.getRoutes().clear();
        race.addRoute("Moon");
        race.removeRoute("Moon");
    }
}
