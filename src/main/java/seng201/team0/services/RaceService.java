package seng201.team0.services;

import javafx.application.Platform;
import seng201.team0.gui.RaceController;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.RaceListener;
import seng201.team0.models.Route;

public class RaceService {

    private Race race;
    private Route route;
    private Car car;
    private final RaceController raceController;
    private RaceListener listener;
    //private Thread userThread;
    private int timePassed;
    private double distanceProgress;
    private double fuelLevel;

    public RaceService(Race race, Route route, Car car, RaceController raceController) {
        this.race = race;
        this.route = route;
        this.car = car;
        this.fuelLevel = car.getFuelEconomy();
        this.raceController = raceController;
        distanceProgress = 0;
        double timePassed = 0;
        //this.userThread = new Thread(new RacerThread(race, route, car), "User");
    }

    public void addListener(RaceListener listener) {
        this.listener = listener;
    }

    /**
     * makes an update of the thing
     * @author Hannah
     */

    Runnable updateScreenState = () -> {
        listener.onDistanceUpdate(distanceProgress);
        listener.onFuelChange(fuelLevel);
        listener.onTimePassed(timePassed);
    };

    public synchronized void startRace() {
        new Thread(() -> {
            RaceExecutor raceExecutor = new RaceExecutor();
            //raceExecutor.addTask(updateDistanceProg);
            addListener(this.raceController);
            System.out.println("Starting Race");
            int raceDuration = race.getDuration() * 60;
            //System.out.printf("Racer thread #%s started%n", Thread.currentThread().getName());
            for (int i = 1; distanceProgress < 1; i++) { // runs loop for every 6 'minutes' of race duration (in seconds)
                System.out.println("Starting loop " + i + " of " + raceDuration);
                if (i > raceDuration) {
                    break;
                } else {
                    distanceProgress += ((double) car.getSpeed() / 10) / route.getDistance(); // controller needs this info for progress bar
                    if (fuelLevel < ((double) car.getSpeed() / 10)) { //this will later also need to be checking whether the fuel is enough to get to the next fuel station
                        System.out.println("Not enough fuel, refuelling takes 18 minutes");
                        fuelLevel = car.getFuelEconomy(); //re-fuelling car, should add 18 mins to progress time
                        timePassed += 18;
                    } else {
                        fuelLevel -= ((double) car.getSpeed() / 10);
                        timePassed += 6;
                    }
                    System.out.println("Race prog: " + distanceProgress);
                    Platform.runLater(() -> {
                        updateScreenState.run();
                    });
                    try {
                        Thread.sleep(200);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    raceExecutor.killExecutor();
                    }
            }
        }, "RaceThread").start();

        //random events: pic up a passenger adds 30 mins, gain $100?
        //fuel up adds 18 mins, gain full tank
        }
    }