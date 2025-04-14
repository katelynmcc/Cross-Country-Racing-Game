package seng201.team0.gui;

import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.stage.Stage;

import java.io.IOException;

public class ChooseCarsController {
    public Button Car1Button;
    public Button Car2Button;
    public Button Car3Button;
    public Button SelectedCar1;
    public Button SelectedCar2;
    public Button SelectedCar3;
    public Button CarSubmitButton;
    public Button Car4Button;
    public Button Car5Button;
    public Button Car6Button;
    public Button Car7Button;
    public Button Car8Button;
    public Label CarErrorLabel;

    public void OnCar1Clicked(ActionEvent actionEvent) { /* will code when we have cars */
    }

    public void OnCar2Clicked(ActionEvent actionEvent) {
    }

    public void OnCar3Clicked(ActionEvent actionEvent) {
    }

    public void OnSelectedCar1Clicked(ActionEvent actionEvent) {
    }

    public void OnSelectedCar2Clicked(ActionEvent actionEvent) {
    }

    public void OnSelectedCar3Clicked(ActionEvent actionEvent) {
    }

    public void OnCar4Clicked(ActionEvent actionEvent) {
    }

    public void OnCar5Clicked(ActionEvent actionEvent) {
    }

    public void OnCar6Clicked(ActionEvent actionEvent) {
    }

    public void OnCar7Clicked(ActionEvent actionEvent) {
    }

    public void OnCar8Clicked(ActionEvent actionEvent) {
        
    }

    public void OnCarSubmitButton(ActionEvent actionEvent) throws IOException { /* opens the next window. need to add code for it to add the selected cars to the inventory of cars but will do when we have cars */
        FXMLLoader difficulty = new FXMLLoader();
        difficulty.setLocation(getClass().getResource("/fxml/ChooseADifficulty.fxml"));
        Stage stage = new Stage();
        stage.setScene(new Scene(difficulty.load()));
        stage.setTitle("Choose Difficulty");
        stage.show();
    }
}
