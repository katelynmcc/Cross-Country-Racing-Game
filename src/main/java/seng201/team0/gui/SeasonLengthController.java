package seng201.team0.gui;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.Slider;
import javafx.stage.Stage;
import seng201.team0.models.SeasonLength;

import java.io.IOException;


public class SeasonLengthController {
    public Label SelectASeasonLengthLabel;
    public Slider SeasonSlider;
    public Button SeasonSubmit;
    public Label SeasonErrorLabel;
    private SeasonLength seasonLength = new SeasonLength();
    private int sliderValue;

    public void OnSeasonSlider() { /* tells user current chosen season length */
        sliderValue = (int) SeasonSlider.getValue();
        SeasonErrorLabel.setText(sliderValue + " seasons");
    }

    public void OnSeasonSubmitClicked() throws IOException { /* sets season length to the chosen value and opens the next screen. */
        seasonLength.setSeasonLength(sliderValue);
        FXMLLoader cars= new FXMLLoader();
        cars.setLocation(getClass().getResource("/fxml/ChooseCars.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(cars.load()));
        stage.setTitle("Choose Cars");
        stage.show();
    }
}
/* should really close previous scene */