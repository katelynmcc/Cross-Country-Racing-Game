package seng201.team0.models;

public interface RaceListener {

    public void onDistanceUpdate(double distanceProgress);
    public void onFuelChange(double newFuel);
    public void onTimePassed(int timePassed);

}
