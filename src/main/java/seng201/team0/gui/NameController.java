package seng201.team0.gui;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import seng201.team0.services.NameService;

public class NameController {

    @FXML
    private Label ErrorLabel;

    @FXML
    private Button EnterButton;

    @FXML
    private TextField NameBox;

    private NameService nameService;

    public void init(Stage stage) {
        nameService = new NameService();
    }

    @FXML
    public void OnEnterClicked() { /* will edit so that it outputs correctly but this is fine for testing */
        String chosenName = NameBox.getText();
        boolean pass = nameService.checkName(chosenName);
        if (pass == true) {
            ErrorLabel.setText("good");
        } else {
            ErrorLabel.setText("bad");
        }

    }
}
