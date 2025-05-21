package seng201.team0.services;

import javafx.application.Platform;
import seng201.team0.gui.RaceController;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.RaceListener;
import seng201.team0.models.Route;

import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

/**
 * RaceService runs all the logic behind the race, and initiates the consequential changes in the javaFX GUI
 * @author Hannah
 */

public class RaceService implements Runnable{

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
    int numBreakChances = 1;
    int numHitchChances = 1;
    int numWeatherChances = 1;
    int trueSpeed;
    private CountDownLatch readyLaunch;
    private CountDownLatch startLaunch;
    private int finishTime;
    private int loopControlNum = 0;
    private boolean test = false;

    /**
     * The RaceService Constructor
     * @param race Race being driven
     * @param route Route being driven
     * @param car the players car
     */
    public RaceService(Race race, Route route, Car car) {
        this.race = race;
        this.route = route;
        this.car = car;
        this.fuelLevel = car.getFuelEconomy();
        distanceProgress = 0;
        fStopNum = 1;
        hasBrokenDown = false;
    }

    /**
     * A RaceService Constructor that is introducing the CountDownLatches from the RaceManager
     * @param readyLaunch a countdownLatch signal the raceService will activate when running
     * @param startLaunch a countDownLatch signal that the raceService will wait for.
     */
    public RaceService(CountDownLatch readyLaunch, CountDownLatch startLaunch) {
        this.readyLaunch = readyLaunch;
        this.startLaunch = startLaunch;
    }

    /**
     * Adds the provided RaceController as a listener so that changes can be shown on the Javafx GUI
     * @param listener RaceListener Interface
     * @author Hannah
     */
    public void addListener(RaceListener listener) {
        this.listener = listener;
    }

    /**
     * initializes our isPaused attribute that is used to 'pause' race progression when event occur so the play can react.
     */
    private final AtomicBoolean isPaused = new AtomicBoolean(false);

    /**
     * Runnable tasks, needed to communicate changes in a way that they can be passed to the JavaFX Thread
     */
    Runnable updateScreenState = () -> {
        listener.onDistanceUpdate(distanceProgress);
        listener.onFuelChange(fuelLevel);
        listener.onTimePassed(timePassed);
    };

    Runnable askForRefuel = () -> {
        isPaused.getAndSet(true);
        listener.askForRefuel(distanceProgress);
    };

    Runnable carBreaksDown = () -> {
        isPaused.getAndSet(true);
        hasBrokenDown = true;
        listener.carBreaksDown();
    };

    Runnable notifyNoFuel = () -> listener.notifyNoFuel();

    Runnable travellerAppears = () -> {
        isPaused.getAndSet(true);
        listener.travellerAppears();
    };

    Runnable badWeather = () -> {
        isPaused.getAndSet(true);
        listener.badWeatherEvent();
    };

    Runnable showStartMessage = () -> {
        isPaused.getAndSet(true);
        listener.showStartMessage(trueSpeed);
    };

    Runnable notifyNoTime = () -> {
        listener.noTimeLeft();
    };

    Runnable completeRace = () -> listener.onRaceEnded();

    /**
     * refuel() updates the car fuel level, adds some time passed, tells the RaceController to update its visuals for the user, then 'unpauses' the race
     */
    public void refuel() {
        if (ShopService.getMoney() < 50) {
            listener.insufficientFunds("fuel");
        } else {
            ShopService.setMoney(ShopService.getMoney() - 50);
            fuelLevel = car.getFuelEconomy();
            timePassed += 18;
            if (!test) {
            listener.refueledCar();
            listener.onFuelChange(fuelLevel);
            listener.onTimePassed(timePassed);
            }
        }
        isPaused.getAndSet(false);
        setTest(false);
    }

    /**
     * fixCar() checks if the user has enough money to fix their car, if not it will tell RaceController to tell the user.
     * Otherwise, it will take money from the user, update the cars state to not broken, and resume the race.
     */
    public void fixCar() {
        if (ShopService.getMoney() < 500) {
            listener.insufficientFunds("break");
        } else {
            ShopService.setMoney(ShopService.getMoney() - 500);
            if (!test) {
                listener.fixedCar();
            }
            car.setBroken(false);
        }
        isPaused.getAndSet(false);
        setTest(false);
    }

    /**
     * takeTraveller() adds 100 to the users money and 30 minutes to their race time
     * Also unpauses the race.
     */
    public void takeTraveller() {
        ShopService.setMoney(ShopService.getMoney() + 100);
        timePassed += 30;
        isPaused.getAndSet(false);
    }

    /**
     * noAction() tells the RaceService to continue the race, is used when the user chooses to take no action when given options
     */
    public void noAction() {
        isPaused.getAndSet(false);
    }

