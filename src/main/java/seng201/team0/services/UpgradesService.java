package seng201.team0.services;

import seng201.team0.models.Car;
import seng201.team0.models.Part;
import java.util.Objects;

/**
 * determines whether a selected car can be upgraded by a selected part
 *
 * @author Katelyn
 */
public class UpgradesService {
    /** upgraded is used to hold the outcome of upgrade()*/
    private boolean upgraded = false;
    /** handlingError is used to keep track of the handling error*/
    private boolean handlingError = false;

    /**
     * upgrade() determines whether a selected car can be upgraded by a selected part
     * checks that the car feature that the part is attempting to upgrade is not already at the maximum value
     * if it is already at the maximum value it will keep upgraded as false
     * if the car feature still has room for improvement, upgrade() improves the car's feature by an index in the ArrayList and sets upgraded tp true
     * <p>
     * if upgraded = true calls car.addUpgrade() with the selected part's name, adding the selected part to the list of upgrades installed on the selected car
     * calls part.use() which uses the part, so it can't be used again.
     *
     * @param car - selected car to upgrade
     * @param part - selected part to use
     */
    public void upgrade(Car car, Part part){
        upgraded = false;
        handlingError = false;
        String feature = part.getPartFeature();
        switch (feature) {
            case "fuel economy":
                if (!car.getFuelIsMax()){
                    car.setFuelEconomy(car.getFuelIndex() + 1);
                    upgraded = true;
                }
                break;
            case "top speed":
                if (!car.getSpeedIsMax()) {
                    car.setSpeed(car.getSpeedIndex() + 1);
                    upgraded = true;
                }
                break;
            case "handling":
                if (!car.getHandlingIsMax()) {
                    try {
                        car.setHandling(car.getHandlingIndex() + 1);
                        upgraded = true;
                    } catch (Exception e) {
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
                }
                break;
        }
        if (upgraded) {
            car.addUpgrade(String.valueOf(part.getName()));
            part.use();
        }
    }
    /** gets upgraded boolean
     * @return upgraded */
    public boolean getUpgraded(){return upgraded;}
    /**gets handlingError boolean
     * @return handlingError*/
    public boolean getHandlingError(){return handlingError;}

}
