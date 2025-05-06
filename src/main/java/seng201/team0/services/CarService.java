package seng201.team0.services;

import java.util.Random;

public class CarService {
    static int statCounter = 0;
    public static int carRandomizerInt(int[] array, int difficulty, Random random) { /* move to difficulty service maybe*/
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
        statCounter += chosenValue;
        return array[lower + random.nextInt(upper - lower)];


    }
    public static double carRandomizerDouble(double[] array, int difficulty, Random random) {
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
        statCounter += chosenValue;
        return array[lower + random.nextInt(upper - lower)];
    }
    public static String carRandomizerString(String[] array, int difficulty, Random random) {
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
        statCounter += chosenValue;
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
        System.out.println(statCounter);
        statCounter = 0;
        return price;

    }
}
