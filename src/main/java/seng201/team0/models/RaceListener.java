package seng201.team0.models;

public interface RaceListener {

    void onDistanceUpdate(double distanceProgress);
    void onFuelChange(double newFuel);
    void onTimePassed(int timePassed);
    void askForRefuel(double distanceProgress);
    void notifyNoFuel();
    void refueledCar();
    void carBreaksDown();
    void fixedCar();
    void insufficientFunds(String cause);
    void travellerAppears();
    void badWeatherEvent();
    void showStartMessage(int trueSpeed);
    void onRaceEnded();
}