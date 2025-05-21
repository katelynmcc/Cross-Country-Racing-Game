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
    private CountDownLatch finishLatch;
    /// the race chosen to
    private final Race race;
    private final Route route;
    private Car car = new Car();
    private int timePassed;
    private double distanceProgress;
    private double fuelLevel;
    int fStopNum;
    int numBreakChances = 1;
    int numHitchChances = 1;
    private int id;
    private CountDownLatch readyLaunch;
    private CountDownLatch startLaunch;
    private Map<Integer, Integer> finishTimes;
    private int finishTime;
    int trueSpeed;


    public NPCRaceService(Race race, Route route) {
        this.race = race;
        this.route = route;
        this.car = new Car();
        this.fuelLevel = car.getFuelEconomy();
        distanceProgress = 0;
        fStopNum = 1;
    }

    public NPCRaceService(int id, CountDownLatch readyLaunch, CountDownLatch startLaunch, Race race, Route route, Map<Integer, Integer> finishTimes, CountDownLatch finishLatch) {
        this.id = id;
        this.readyLaunch = readyLaunch;
        this.startLaunch = startLaunch;
        this.race = race;
        this.route = route;
        this.finishTimes = finishTimes;
        this.finishLatch = finishLatch;
    }


    public void refuel() {
        fuelLevel = car.getFuelEconomy();
        timePassed += 18;
    }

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
    
    public void setFinishTime(int timePassed){this.finishTime = timePassed;}
    public int getFinishTime(){return finishTime;}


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

    public Race getRace() {return race;}
    public Route getRoute() {return route;}
    public void setCar(Car testCar) {this.car = testCar;}
    public Car getCar() {return car;}
    public double getFuelLevel() {return fuelLevel;}
    public double getDistanceProgress() {return distanceProgress;}
    public int getFStopNum() {return fStopNum;}
    public void setFuelLevel(int i) {this.fuelLevel = i;}
    public void setTimePassed(int i) {this.timePassed = i;}
    public int getTimePassed() {return timePassed;}
    public void setDistanceProgress(int i) {this.distanceProgress = i;}
    public int getID() {return id;}

    public void setFStopNum(int i) {this.fStopNum = i;}
    public void setTrueSpeed(int i) {this.trueSpeed = i;}
    public int getTrueSpeed() {return trueSpeed;}
}
