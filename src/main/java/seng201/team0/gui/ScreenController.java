package seng201.team0.gui;

/**
 * This class will let us always include the absolutely necessary elements of a controller for any window/screen
 * Abstract parent class for all (currently non-existent RaceManager) UI controller classes
 *
 * @author seng201 teaching team, Tutorial 2
 */


public abstract class ScreenController {

    //private final RaceManager raceManager;
    /* currently no race manager exists*/

    /**
     * Creates an instance of a ScreenController with the given {@link RaceManager}
     * @param raceManager The race manager used by this ScreenController
     */
    //protected ScreenController(final RaceManager raceManager) {this.raceManager = raceManager}
    /* currently no race manager exists*/

    /**
     * Gets the FXML file that will be loaded for this controller.
     *
     * @return The full path to the FXML file for this controller
     */
    protected abstract String getFXMLFile();

    /**
     * Gets the screen title for this controller.
     *
     * @return The title to be displayed for this screen
     */
    protected abstract String getTitle();

    /**
     * Gets the race manager associated with this screen controller.
     * @return The race manager for this controller
     */
    //protected RocketManager getRaceManager() {return raceManager}
    /* currently no race manager exists*/

}
