package seng201.team0;

import javafx.animation.PauseTransition;
import javafx.util.Duration;
import seng201.team0.gui.RaceController;
import seng201.team0.gui.ScreenNavigator;
import seng201.team0.models.Car;
import seng201.team0.models.Part;
import seng201.team0.models.Race;
import seng201.team0.models.Route;
import seng201.team0.services.NPCRaceService;
import seng201.team0.services.NameService;
import seng201.team0.services.RaceService;
import seng201.team0.services.ShopService;
import javafx.application.Platform;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

import static java.util.Collections.shuffle;

/**
 * RaceManager that stores important features that will endure throughout the game.
 *
 * @author Hannah
 */
public class RaceManager {
    /** variables that store the name of the user, the season length, the races entered and the chosen race car*/
    private String name;
    private int seasonLength;
    private int racesEntered;
    private Car raceCar;
    /** finishTimes stores the finish times of each of the Cars. NPCNames is a list of the default NPC names.
     * default cars, parts, and races are used to set the default cars, parts, and races*/
    private final Map<Integer, Integer> finishTimes = new ConcurrentHashMap<>();
    private final List<String> NPCNames = new ArrayList<>();
    private final List<Car> defaultCars = new ArrayList<>();
    private final List<Part> defaultParts = new ArrayList<>();
    private final List<Race> defaultRaces = new ArrayList<>();
    /** creates a new instance of ScreenNavigator*/
    private ScreenNavigator navigator;
    /** keeps track of the total prize money, place, placings and number of working cars*/
    private int totalPrizeMoney;
    private int totalPlace;
    private int totalPlacings;
    private int numWorkingCars;
    /** boolean used for testing to avoid listeners*/
    private boolean test = false;



    /**
     * Creates a new RaceManager
     * sets the default NPC names
     * sets the money to 10000
     * calls screen navigator to launch the welcome screen
     * @param navigator the navigator class that will assist the race manager with launching screens through game
     */
    public RaceManager(ScreenNavigator navigator) {
        this.navigator = navigator;
        ShopService.setMoney(10000);
        this.NPCNames.addAll(List.of("Mikaela Matthews", "Preston Rojas", "Adaline Marks", "Amos Keith",
                "Elyse Jarvis", "Marlon Harding", "Aniya Dunn", "Dawson Lawrence", "Lauren Black",
                "Matteo Schmitt", "Queen Greer", "Riccardo Perez", "Eleanor Anthony", "Shiloh Carrillo",
                "Harry Sutton", "Warren Hensley", "Malaya Pruitt", "Katlin Cantu", "Galileo Kerr",
                "Louie Andrews", "Payton Buckley", "Aryan Landry", "Imogen Barnes", "Damian Ford",
                "Alexandra Beltran", "Ricky Morris", "Genesis Riley", "Alex Juarez", "Juliet Robbins",
                "Finnegan Dickson", "Emmalynn Elliott", "Blake Rosario", "Louisa Schultz", "Cody Munoz",
                "Robin Robinson", "Matthew Ellison", "Raina Dominguez", "Maddison Rich", "Sunny Hampton",
                "Hank May", "Adriana Tucker", "Ivan Hugh", "Zachary Hampton", "Hank Hopkins",
                "Gabriela Gross", "Quinn Reese", "Rosemary Lynch", "Zane Barron", "Anya Waters",
                "Maximilian Giles"));
        navigator.launchWelcomeScreen(this);
    }
    /** creates an instance of raceManager without screenNavigator to use for testing*/
    public RaceManager() {}
    /**calls screenNavigator to launch the setup screen*/
    public void onGameStart() {
        navigator.launchSetupScreen(this);
    }

