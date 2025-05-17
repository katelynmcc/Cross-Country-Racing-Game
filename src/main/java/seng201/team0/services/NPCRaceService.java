package seng201.team0.services;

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
    int numOfEvents = 1;
    private int id;
    private CountDownLatch readyLaunch;
    private CountDownLatch startLaunch;
    private Map<Integer, Integer> finishTimes;
    private int finishTime;

    public NPCRaceService(RaceManager raceManager, Race race, Route route) {
        this.raceManager = raceManager;
        this.race = race;
        this.route = route;
        this.car = new Car();
        this.fuelLevel = car.getFuelEconomy();
        this.raceController = raceController;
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

    private final AtomicBoolean isPaused = new AtomicBoolean(false);


    public void refuel() {
        fuelLevel = car.getFuelEconomy(); //re-fuelling car, should add 18 mins to progress time
        timePassed += 18;
        isPaused.set(false);
    }

    public synchronized void startRace() {
        new Thread(() -> {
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
                    refuel();
                    fStopNum++;
                }
                if (fuelLevel < (double) car.getSpeed() / 10) { //run out of fuel
                    System.out.println("Not enough fuel");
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
                    }
                }
                if (distanceProgress/route.getDistance() > 1){
                    setFinishTime(timePassed);
                    finishTimes.put(id, timePassed);
                    System.out.println("########################################" + timePassed);
                    finishLatch.countDown();
                }
                //random events go here!

                try {
                    Thread.sleep(200);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
                //   raceExecutor.killExecutor();
                i++;
            }
        }, "NPCRaceThread").start();


        //random events: pic up a passenger adds 30 mins, gain $100?
        //fuel up adds 18 mins, gain full tank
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
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        System.out.println("Car" + this.id);
        startRace();
    }
    
}
