package seng201.team0;

import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.Race;
import seng201.team0.services.ShopService;

import java.util.ArrayList;
import java.util.List;

/**
 * RaceManager that stores important features that will endure throughout the game.
 *
 * @author Hannah
 */
public class RaceManager {
    private String name;
    private int money;
    private String difficulty;
    private final String[] DIFFICULTY = {"Easy", "Normal", "Hard"};
    private int seasonLength;
    private int racesEntered;
    private List<Car> ownedCars;
    private final List<Car> defaultCars = new ArrayList<>();
    private List<Part> ownedParts;
    private final List<Part> defaultParts = new ArrayList<>();
    private final ScreenNavigator navigator;
    private final List<Race> defaultRaces = new ArrayList<>();

    /**
     * Creates a new RaceManager, with default cars, parts, and races always present.
     * @param navigator
     */
    public RaceManager(ScreenNavigator navigator) {
        this.navigator = navigator;
        this.money = 10000;


        //need to create a default list of parts, cars, and races.
        navigator.launchWelcomeScreen(this);
    }

    public void onGameStart() {
        navigator.launchSetupScreen(this);
    }

    public void onUserSetupComplete(String name, int seasonLength, int difficulty) {
        this.name = name;
        this.seasonLength = seasonLength;
        this.racesEntered = 0;
        this.difficulty = DIFFICULTY[difficulty];
        this.defaultCars.addAll(List.of(new Car("Toyota MR2"), new Car("Mazda Miata"), new Car("Jeep Cherokee"),
                new Car("Ferrari F40"), new Car("Ford Mustang")));
        this.defaultParts.addAll(List.of(new Part("Suspension", "reliability", .2),   /* needs to be able to handle different data types also may need different print statements that include units. */
                new Part("Fuel Tank", "fuel economy", 100),
                new Part("Turbo Boost", "top speed", 60),
                new Part("Tires", "handling", 1)));
        navigator.launchCarSetupScreen(this);
        ShopService.setAllCars(defaultCars); /* calls ShopService to set allCars and allParts and initialize*/
        ShopService.setAllParts(defaultParts);
        ShopService.initialize();
    }

    public void onCarSetupComplete(List<Car> cars) {
        ownedCars = cars;
        navigator.launchMainScreen(this);
    }

    public void openGarage() {
        navigator.launchGarageScreen(this);
    }

    public void openShop() {
        navigator.launchShopScreen(this);
    }

    public void setupRace() {
        this.defaultRaces.clear();
        this.defaultRaces.addAll(List.of(new Race("Sahara Desert", 14),
                new Race("Italian Alps", 7),
                new Race("Serengeti Plains", 11),
                new Race("Chocolate Hills", 4),
                new Race("Copper Canyon",9)));
        navigator.launchRaceSetupScreen(this);
    }

    public void onReturnToMainRequested() {
        navigator.launchMainScreen(this);
        //
    }

    public String getName() {return name;}

    public int getMoney() {
        return money;
    }
    public void setMoney(int money) { /* set money*/
        this.money = money;
    }

    public int getSeasonLength() {
        return seasonLength;
    }

    public int getRacesEntered() {
        return racesEntered;
    }
    public List<Car> getOwnedCars() {
        return ownedCars;
    }
    public List<Part> getOwnedParts() {
        return ownedParts;
    }
    public List<Car> getDefaultCars() {
        return defaultCars;
    }
    public List<Part> getDefaultParts() {
        return defaultParts;
    }

    public List<Race> getDefaultRaces() { return defaultRaces; }



}
