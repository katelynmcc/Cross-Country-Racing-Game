package seng201.team0.gui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Callback;
import javafx. geometry. Insets;
import seng201.team0.models.Car;

/**
 * Custom cell factory for Cars and Parts to use in ListView
 * @author seng201 teaching team
 */
public class CarCellFactory implements Callback<ListView<Car>, ListCell<Car>> {
    @Override
    public ListCell<Car> call(ListView<Car> param) {
        return new ListCell<>() {
            @Override
            public void updateItem(Car car, boolean empty) {
                super.updateItem(car, empty);
                if (empty || car == null) {
                    setGraphic(null);
                } else {
                    Label statusLabel = new Label();

                    // Create a new HBox to store the elements to be displayed
                    HBox hBox = new HBox(5);
                    // Add a 'hero' image of a rocket
                    // Rocket emoji taken from: https://creazilla.com/media/clipart/10425/red-toyota-car
                    ImageView imageView = new ImageView(car.getImage());
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(80);
                    imageView.setFitHeight(60);

                    // Add an inner VBox to hold rocket info
                    VBox vBox = new VBox(5);
                    // Add rocket name label (separated from the others, so we can also change the font size)
                    Label nameLabel = new Label(car.getName());
                    nameLabel.setFont(new Font(20));
                    // Add the fuel and cleanliness labels to the VBox

                    //note to self: have it make a label saying price if unowned, however if owned set label to say "owned"
                    if (car.isOwned()) {
                        statusLabel.setText("Owned");
                    } else {
                        statusLabel.setText(String.format("$%,d", car.getCost()));
                    }
                    vBox.getChildren().addAll(
                            nameLabel,
                            statusLabel
                            //new Label(String.format("Cleanliness level: %s", rocket.getCleanliness()))
                    );
                    // Add the image and the VBox to the HBox

                    hBox.getChildren().addAll(
                            imageView,
                            vBox
                    );
                    hBox.setAlignment(Pos.CENTER_LEFT);
                    //setStyle("-fx-background-color: white;");

                    setGraphic(hBox);
                }
            }
        };
    }
}
