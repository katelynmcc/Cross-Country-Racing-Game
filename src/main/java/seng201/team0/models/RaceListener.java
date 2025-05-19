package seng201.team0.models;

public interface RaceListener {

    public void onDistanceUpdate(double distanceProgress);
    public void onFuelChange(double newFuel);
    public void onTimePassed(int timePassed);
    public void noFuel();
    public void askForRefuel(double distanceProgress);
    public void notifyNoFuel();
    public void carBreaksDown();
    public void insufficientFunds(String cause);
    public void travellerAppears();
    public void badWeatherEvent();
    public void showStartMessage(int trueSpeed);
    public void onRaceEnded();
}
