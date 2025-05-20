package seng201.team0.gui;

import javafx.application.Application;
import javafx.stage.Stage;
import seng201.team0.RaceManager;

/**
 * Class that starts the JavaFX application thread.
 *
 * @author seng201 teaching team and some edits from Hannah
 */
public class FXAppEntry extends Application {

    /**
     * Creates the {@link RaceManager} with a {@link ScreenNavigator} for the given {@link Stage}
     *
     * @param primaryStage The current fxml stage, handled by this JavaFX Application class
     */
    @Override
    public void start(Stage primaryStage) {
        new RaceManager(new ScreenNavigator(primaryStage));
    }
}
