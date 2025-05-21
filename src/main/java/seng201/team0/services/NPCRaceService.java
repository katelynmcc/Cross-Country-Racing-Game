package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;


/**
 * NPCRaceService runs a version of the RaceService with the same logic, but decisions already made.
 * Keeps track of NPC finish times
 *
 * @author Hannah and Katelyn
 */
public class NPCRaceService implements Runnable{
    /** a CountDownLatch to keep track of whether the cars have finished*/
    private CountDownLatch finishLatch;
    /** calls an instance of race*/
    private final Race race;
    /** calls an instance of route*/
    private final Route route;
    /** sets a new car*/
    private Car car = new Car();
    /** integer timePassed stores the time passed*/
    private int timePassed;
    /** double distanceProgress */
    private double distanceProgress;
    /** integer fuelLevel stores the cars fuel level*/
    private double fuelLevel;
    /** integer fStopNUm stores the number of fuel stops*/
    int fStopNum;
    /** integer numBreakChances stores the number of chance a car has to break down */
    int numBreakChances = 1;
    /** integer numHitchChances stores the number of chance for a hitchhiker to be picked up*/
    int numHitchChances = 1;
    /** integer id stores a cars id number*/
    private int id;
    /** a CountDownLatch to keep track of whether the cars are ready to start*/
    private CountDownLatch readyLaunch;
    /** a CountDownLatch to keep track of whether the cars have started*/
    private CountDownLatch startLaunch;
    /** a map that stores the finish times for all the cars*/
    private Map<Integer, Integer> finishTimes;
    /** integer finishTime stores a cars finish time*/
    private int finishTime;
    /** integer trueSpeed stores a cars true speed*/
    int trueSpeed;


    /**
     * The RaceService Constructor
     *
     * @param race Race being driven
     * @param route Route being driven
     */
    public NPCRaceService(Race race, Route route) {
        this.race = race;
        this.route = route;
        this.car = new Car();
        this.fuelLevel = car.getFuelEconomy();
        distanceProgress = 0;
        fStopNum = 1;
    }

    /**
     * A RaceService Constructor that is introducing the CountDownLatches from the RaceManager
     *
     * @param id the id number of the NPC
     * @param readyLaunch a countdownLatch signal the raceService will activate when running
     * @param startLaunch a countDownLatch signal that the raceService will wait for.
     * @param race the race chosen by the player
     * @param route the route chosen by the player
     * @param finishTimes a map of finish times for the NPC to add itself to when done
     * @param finishLatch a countdownLatch signal the NPCRaceService will activate when running
     */
    public NPCRaceService(int id, CountDownLatch readyLaunch, CountDownLatch startLaunch, Race race, Route route, Map<Integer, Integer> finishTimes, CountDownLatch finishLatch) {
        this.id = id;
        this.readyLaunch = readyLaunch;
        this.startLaunch = startLaunch;
        this.race = race;
        this.route = route;
        this.finishTimes = finishTimes;
        this.finishLatch = finishLatch;
    }

    /**
     * updates the car fuel level and adds some time passed
     */
    public void refuel() {
        fuelLevel = car.getFuelEconomy();
        timePassed += 18;
    }

    /**
     * startRace() starts a new thread that performs a while loop to slowly progress the NPC's progress in the race.
     * It tracks the distance progress, time, fuel levels, and initiates random events.
     */
    public synchronized void startRace() {
        new Thread(() -> {
            int raceDuration = race.getDuration() * 60;
            trueSpeed = car.getSpeed() - ((4 - car.getHandlingIndex()) * (car.getSpeed() / 10));
            int i = 1;
            while (i <= raceDuration && distanceProgress/route.getDistance() < 1) {
                distanceProgress += (double) trueSpeed / 60; // route.getDistance(); // controller needs this info for progress bar
                if (distanceProgress > 350 * fStopNum && (route.getDistance() - distanceProgress) > 50) { //fuel stops
                    refuel();
                    fStopNum++;
                }
                if (fuelLevel < (double) trueSpeed / 60) {
                    setFinishTime(timePassed);
                    finishTimes.put(id, raceDuration);
                    finishLatch.countDown();
                    break;
                } else {
                    fuelLevel -= ((double) trueSpeed / 60);
                    timePassed += 1;
                }

                Random random = new Random();
                if (distanceProgress > ((double) route.getDistance() / car.getReliability()) * numBreakChances) {
                    numBreakChances++;
                    if (random.nextInt(20) == 0) {
                        finishTimes.put(id, raceDuration);
                        finishLatch.countDown();
                        break;
                    }
                }
                if (route.getTerrain() < 3 && distanceProgress > (300 + (route.getTerrain() * 300)) * numHitchChances) {
                    numHitchChances++;
                    if (random.nextInt(20) <= 1) {
                        timePassed += 30;
                    }
                }
                if (distanceProgress/route.getDistance() > 1){
                    setFinishTime(timePassed);
                    finishTimes.put(id, timePassed);
                    finishLatch.countDown();
                }
                i++;
            }
        }, "NPCRaceThread").start();
    }

    /**
     * Takes the time passed and sets it as the finished time at the end f a players race (natural or because of external circumstances).
     * @param timePassed int - the players time progression in the race
     */
    public void setFinishTime(int timePassed){this.finishTime = timePassed;}

    /**
     * getter for the int parameter finishTime
     * @return the int finishTime
     */
    public int getFinishTime(){return finishTime;}


    /**
     * runs wait and activation of CountDownLatch and starts the NPC's race
     */
    @Override
    public void run() {
        readyLaunch.countDown();
        try {
            startLaunch.await();
            startRace();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    /**getter for race
     * @return race*/
    public Race getRace() {return race;}
    /**getter for route
     * @return route*/
    public Route getRoute() {return route;}
    /**setter for car
     * @param car - a car */
    public void setCar(Car car) {this.car = car;}
    /**getter for car
     * @return car*/
    public Car getCar() {return car;}
    /**getter for fuel Level
     * @return fuelLevel*/
    public double getFuelLevel() {return fuelLevel;}
    /**getter for  the distance Progress
     * @return distanceProgress*/
    public double getDistanceProgress() {return distanceProgress;}
    /**getter for the number of fuel stops
     * @return FStopNum*/
    public int getFStopNum() {return fStopNum;}
    /**setter for fuel level
     * @param fuel - used to set fuel level*/
    public void setFuelLevel(int fuel) {this.fuelLevel = fuel;}
    /**setter for time passed
     * @param timePassed - used to set time passed*/
    public void setTimePassed(int timePassed) {this.timePassed = timePassed;}
    /**getter for time passed
     * @return TimePassed*/
    public int getTimePassed() {return timePassed;}
    /**setter for distance progress
     * @param distanceProgress - used to set distance progress*/
    public void setDistanceProgress(int distanceProgress) {this.distanceProgress = distanceProgress;}
    /**getter for id
     * @return id*/
    public int getID() {return id;}
    /**setter for fuel stops
     * @param FStopNum - used to set fuel stops*/
    public void setFStopNum(int FStopNum) {this.fStopNum = FStopNum;}
    /**setter for true speed
     * @param trueSpeed - used to set true speed*/
    public void setTrueSpeed(int trueSpeed) {this.trueSpeed = trueSpeed;}
    /**getter for true speed
     * @return trueSpeed*/
    public int getTrueSpeed() {return trueSpeed;}
}
