package seng201.team0.gui;

import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.util.Callback;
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

                    // Create a new HBox to store the elements to be displayed
                    HBox hBox = new HBox(5);
                    // Add a 'hero' image of a rocket
                    // Rocket emoji taken from: https://creazilla.com/media/clipart/10425/red-toyota-car
                    ImageView imageView = new ImageView("/images/car.png");
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(50);
                    imageView.setFitHeight(50);

                    // Add an inner VBox to hold rocket info
                    VBox vBox = new VBox(5);
                    // Add rocket name label (separated from the others, so we can also change the font size)
                    Label nameLabel = new Label(car.getName());
                    nameLabel.setFont(new Font(20));
                    // Add the fuel and cleanliness labels to the VBox
                    vBox.getChildren().addAll(
                            nameLabel,
                            new Label(String.format("$%,d", car.getCost()))
                            //new Label(String.format("Cleanliness level: %s", rocket.getCleanliness()))
                    );
                    // Add the image and the VBox to the HBox

                    hBox.getChildren().addAll(
                            imageView,
                            vBox
                    );
                    if (car.isOwned()) {
                        setStyle("-fx-background-color: lightgreen;"); /* distinction between owned and unowned cars*/
                    } else {
                        setStyle("-fx-background-color: tan;");
                    }
                    setGraphic(hBox);
                }
            }
        };
    }
}
