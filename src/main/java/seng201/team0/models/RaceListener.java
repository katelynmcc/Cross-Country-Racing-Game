package seng201.team0.models;

/**
 * a listener interface meant for use between the RaceController class and the RaceService
 *
 * @author Hannah
 */
public interface RaceListener {

    /**
     * passes a change in distance progress to the listener
     * @param distanceProgress the new amount of distance travelled
     */
    void onDistanceUpdate(double distanceProgress);

    /**
     * passes a change in fuel levels to the listener
     * @param newFuel the new amount of fuel remaining in the car
     */
    void onFuelChange(double newFuel);

    /**
     * passes a change in time to the listener
     * @param timePassed the new amount of time that has passed
     */
    void onTimePassed(int timePassed);

    /**
     * initiates a notification of a fuel stop to the user through the listener
     * @param distanceProgress the distance progressed, used to display when the next fuel stop will be
     */
    void askForRefuel(double distanceProgress);

    /**
     * alerts the listener to notify the user they have run out of fuel
     */
    void notifyNoFuel();

    /**
     * alerts listener to remove fuel stop notifications
     */
    void refueledCar();

    /**
     * alerts the listener to notify the user their car has broken down
     */
    void carBreaksDown();

    /**
     * alerts the listener to remove broken down car notifications
     */
    void fixedCar();

    /**
     * alerts the listener to notify the user they do not have enough money for the action they tried to perform
     * @param cause the thing they do not have enough money for
     */
    void insufficientFunds(String cause);

    /**
     * alerts the listener to notify the user that a traveller has appeared
     */
    void travellerAppears();

    /**
     * alerts the listener to notify the user that bad weather has affected their route
     */
    void badWeatherEvent();

    /**
     * alerts the listener to notify the user that their car will not drive at full speed due to terrain and/or car handling
     * @param trueSpeed the new terrain/handling adjusted car speed
     */
    void showStartMessage(int trueSpeed);

    /**
     * alerts the listener to set all status labels to reflect race completion,
     *
     */
    void onRaceEnded();

    /**
     * alerts the listener to notify the player that they have run out of time to complete the race
     */
    void noTimeLeft();
}