    /**
     * startRace() starts a new thread that performs a while loop to slowly progress the users progress in the race.
     * It tracks the distance progress, time, fuel levels, and initiates random events.
     */
    public synchronized void startRace() {
        new Thread(() -> {
            addListener(this.raceController);
            int raceDuration = race.getDuration() * 60; ///converting the duration from hours to minutes
            trueSpeed = car.getSpeed() - ((4 - car.getHandlingIndex()) + route.getTerrain()) * (car.getSpeed() / 20);
            //int i = 0;
            /// alter car speed to be impacted by terrain & car handling --> notification on screen that they have to click OK to unpause
            while (loopControlNum <= raceDuration && distanceProgress/route.getDistance() <= 1) {
                /// checking if waiting on user choice to continue race progression e.g. fuel up
                if (loopControlNum < 1  && trueSpeed != car.getSpeed()) {
                    Platform.runLater(() -> showStartMessage.run());
                    loopControlNum += 1;
                    continue;
                }
                if (isPaused.get()) {
                    continue;
                }
                if (distanceProgress == 0 && trueSpeed == car.getSpeed() && route.getTerrain() > 0 ) {
                    Platform.runLater(() -> showStartMessage.run());
                }
                /// updating distanceProgress based on car travel every 1 minute
                distanceProgress += (double) trueSpeed / 60; // route.getDistance(); // controller needs this info for progress bar
                if (distanceProgress >= route.getDistance()) {
                    Platform.runLater(() -> completeRace.run());
                    setFinishTime(timePassed);
                    break;
                }
                /// every 350kms pops up a fuel stop
                if (distanceProgress > 350 * fStopNum && (route.getDistance() - distanceProgress) > 50) { //fuel stops
                    Platform.runLater(() -> askForRefuel.run());
                    fStopNum++;
                }
                /// checks whether car has enough fuel to drive
                if (fuelLevel < (double) trueSpeed / 60) { //if run out of fuel
                    Platform.runLater(() -> notifyNoFuel.run());
                    setFinishTime(1);
                    break; ///ends the race if no fuel
                } else {
                    fuelLevel -= ((double) trueSpeed / 60);
                    timePassed += 1;
                }
                if (timePassed >= raceDuration) {
                    Platform.runLater(() -> notifyNoTime.run());
                    setFinishTime(1);
                    break;
                }
                /// checks whether car is broken
                if (car.getBroken()) {
                    // car is broken
                    setFinishTime(1);
                    break; ///ends the race if no fuel
                }
                /// random events are called here
                Random random = new Random();
                /// determines chance of breakdown based on car reliability 5 = 5 chances, 1 = 1 chance
                if (!hasBrokenDown && (distanceProgress > ((double) route.getDistance() / car.getReliability()) * numBreakChances)
                        && (route.getDistance() - distanceProgress) > 50) {
                    numBreakChances++;
                    if (random.nextInt(11) <= 10) {
                        car.setBroken(true); //car breaks down
                        Platform.runLater(() -> carBreaksDown.run());
                    }
                }
                /// The stranded traveller, frequency of chance is based on terrain & distance, and then a same chance as breakdown
                if (distanceProgress > (100 + (route.getTerrain() * 100)) * numHitchChances
                        && (route.getDistance() - distanceProgress) > 150) {
                    numHitchChances++;
                    if (random.nextInt(11) <= 4) { /// 50% chance
                        Platform.runLater(() -> travellerAppears.run());
                    }
                }
                /// weather event, more likely to happen when terrain is worse.
                if (distanceProgress > (((double) route.getDistance() / route.getTerrain() + 1) * numBreakChances)
                        && (route.getDistance() - distanceProgress) > 100) {
                    numWeatherChances++;
                    if (random.nextInt(11) <= 1) {
                        Platform.runLater(() -> badWeather.run());
                        setFinishTime(1);
                        break;
                    }
                }
                Platform.runLater(() -> updateScreenState.run());
                /// adds the tangible progression of time for user
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                loopControlNum++;
            }
        }, "PlayerThread").start();
    }

    /**
     * setFinishTime() takes the time passed and sets it as the finished time at the end f a players race (natural or because of external circumstances).
     * @param timePassed int - the players time progression in the race
     */
    public void setFinishTime(int timePassed){
        this.finishTime = timePassed;
    }

    /**
     * getFinishTime() is a getter for the int parameter finishTime
     * @return the int finishTime
     */
    public int getFinishTime() {
        return finishTime;
    }

    /**
     * Overridden run() method to add countdown and await features.
     */
    @Override
    public void run() {
        readyLaunch.countDown();
        try {
            startLaunch.await();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }


    public Race getRace() {return race;}
    public Route getRoute() {return route;}
    public void setCar(Car testCar) {this.car = testCar;}
    public Car getCar() {return car;}
    public double getFuelLevel() {return fuelLevel;}
    public double getDistanceProgress() {return distanceProgress;}
    public int getFStopNum() {return fStopNum;}
    public CountDownLatch getReadyLaunch() {return readyLaunch;}
    public CountDownLatch getStartLaunch() {return startLaunch;}
    public void setTest(boolean test) {this.test = test;}
    public boolean isTest() {return test;}
    public void setFuelLevel(int i) {this.fuelLevel = i;}
    public void setTimePassed(int i) {this.timePassed = i;}
    public int getTimePassed() {return timePassed;}
    public void setDistanceProgress(int i) {this.distanceProgress = i;}
    public void setFStopNum(int i) {this.fStopNum = i;}
    public void setTrueSpeed(int i) {this.trueSpeed = i;}
    public int getTrueSpeed() {return trueSpeed;}
    public boolean getHasBrokenDown() {return hasBrokenDown;}
}