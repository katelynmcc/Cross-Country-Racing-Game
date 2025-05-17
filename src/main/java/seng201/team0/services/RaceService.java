package seng201.team0.services;

import javafx.application.Platform;
import seng201.team0.RaceManager;
import seng201.team0.gui.RaceController;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.RaceListener;
import seng201.team0.models.Route;

import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class RaceService implements Runnable{

    private RaceManager raceManager;

    private Race race;
    private Route route;
    private Car car;
    private RaceController raceController;
    private RaceListener listener;
    //private Thread userThread;
    private int timePassed;
    private double distanceProgress;
    private double fuelLevel;
    int fStopNum;
    private boolean hasBrokenDown;
    int numOfEvents = 1;
    private CountDownLatch readyLaunch;
    private CountDownLatch startLaunch;
    private int finishTime;

    public RaceService(RaceManager raceManager, Race race, Route route, Car car, RaceController raceController) {
        this.raceManager = raceManager;
        this.race = race;
        this.route = route;
        this.car = car;
        this.fuelLevel = car.getFuelEconomy();
        this.raceController = raceController;

        distanceProgress = 0;
        double timePassed = 0;
        fStopNum = 1;
        hasBrokenDown = false;
        //this.userThread = new Thread(new RacerThread(race, route, car), "User");
    }

    public RaceService(CountDownLatch readyLaunch, CountDownLatch startLaunch) {
        this.readyLaunch = readyLaunch;
        this.startLaunch = startLaunch;
    }

    public void addListener(RaceListener listener) {
        this.listener = listener;
    }

    /**
     * makes an update of the thing
     * @author Hannah
     */

    private final AtomicBoolean isPaused = new AtomicBoolean(false);

    Runnable updateScreenState = () -> {
        listener.onDistanceUpdate(distanceProgress);
        listener.onFuelChange(fuelLevel);
        listener.onTimePassed(timePassed);
    };

    Runnable askForRefuel = () -> {
        //pause thing
        isPaused.getAndSet(true);
        listener.askForRefuel(distanceProgress);
        //listener.noFuel();
    };

    Runnable carBreaksDown = () -> {
        isPaused.getAndSet(true);
        hasBrokenDown = true;
        listener.carBreaksDown();
    };

    Runnable notifyNoFuel = () -> {
        listener.notifyNoFuel();
    };

    public void refuel() {
        fuelLevel = car.getFuelEconomy(); //re-fuelling car, should add 18 mins to progress time
        timePassed += 18;
        listener.onFuelChange(fuelLevel);
        listener.onTimePassed(timePassed);
        isPaused.set(false);
    }

    public void fixCar() {
        if (raceManager.getMoney() < 500) {
            listener.insufficientFunds();
        } else {
            raceManager.setMoney(raceManager.getMoney() - 500);
            car.setBroken(false);
            isPaused.set(false);
        }
    }

    public void noAction() {
        isPaused.set(false);
    }

    public synchronized void startRace() {
        new Thread(() -> {
            addListener(this.raceController);
            System.out.println("Starting Race");
            int raceDuration = race.getDuration() * 60;
            //System.out.printf("Racer thread #%s started%n", Thread.currentThread().getName());
            int i = 1;
            while (i <= raceDuration && distanceProgress/route.getDistance() < 1) {
                if (isPaused.get()) {
                    continue;
                }

                System.out.println("Starting loop " + i + " of " + raceDuration);
                distanceProgress += (double) car.getSpeed() / 10; // route.getDistance(); // controller needs this info for progress bar
                System.out.println(distanceProgress + " should be less than " + (200 * fStopNum));
                if (distanceProgress > 300 * fStopNum && (route.getDistance() - distanceProgress) > 50) { //fuel stops
                    Platform.runLater(() -> {askForRefuel.run();});
                    fStopNum++;
                }
                if (fuelLevel < (double) car.getSpeed() / 10) { //run out of fuel
                    System.out.println("Not enough fuel");
                    Platform.runLater(() -> {notifyNoFuel.run();});
                    break;
                } else {
                    fuelLevel -= ((double) car.getSpeed() / 10);
                    timePassed += 6;
                }

                Random random = new Random();
                System.out.println(String.format("%s & %s > %s numEvents: %s", !hasBrokenDown ? "True" : "Breakable",
                        distanceProgress, (distanceProgress / car.getReliability()) * numOfEvents, numOfEvents));
                if (!hasBrokenDown && (distanceProgress > (route.getDistance() / car.getReliability()) * numOfEvents)) {
                    numOfEvents++;
                    if (random.nextInt(11) <= 3) {
                        hasBrokenDown = true;
                        car.setBroken(true); //car breaks down
                        Platform.runLater(() -> {carBreaksDown.run();});
                    }
                }
                if (distanceProgress/route.getDistance() > 1){
                    setFinishTime(timePassed);
                }
                //random events go here!

                Platform.runLater(() -> {
                    updateScreenState.run();
                });
                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                //   raceExecutor.killExecutor();
                i++;
            }
        }, "RacerThread").start();


        //random events: pic up a passenger adds 30 mins, gain $100?
        //fuel up adds 18 mins, gain full tank
        }
    public void setFinishTime(int timePassed){
        this.finishTime = timePassed;
    }
    public int getTimePassed() {
        return timePassed;
    }
    @Override
    public void run() {
        readyLaunch.countDown();
        try {
            startLaunch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}