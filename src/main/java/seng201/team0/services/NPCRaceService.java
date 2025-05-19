package seng201.team0.services;

import javafx.application.Platform;
import seng201.team0.RaceManager;
import seng201.team0.gui.RaceController;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.Route;

import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;

public class NPCRaceService implements Runnable{
    private CountDownLatch finishLatch;
    private RaceManager raceManager;
    private Race race;
    private Route route;
    private Car car = new Car();
    private RaceController raceController;
    //private Thread userThread;
    private int timePassed;
    private double distanceProgress;
    private double fuelLevel;
    int fStopNum;
    private boolean hasBrokenDown;
    int numBreakChances = 1;
    int numHitchChances = 1;
    private int id;
    private CountDownLatch readyLaunch;
    private CountDownLatch startLaunch;
    private Map<Integer, Integer> finishTimes;
    private int finishTime;
    int trueSpeed;


    public NPCRaceService(RaceManager raceManager, Race race, Route route) {
        this.raceManager = raceManager;
        this.race = race;
        this.route = route;
        this.car = new Car();
        this.fuelLevel = car.getFuelEconomy();
        distanceProgress = 0;
        double timePassed = 0;
        fStopNum = 1;
        hasBrokenDown = false;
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
        fuelLevel = car.getFuelEconomy(); //re-fuelling car, should add 18 mins to progress time
        timePassed += 18;
    }

    public synchronized void startRace() {
        new Thread(() -> {
            int raceDuration = race.getDuration() * 60;
            trueSpeed = car.getSpeed() - ((4 - car.getHandlingIndex()) * (car.getSpeed() / 10));
            int i = 1;
            while (i <= raceDuration && distanceProgress/route.getDistance() < 1) {
                distanceProgress += (double) trueSpeed / 60; // route.getDistance(); // controller needs this info for progress bar
                if (distanceProgress > 300 * fStopNum && (route.getDistance() - distanceProgress) > 50) { //fuel stops
                    refuel();
                    fStopNum++;
                }
                if (fuelLevel < (double) trueSpeed / 60) { //run out of fuel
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
                        System.out.printf("NPC %s broke down\n", this.id);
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
    
    private void setFinishTime(int timePassed){
        this.finishTime = timePassed;
    }
    private int getFinishTime(){
        return finishTime;
    }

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
    
}
