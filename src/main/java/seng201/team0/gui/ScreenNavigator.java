package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import seng201.team0.RaceManager;
import seng201.team0.models.Car;
import seng201.team0.models.Race;
import seng201.team0.models.Route;
import java.io.IOException;
import java.util.Map;

/**
 * Class that handles navigation between various {@link ScreenController}s. This navigator
 * uses a {@link BorderPane} layout for the root pane. A launched screen is placed in the
 * center area of the border pane, replacing the previous screen if any.
 *
 * @author seng201 teaching team and Hannah
 */

public class ScreenNavigator {

    private final Stage stage;

    private final BorderPane rootPane;


    /**
     * Creates a ScreenNavigator with the given stage.
     *
     * @param stage The JavaFX stage
     *
     * @author seng201 teaching team and Hannah
     */
    public ScreenNavigator(Stage stage) {
        this.stage = stage;

        rootPane = new BorderPane();
        rootPane.setPrefHeight(500);
        rootPane.setPrefWidth(750);
        stage.setScene(new Scene(rootPane));
        stage.show();
    }

    /**
     * Launches the Welcome screen.
     *
     * @param raceManager The race manager used by the welcome screen controller
     *
     */
    public void launchWelcomeScreen(RaceManager raceManager) {
        ScreenController controller = new WelcomeController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the User Setup screen.
     *
     * @param raceManager The race manager used by the user setup screen controller
     *
     */
    public void launchSetupScreen(RaceManager raceManager) {
        ScreenController controller = new UserSetupController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the Car Setup screen.
     *
     * @param raceManager The race manager used by the car setup screen controller
     *
     */
    public void launchCarSetupScreen(RaceManager raceManager) {
        ScreenController controller = new CarSetupController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the Main screen.
     *
     * @param raceManager The race manager used by the main screen controller
     *
     */
    public void launchMainScreen(RaceManager raceManager) {
        ScreenController controller = new MainController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the Garage screen.
     *
     * @param raceManager The race manager used by the garage screen controller
     *
     */
    public void launchGarageScreen(RaceManager raceManager) {
        ScreenController controller = new GarageController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the Shop screen.
     *
     * @param raceManager The race manager used by the shop screen controller
     *
     */
    public void launchShopScreen(RaceManager raceManager) {
        ScreenController controller = new ShopController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the Race Setup screen.
     *
     * @param raceManager The race manager used by the race setup screen controller
     *
     */
    public void launchRaceSetupScreen(RaceManager raceManager) {
        ScreenController controller = new RaceSetupController(raceManager);
        launchScreen(controller);
    }

    /**
     * Launches the Race screen.
     *
     * @param raceManager The race manager used by the race screen controller
     * @param race The race that the player has is competing in
     * @param route The route that the player will drive
     * @param car The car the player will use
     *
     * @return the raceController that is used to manage this screen
     *
     * @author Hannah
     */
    public RaceController launchRaceScreen(RaceManager raceManager, Race race, Route route, Car car) {
        RaceController controller = new RaceController(raceManager, race, route, car);
        launchScreen(controller);
        return controller;
    }

    /**
     * Launches the results screen.
     *
     * @param raceManager The race manager used by the results screen controller
     * @param race The race that the player has ust completed
     * @param route The route that the player has just completed
     * @param finishTimes A map of the finish times paired with an integer number, where key 0 is the player
     * @param reasonFailed If the player did not finish the race, the reason why
     *
     * @author Hannah
     */
    public void launchResultsScreen(RaceManager raceManager, Race race, Route route, Map<Integer, Integer> finishTimes, String reasonFailed) {
        ScreenController controller = new ResultsController(raceManager, race, route, finishTimes, reasonFailed);
        launchScreen(controller);
    }

    /**
     * Launches the End screen.
     *
     * @param raceManager The race manager used by the end screen controller
     *
     */
    public void launchEndScreen(RaceManager raceManager) {
        ScreenController controller = new EndController(raceManager);
        launchScreen(controller);
    }

    /**
     * Replaces the root border pane's center component with the screen defined by the given
     * {@link ScreenController}.
     *
     * @param controller The JavaFX screen controller for the screen to be launched
     * @author seng201 teaching team
     */
    private void launchScreen(ScreenController controller) {
        try {
            FXMLLoader setupLoader = new FXMLLoader(getClass().getResource(controller.getFXMLFile()));
            // Set a controller factory that returns the given ScreenController.
            // This allows us to have screen controllers that take argument(s) in their constructor.
            setupLoader.setControllerFactory(param -> controller);
            Parent setupParent  = setupLoader.load();
            rootPane.setCenter(setupParent);
            stage.setTitle(controller.getTitle());
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
