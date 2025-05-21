package seng201.team0.services;

import seng201.team0.models.Car;

import java.util.Objects;
import java.util.Random;

/**
 * determines the cars stats based on the difficulty and a randomizer
 *
 * @author Katelyn
 */
public class CarService {
    /** statCounter is used to keep a running total of the chosenValues to determine buyPrice */
    private static int statCounter = 0;
    /**
     * carRandomizerInt() determines a car's integer stats based on the chosen difficulty.
     * if the difficulty is set to Easy (0), the stats will be chosen from the upper half of the sorted array guaranteeing that the stats will always be good, making the game easier
     * if the difficulty is set to Normal (1), the stats will be chosen from the middle of the sorted array
     * if the difficulty is set to Hard (2), the stats will be chosen from the lower half of the sorted array guaranteeing poor stats, making the game harder
     * <p>
     * carRandomizerInt() sections off the array into 3 sections, upper, middle, and lower
     * based off of the difficulty the section upper and lower bounds will be set
     * a random number between the section bounds is then generated and stored as chosenValue
     * the stats are then set, calling the setter for the selected feature with chosenValue
     * statCounter is increased by chosenValue
     * returns the value at the array index[chosenValue]
     *
     * @param car - a new car that carRandomizer is generating stats for
     * @param array - the stat array that each stat value will be chosen from
     * @param difficulty - chosen difficulty, used to determine the chosen values
     * @param feature - the feature of the car that the stat is being generated for
     * @param random an instance of a random to generate random numbers
     *
     * @return semi-random integer representing the level of a car attribute
     */
    public static int carRandomizerInt(Car car, int[] array, int difficulty, Random random, String feature) {
        int len = array.length;
        int sectionSize = len / 2;
        int middle = len / 4;
        int lower;
        int upper;
        if (difficulty == 0) {
            lower = len - sectionSize;
            upper = len;
        } else if (difficulty == 1) {
            upper = len - middle;
            lower = middle;
        } else {
            upper = sectionSize;
            lower = 0;
        }
        int chosenValue = lower + random.nextInt(upper - lower);
        if (Objects.equals(feature, "fuelEconomy")) {
            car.setFuelEconomy(chosenValue);
        } else if (Objects.equals(feature, "speed")){
            car.setSpeed(chosenValue);
        } else if (Objects.equals(feature, "reliability")){
            car.setReliability(chosenValue);
        }
        statCounter += chosenValue;
        return array[chosenValue];
    }

    /**
     * carRandomizerString() determines a car's String stats based on the chosen difficulty.
     * if the difficulty is set to Easy (0), the handling will be chosen from the upper half of the sorted array HANDLING guaranteeing that the handling will always be good, making the game easier
     * if the difficulty is set to Normal (1), the handling will be chosen from the middle of the sorted array
     * if the difficulty is set to Hard (2), the handling will be chosen from the lower half of the sorted array HANDLING guaranteeing poor handling, making the game harder
     * <p>
     * carRandomizerInt() sections off the array into 3 sections, upper, middle, and lower
     * based off of the difficulty the section upper and lower bounds will be set
     * a random number between the section bounds is then generated and stored as chosenValue
     * the handling is then set, calling the setter for handling with chosenValue
     * statCounter is increased by chosenValue
     * returns the value at the HANDLING[chosenValue]
     *
     * @param car - a new car that carRandomizer is generating handling for
     * @param array - the stat HANDLING that the handling will be chosen from
     * @param difficulty - chosen difficulty, used to determine the chosen values
     * @param random an instance of a random to generate random numbers
     *
     * @return semi-random string representing the level of a car attribute
     */
    public static String carRandomizerString(Car car, String[] array, int difficulty, Random random) {
        int len = array.length;
        int sectionSize = len / 2;
        int middle = len / 4;
        int lower;
        int upper;
        if (difficulty == 0) {
            lower = len - sectionSize;
            upper = len;
        } else if (difficulty == 1) {
            upper = len - middle;
            lower = middle;
        } else {
            upper = sectionSize;
            lower = 0;
        }
        int chosenValue = lower + random.nextInt(upper - lower);
        car.setHandlingIndex(chosenValue);
        statCounter += chosenValue;
        return array[chosenValue];

    }

    /**
     * priceCalculator() calculates the buyPrice of a car based off of its chosen stats and the difficulty
     * if the difficulty is 0 and the statCounter is less than or equal to 19, the buyPrice of that car will be set to $1000 etc.
     * after each use, statCounter is reset to 0
     *
     * @param difficulty - the chosen difficulty
     * @return price
     */
    public static int priceCalculator(int difficulty) {
        int price;
        if (difficulty == 0) {
            if (statCounter <= 19){
                price =  1000;
            } else if (statCounter <= 21) {
                price = 2000;
            } else if (statCounter <= 23){
                price = 3500;
            } else {
                price = 4750;
            }
        } else if (difficulty == 1) {
            if (statCounter <= 10){
                price = 3500;
            } else if (statCounter <= 14) {
                price = 4750;
            } else if (statCounter <= 17){
                price = 5000;
            } else {
                price = 6250;
            }
        } else {
            if (statCounter <= 4){
                price = 6250;
            } else if (statCounter <= 6) {
                price = 7500;
            } else if (statCounter <= 8) {
                price = 8000;
            } else {
                price = 10000;
            }
        }
        statCounter = 0;
        return price;

    }

    /** setter for statCounter - used for testing
     * @param testStatCounter an integer value
     * */
    public void setStatCounter(int testStatCounter){statCounter = testStatCounter;}

}
