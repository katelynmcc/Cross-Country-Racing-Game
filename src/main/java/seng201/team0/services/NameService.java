package seng201.team0.services;

import seng201.team0.models.Name;
import java.util.regex.Matcher;
import java.util.regex.Pattern;


public class NameService {
    String checkName;

    public NameService() {
        Name chosenName = new Name();
        checkName = chosenName.getName();
    }

    public static boolean checkName(String checkName) {
        if (checkName == null) { /* checks that a name has been entered */
            return false;
        } else if (checkName.length() > 15 || checkName.length() < 3) { /* checks that name is valid length */
            return false;
        }
        Pattern pattern = Pattern.compile("[!@#$%^&*()_+=`~{}\\[\\];:'\".,<>/?]"); /* special characters to check for */
        Matcher matcher = pattern.matcher(checkName);

        if (matcher.find()){/* checks name for special characters */
            return false;
        } else {
            return true;
        }
    }
}
