package seng201.team0.services;
/*
import java.util.Observable;
import seng201.team0.gui.RaceController;
import seng201.team0.gui.ScreenController;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.Route;


public class RacerThread extends Observable implements Runnable {

    private final Route route;
    private final Race race;
    private final Car car;
    private int timePassed;
    private double distanceProgress;
    private double fuelLevel;
  //  private final RaceController raceController;

    public RacerThread(Race race, Route route, Car car) {
        this.race = race;
        this.route = route;
        this.car = car;
        this.fuelLevel = car.getFuelEconomy();
        //this.raceController = raceController;
    }

    public void decreaseFuelLevel(int amount) {
        fuelLevel -= amount;
        setChanged();
        notifyObservers(fuelLevel);
    }

    public void reFuel() {
        fuelLevel = car.getFuelEconomy();
        setChanged();
        notifyObservers(fuelLevel);
    }

    @Override
    public void run() {
        timePassed = 0;
        int raceDuration = race.getDuration() * 60;
        System.out.printf("Racer thread #%s started%n", Thread.currentThread().getName());
        for (int i = 1; distanceProgress < 1; i++) { // runs loop for every 6 'minutes' of race duration (in seconds)
            if (i > raceDuration) {
                break;
            }
            distanceProgress += ((double) car.getSpeed() / 10) / route.getDistance(); // controller needs this info for progress bar
            if (fuelLevel < ((double) car.getSpeed() / 10)) { //this will later also need to be checking whether the fuel is enough to get to the next fuel station
                System.out.printf("Not enough fuel, refuelling takes 18 minutes", fuelLevel, ((double) car.getSpeed() / 10));
                fuelLevel = car.getFuelEconomy(); //re-fuelling car, should add 18 mins to progress time
                timePassed += 18;
            } else {
                fuelLevel -= ((double) car.getSpeed() / 10);
                timePassed += 6;
            }
            System.out.println("Distance progress: " + distanceProgress + " loop: " + i);
            System.out.printf("Fuel level: %s km remaining%n", (int) fuelLevel);
            System.out.printf("Time Passed: %d:%02d hours%n", timePassed / 60, timePassed % 60);
            System.out.printf("Time remaining: %d:%02d hours%n", (raceDuration - timePassed) /60, (raceDuration - timePassed) % 60);
            //raceController.updateStats(fuelLevel, timePassed);
            try {
                Thread.sleep(300);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }

            //random events: pic up a passenger adds 30 mins, gain $100?
            //fuel up adds 18 mins, gain full tank
        }
    }

    public synchronized double getDistanceProgress() {
        return distanceProgress;
    }

    public synchronized double getFuelLevel() {
        return fuelLevel;
    }

    public synchronized int getTimePassed() {
        return timePassed;
    }

}

 */
