package seng201.team0.services;

import java.util.Random;

public class CarService {
    public static int carRandomizerInt(int[] array, String difficulty, Random random) {
        if (difficulty.equals("Easy")) {
            return array[random.nextInt(3)];
        } else if (difficulty.equals("Normal")) {
            int midStart = array.length / 3;
            int midEnd = array.length - midStart;
            return array[midStart + random.nextInt(midEnd - midStart)];
        } else {
            return array[array.length - 3 + random.nextInt(3)];
        }
    }
    public static double carRandomizerDouble(double[] array, String difficulty, Random random) {
        if (difficulty.equals("Easy")) {
            return array[random.nextInt(3)];
        } else if (difficulty.equals("Normal")) {
            int midStart = array.length / 3;
            int midEnd = array.length - midStart;
            return array[midStart + random.nextInt(midEnd - midStart)];
        } else {
            return array[array.length - 3 + random.nextInt(3)];
        }
    }
    public static String carRandomizerString(String[] array, String difficulty, Random random) {
        if (difficulty.equals("Easy")) {
            return array[random.nextInt(3)];
        } else if (difficulty.equals("Normal")) {
            int midStart = array.length / 3;
            int midEnd = array.length - midStart;
            return array[midStart + random.nextInt(midEnd - midStart)];
        } else {
            return array[array.length - 3 + random.nextInt(3)];
        }
    }
}
