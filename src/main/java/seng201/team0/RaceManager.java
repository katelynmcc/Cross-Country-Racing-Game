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
    private String name;
    private int totalPrizeMoney;
    private int seasonLength;
    private int racesEntered;
    private final List<Car> defaultCars = new ArrayList<>();
    private final List<Part> defaultParts = new ArrayList<>();
    private ScreenNavigator navigator;
    private final List<Race> defaultRaces = new ArrayList<>();
    private Car raceCar;
    private final Map<Integer, Integer> finishTimes = new ConcurrentHashMap<>();
    private final List<String> NPCNames = new ArrayList<>();
    private int totalPlace;
    private int totalPlacings;
    private boolean test = false;
    private int numWorkingCars;


    /**
     * Creates a new RaceManager, with default cars, parts, and races always present.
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
        //need to create a default list of parts, cars, and races.
        navigator.launchWelcomeScreen(this);
    }

    public RaceManager() {
    }

    public void onGameStart() {
        navigator.launchSetupScreen(this);
    }

    /**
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

    public void onCarSetupComplete(List<Car> cars) {
        raceCar = cars.getFirst();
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

    public void onReturnToMainRequested() {
        navigator.launchMainScreen(this);
    }

    public void startRace(Race race, Route route) {
        int entries = race.getEntries();
        CountDownLatch readyLaunch = new CountDownLatch(entries + 1);
        CountDownLatch startLaunch = new CountDownLatch(1);
        CountDownLatch finishLatch = new CountDownLatch(entries);
        RaceController controller = navigator.launchRaceScreen(this, race, route, raceCar);
        PauseTransition pause = new PauseTransition(Duration.millis(100));

        pause.setOnFinished(event -> new Thread(() -> {
            int playerTime;
            new Thread(new RaceService(readyLaunch, startLaunch/*, userFinished)*/)).start();
            for(int i = 1; i <= entries; i++) {
                new Thread(new NPCRaceService(i, readyLaunch, startLaunch, race, route, finishTimes, finishLatch)).start();
            }
            try {
                readyLaunch.await();
                System.out.println("All cars ready. start race");
                startLaunch.countDown();
                Platform.runLater(() -> controller.getRaceService().startRace());
                try {
                    finishLatch.await();
                   // userFinished.await();
                    System.out.println("All cars have finished, finishLatch.await() fulfilled");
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
            System.out.println("Player time: " + formatTime(playerTime));
            shuffle(NPCNames);
            finishTimes.put(0, playerTime);
        }).start());
        pause.play();
      //start race from here
    }

    public void onRaceComplete(Race race, Route route, String reasonFailed) {
        navigator.launchResultsScreen(this, race, route, finishTimes, reasonFailed);
    }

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
            }
            System.out.println(numWorkingCars);
        }
        if (racesEntered == seasonLength || (numWorkingCars < 1 && ShopService.getMoney() < 500)) {
            onGameComplete();
        } else if(!test) {
            navigator.launchMainScreen(this);
        } else {
            setTest(false);
        }
    }

    public void onGameComplete() {
        navigator.launchEndScreen(this);
    }

    public void onQuitRequested() {
        System.exit(0);
    }

    public void onPlayAgainRequested() {
        System.exit(0);
        String[] args = {};
        App.main(args);
    }


    public String formatTime(int time) {
        return String.format("Time Passed: %d:%02d hours%n", time / 60, time% 60);
    }

    public String getName() {return name;}

    public List<String> getNPCNames() {
        return NPCNames;
    }

    public void updateTotalPrizeMoney(int prizeMoney) {
        this.totalPrizeMoney += prizeMoney;
    }
    public int getTotalPrizeMoney() {
        return totalPrizeMoney;
    }

    public Car getRaceCar() {return raceCar;}
    public void setRaceCar(Car raceCar) {this.raceCar = raceCar;}

    public int getSeasonLength() {
        return seasonLength;
    }

    public int getRacesEntered() {
        return racesEntered;
    }

    public int getAveragePlacing() {
        if (totalPlacings > 0) {
            return totalPlace / totalPlacings;
        } else {
            return 0;
        }
    }
    public List<Part> getDefaultParts() {
        return defaultParts;
    }

    public List<Race> getDefaultRaces() { return defaultRaces; }
    public List<Car> getDefaultCars() { return defaultCars;}
    public void setTest(boolean t) {test = t;}
    public void setTotalPlace(int place) {this.totalPlace += place;}
    public int getNumWorkingCars() {return numWorkingCars;}
    public void setTotalPlacing(int i) {this.totalPlace = i;}
    public void setTotalPlacings(int i) {this.totalPlacings = i;}
    public int getTotalPlacing() {return totalPlace;}
    public int getTotalPlacings() {return totalPlacings;}
    public void setSeasonLength(int i) {this.seasonLength = i;}
    public void setRacesEntered(int i) {this.racesEntered = i;}
}
