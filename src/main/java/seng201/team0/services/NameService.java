package seng201.team0.services;

import seng201.team0.models.Name;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * checks name and modifies its capitalization
 *
 * @author Katelyn and Hannah
 */
public class NameService {

    /**
     * checkName - the player's chosen name
     */
    String checkName;

    /**
     * sets up nameService and sets checkName
     */
    public NameService() {
        Name chosenName = new Name();
        checkName = chosenName.getName();
    }

    /**
     * checkName() checks that the name that has been input is valid and returns a boolean
     * checks that the name is not null
     * checks that the name is between 3 and 15 characters long
     * checks that the name does not contain and special characters or numbers
     * if the name is valid checkName returns true
     * else if the name is invalid, checkName returns false
     *
     * @param checkName - player's chosen name
     * @return true or false
     * @author Katelyn
     */
    public static boolean checkName(String checkName) {
        if (checkName == null) {
            return false;
        } else if (checkName.length() > 15 || checkName.length() < 3) {
            return false;
        }
        Pattern pattern = Pattern.compile("[!@#$%^&*()_+=`~{}\\[\\];:'\".,<>/?1234567890]");
        Matcher matcher = pattern.matcher(checkName);

        return !matcher.find();
    }

    /**
     * capitalize() capitalizes the first letter of the player's name and sets the rest to lowercase
     *
     * @param name - player's name
     * @return name
     * @author Hannah
     */
    public static String capitalize(String name) {
        return name.substring(0, 1).toUpperCase() + name.substring(1).toLowerCase();
    }

    /**
     * uncapitalize() sets the name to be all in lowercase
     *
     * @param word - word to set as lowercase
     * @return word
     * @author Hannah
     */
    public static String uncapitalize(String word) {
        return word.toLowerCase();
    }
}
