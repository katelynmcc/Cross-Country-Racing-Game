package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Part;

import java.util.Objects;

public class UpgradesService {
    private boolean upgraded = false;
    private boolean handlingError = false;

    public void upgrade(Car car, Part part){ /*upgrades car*/
        upgraded = false;
        handlingError = false;
        String feature = part.getPartFeature();
        switch (feature) {
            case "fuel economy":
                if (!car.getFuelIsMax()){
                    car.setFuelEconomy(car.getFuelIndex() + 1);
                    upgraded = true;
                    System.out.println(car.getFuelEconomy());
                }
                break;
            case "top speed":
                if (!car.getSpeedIsMax()) {
                    car.setSpeed(car.getSpeedIndex() + 1);
                    System.out.println(car.getSpeed());
                    upgraded = true;
                }
                break;
            case "handling":
                if (!car.getHandlingIsMax()) {
                    try {
                        car.setHandling(car.getHandlingIndex() + 1);
                        System.out.println(car.getHandling());
                        upgraded = true;
                    } catch (Exception e) {
                        System.out.println("Car already has max handling");
                        upgraded = false;
                        handlingError = true;

                    }


                }
                break;
            case "reliability":
                if (!car.getReliabilityIsMax()){
                    String prevReliability = car.getReliabilityString();
                    car.setReliability(car.getReliabilityIndex() + 1);
                    if(Objects.equals(car.getReliabilityString(), prevReliability)) {
                        car.setReliability(car.getReliabilityIndex() + 1);

                    }
                    upgraded = true;
                    System.out.println(car.getReliabilityString());
                    System.out.println(prevReliability);
                }
                break;


        }
        if (upgraded) {
            car.addUpgrade(String.valueOf(part.getName()));
            part.use();
            System.out.println(part.getName() + " has been used");
        }


        }
    public boolean getUpgraded(){return upgraded;}
    public boolean getHandlingError(){return handlingError;}

}
