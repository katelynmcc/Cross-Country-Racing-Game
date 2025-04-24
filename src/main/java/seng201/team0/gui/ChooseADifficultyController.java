/*package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import seng201.team0.models.Difficulty;

import java.io.IOException;

public class ChooseADifficultyController {
    public Button EasyButton;
    public Button MediumButton;
    public Button HardButton;
    public Button DifficultySubmitButton;
    public Label DifficultyErrorLabel;
    private Difficulty difficulty = new Difficulty();

    public void OnEasyButtonClicked(ActionEvent actionEvent) { /*sets the difficulty to whatever button is pushed and tells the player the current setting
        difficulty.setDifficulty("Easy");
        DifficultyErrorLabel.setText("Difficulty is " + difficulty.getDifficulty());
    }

    public void OnMediumButtonClicked(ActionEvent actionEvent) {
        difficulty.setDifficulty("Medium");
        DifficultyErrorLabel.setText("Difficulty is " + difficulty.getDifficulty());
    }

    public void OnHardButtonClicked(ActionEvent actionEvent) {


        difficulty.setDifficulty("Hard");
        DifficultyErrorLabel.setText("Difficulty is " + difficulty.getDifficulty());
    }

    public void OnDifficultySubmitButtonClicked(ActionEvent actionEvent) throws IOException { /* makes sure a difficulty is set before opening the next window. tells player to select a difficulty if they have not *
        if (difficulty.getDifficulty().equals("null")) {
            DifficultyErrorLabel.setText("Choose a difficulty");
        } else {
            FXMLLoader start = new FXMLLoader();
            start.setLocation(getClass().getResource("/fxml/StartGame.fxml"));
            Stage stage = new Stage();


            stage.setScene(new Scene(start.load()));
            stage.setTitle("Start Game");
            stage.show();
        }
    }
}


 */