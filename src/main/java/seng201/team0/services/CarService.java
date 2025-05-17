package seng201.team0.services;

import seng201.team0.models.Car;

import java.util.Objects;
import java.util.Random;

public class CarService {
    private static int statCounter = 0;

    public static int carRandomizerInt(Car car, int[] array, int difficulty, Random random, String feature) { /*added feature ro check for upgrades*/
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
        System.out.println(chosenValue);
        if (Objects.equals(feature, "fuelEconomy")) { /*checks if it is already at the best value*/
            car.setFuelEconomy(chosenValue);
        }else if (Objects.equals(feature, "speed")){
            car.setSpeed(chosenValue);
        } else if (Objects.equals(feature, "reliability")){
            car.setReliability(chosenValue);
        }
        statCounter += chosenValue;
        System.out.println(array[chosenValue]);
        return array[chosenValue];
    }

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
        System.out.println(array[chosenValue]);
        statCounter += chosenValue;
        car.setHandlingIndex(chosenValue);
        return array[chosenValue];

    }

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
                price = 62500;
            }
        } else {
            if (statCounter <= 4){
                price = 6250;
            } else if (statCounter <= 6) {
                price = 7500;
            } else if (statCounter <= 8) {
                price = 10000;
            } else {
                price = 10000;
            }
        }
        statCounter = 0;
        return price;

    }
}
