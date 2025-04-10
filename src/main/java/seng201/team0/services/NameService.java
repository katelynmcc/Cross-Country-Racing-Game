package seng201.team0.services;

import seng201.team0.models.Name;



public class NameService {
    public NameService() {
        Name chosenName = new Name();
        checkName = chosenName.getName();
    }
    String checkName;
    public static boolean checkName(String checkName) { /* still needs to check for special characters  */
        if (checkName == null) {
            return false;
        } else if (checkName.length() > 15 || checkName.length() < 3) {
            return false;
        } else {
            return true;
        }
    }
}