    /**
     * onUserSetupComplete() takes the user's input and sets values
     * sets name to the user's chosen name
     * sets the season length
     * sets the races entered to 0 by default
     * creates lists of default cars and parts
     * calls ShopService to set up the all parts and cars lists, and the unowned cars and parts lists.
     * if not being used for testing it calls screenNavigator to launch the car setup screen
     * image urls:
     * <a href="https://creazilla.com/media/clipart/39901/porsche-918-spyder-concept-car">...</a>
     * <a href="https://creazilla.com/media/clipart/16793/jeep">...</a>
     * <a href="https://creazilla.com/media/clipart/39899/knight-industries-two-thousand">...</a>
     * <a href="https://creazilla.com/media/clipart/19341/mclaren-570s">...</a>
     * <a href="https://creazilla.com/media/clipart/19204/dodge-challenger-hellcat">...</a>
     * <a href="https://creazilla.com/media/clipart/19373/subaru-forester">...</a>
     * <a href="https://creazilla.com/media/clipart/19194/aston-martin-vulcan">...</a>
     * @param name - player's chosen name
     * @param seasonLength - the chosen length of the season
     */
    public void onUserSetupComplete(String name, int seasonLength) {
        this.name = NameService.capitalize(name);
        this.seasonLength = seasonLength;
        this.racesEntered = 0;
        this.defaultCars.addAll(List.of(new Car("Toyota MR2", "/images/toyota.png"),
                new Car("Mazda Miata", "/images/mazda.png"),
                new Car("Jeep Cherokee", "/images/jeep.png"),
                new Car("Aston Martin", "/images/astonMartin.png"),
                new Car("Ferrari F40", "/images/ferrari.png"),
                new Car("Subaru Forester", "/images/subaru.png"),
                new Car("Ford Mustang", "/images/ford.png")));
        this.defaultParts.addAll(List.of(new Part("Suspension", "reliability", .2, "/images/suspension.png"),   /* needs to be able to handle different data types also may need different print statements that include units. */
                new Part("Fuel Tank", "fuel economy", 100, "/images/fuel.png"),
                new Part("Turbo Boost", "top speed", 60, "/images/turbo.png"),
                new Part("Tires", "handling", 1, "/images/tire.png")));
        ShopService.setAllCars(defaultCars);
        ShopService.setAllParts(defaultParts);
        ShopService.initialize();
        if (!test) {
            navigator.launchCarSetupScreen(this);
        }
        setTest(false);
    }
    /** sets the race car to the first car in the owned cars list.
     * calls ScreenNavigator to launch the main screen
     * @param cars - a list of cars*/
    public void onCarSetupComplete(List<Car> cars) {
        raceCar = cars.getFirst();
        navigator.launchMainScreen(this);
    }
    /** calls screenNavigator to launch the garage screen*/
    public void openGarage() {
        navigator.launchGarageScreen(this);
    }
    /** calls screenNavigator to launch the shop screen*/
    public void openShop() {
        navigator.launchShopScreen(this);
    }
    /** clears the default races list and adds new default races
     * if not being used for testing, calls ScreenNavigator to launch the setup screen
     * sets test to false*/
    public void setupRace() {
        this.defaultRaces.clear();
        this.defaultRaces.addAll(List.of(new Race("Sahara Desert", 14, "/images/desert_road.png"),
                new Race("Italian Alps", 7, "/images/hilly_road.png"),
                new Race("Serengeti Plains", 11, "/images/plain_road.png"),
                new Race("Chocolate Hills", 4, "/images/hilly_road.png"),
                new Race("Copper Canyon",9, "/images/desert_road.png")));
        if(!test) {
            navigator.launchRaceSetupScreen(this);
        }
        setTest(false);
    }
    /**calls ScreenNavigator to launch the main screen*/
    public void onReturnToMainRequested() {
        navigator.launchMainScreen(this);
    }
    /** starts the race
     * sets entries to the number of entries for the chosen race
     * creates threads for each of the NPC entries and a thread for the player
     * waits for all the cars to signal that they are ready
     * starts the race
     * waits for all cars to signal that they have finished
     * takes the finish times of each car and puts them into finish times
     * each NPC is assigned a random name
     * @param race - selected race
     * @param route - selected route
     * */
    public void startRace(Race race, Route route) {
        int entries = race.getEntries();
        CountDownLatch readyLaunch = new CountDownLatch(entries + 1);
        CountDownLatch startLaunch = new CountDownLatch(1);
        CountDownLatch finishLatch = new CountDownLatch(entries);
        RaceController controller = navigator.launchRaceScreen(this, race, route, raceCar);
        PauseTransition pause = new PauseTransition(Duration.millis(100));

        pause.setOnFinished(event -> new Thread(() -> {
            int playerTime;
            new Thread(new RaceService(readyLaunch, startLaunch)).start();
            for(int i = 1; i <= entries; i++) {
                new Thread(new NPCRaceService(i, readyLaunch, startLaunch, race, route, finishTimes, finishLatch)).start();
            }
            try {
                readyLaunch.await();
                startLaunch.countDown();
                Platform.runLater(() -> controller.getRaceService().startRace());
                try {
                    finishLatch.await();
                    playerTime = controller.getRaceService().getFinishTime();
                    int i = 1;
                    while (i > playerTime) {
                        try {
                            Thread.sleep(100);
                        } catch (InterruptedException e) {
                            throw new RuntimeException(e);
                        }
                        playerTime = controller.getRaceService().getFinishTime();
                    }
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            shuffle(NPCNames);
            finishTimes.put(0, playerTime);
        }).start());
        pause.play();
    }
    /**
     * calls the ScreenNavigator to launch the results screen
     * @param route - selected route
     * @param race - selected race
     * @param reasonFailed - the reason why the player failed the race or "" if the player did not fail the race*/
    public void onRaceComplete(Race race, Route route, String reasonFailed) {
        navigator.launchResultsScreen(this, race, route, finishTimes, reasonFailed);
    }
    /**
     * adds the prizeMoney to the players money
     * updates the total prize money
     * resets the finish times
     * adds 1 to the races entered counter
     * if the player places higher than 0 (the player places), the place is added to the total place and total placings goes up 1
     * the number of working cars is set to be reflective of the amount of cars that the player owns that are not broken
     * if the player has completed the season, or they have no working cars and less than $500, calls the ScreenNavigator to launch the end screen
     * else calls the screenNavigator to launch the main screen. given that test is false
     * @param placing - the place that the player came
     * @param prizeMoney - the prize money that the race is worth*/
    public void onResultsRead(int prizeMoney, int placing) {
        ShopService.setMoney(ShopService.getMoney() + prizeMoney);
        updateTotalPrizeMoney(prizeMoney);
        finishTimes.clear();
        racesEntered += 1;
        if (placing > 0) {
            totalPlace += placing;
            totalPlacings += 1;
        }
        numWorkingCars = 0;
        for (Car car : ShopService.getOwnedCars()) {
            if (!car.getBroken()) {
                numWorkingCars++;
                setRaceCar(car);
            }
        }
        if (racesEntered == seasonLength || (numWorkingCars < 1 && ShopService.getMoney() < 500)) {
            onGameComplete();
        } else if(!test) {
            navigator.launchMainScreen(this);
        } else {
            setTest(false);
        }
    }
    /**calls the screenNavigator to launch the end screen*/
    public void onGameComplete() {
        navigator.launchEndScreen(this);
    }
    /** exits the game*/
    public void onQuitRequested() {
        System.exit(0);
    }
    /** formats the time correctly
     * @return String of the formatted time
     * @param time - the time that will be formatted*/
    public String formatTime(int time) {
        return String.format("Time Passed: %d:%02d hours%n", time / 60, time% 60);
    }


    /** calculates the average placing
     * @return the average placing*/
    public int getAveragePlacing() {
        if (totalPlacings > 0) {
            return totalPlace / totalPlacings;
        } else {
            return 0;
        }
    }

    /**gets default lists of NPC names
     * @return NPCNames - a list of NPC names*/
    public List<String> getNPCNames() {return NPCNames;}
    /**gets default lists of parts
     * @return defaultParts - a list of default parts*/
    public List<Part> getDefaultParts() {return defaultParts;}
    /**gets default lists of races
     * @return defaultRaces - a list of default races*/
    public List<Race> getDefaultRaces() { return defaultRaces; }
    /**gets default lists of cars
     * @return defaultCars- a list of default cars*/
    public List<Car> getDefaultCars() { return defaultCars;}
    /** getter for name
     * @return name - the name of the player*/
    public String getName() {return name;}
    /** updates the prize money
     * @param prizeMoney - the prize money for the race*/
    public void updateTotalPrizeMoney(int prizeMoney) {this.totalPrizeMoney += prizeMoney;}
    /** getter for total prize money
     * @return totalPrizeMoney - the total prize money*/
    public int getTotalPrizeMoney() {return totalPrizeMoney;}
    /** getter for race car
     * @return raceCar - the race car*/
    public Car getRaceCar() {return raceCar;}
    /** setter for race car
     * @param raceCar - the race car*/
    public void setRaceCar(Car raceCar) {this.raceCar = raceCar;}
    /** getter for season length
     * @return seasonLength - the season length*/
    public int getSeasonLength() {return seasonLength;}
    /** getter for races entered
     * @return racedEntered - the races entered*/
    public int getRacesEntered() {return racesEntered;}
    /** setter test
     * @param t - the boolean value of test*/
    public void setTest(boolean t) {test = t;}
    /** setter for total place
     * @param place - the place of the car*/
    public void setTotalPlace(int place) {this.totalPlace += place;}
    /** getter for number of working cars
     * @return numWorkingCars - the number of working cars*/
    public int getNumWorkingCars() {return numWorkingCars;}
    /** setter for total placing
     * @param totalPlacing - the place of the car*/
    public void setTotalPlacing(int totalPlacing) {this.totalPlace = totalPlacing;}
    /** setter for total placings
     * @param totalPlacings - the total placings of the car*/
    public void setTotalPlacings(int totalPlacings) {this.totalPlacings = totalPlacings;}
    /** getter for total placing
     * @return totalPlacing - the total placing*/
    public int getTotalPlacing() {return totalPlace;}
    /** setter for seasonLength
     * @param seasonLength - the length of the season*/
    public void setSeasonLength(int seasonLength) {this.seasonLength = seasonLength;}
    /** setter for number of races entered
     * @param racesEntered - the number of races entered*/
    public void setRacesEntered(int racesEntered) {this.racesEntered = racesEntered;}
}
