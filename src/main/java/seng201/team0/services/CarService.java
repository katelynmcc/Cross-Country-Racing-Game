package seng201.team0.services;

import java.util.Objects;
import java.util.Random;

public class CarService {
    public static int carRandomizerInt(int[] array, String difficulty, Random random) { /* move to difficulty service maybe*/
        int len = array.length;
        int sectionSize = len / 2;
        int middle = len / 4;
        int lower;
        int upper;
        if (difficulty == "Easy") { /* use indexes instead of strings */
            lower = len - sectionSize;
            upper = len;
        } else if (difficulty == "Normal") {
            upper = len - middle;
            lower = middle;
        } else if (difficulty == "Hard"){
            upper = sectionSize;
            lower = 0;
        } else {
            return array[random.nextInt(array.length)];
        }
        return array[lower + random.nextInt(upper - lower)];


    }
    public static double carRandomizerDouble(double[] array, String difficulty, Random random) {
        int len = array.length;
        int sectionSize = len / 2;
        int middle = len / 4;
        int lower;
        int upper;
        if (difficulty == "Easy") {
            lower = len - sectionSize;
            upper = len;
        } else if (difficulty == "Normal") {
            upper = len - middle;
            lower = middle;
        } else if (difficulty == "Hard"){
            upper = sectionSize;
            lower = 0;
        } else {
            return array[random.nextInt(array.length)];
        }
        return array[lower + random.nextInt(upper - lower)];
    }
    public static String carRandomizerString(String[] array, String difficulty, Random random) {
        int len = array.length;
        int sectionSize = len / 2;
        int middle = len / 4;
        int lower;
        int upper;
        if (difficulty == "Easy") {
            lower = len - sectionSize;
            upper = len;
        } else if (difficulty == "Normal") {
            upper = len - middle;
            lower = middle;
        } else if (difficulty == "Hard"){
            upper = sectionSize;
            lower = 0;
        } else {
            return array[random.nextInt(array.length)];
        }
        return array[lower + random.nextInt(upper - lower)];
}}
