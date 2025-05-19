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
import seng201.team0.models.Car;

/**
 * Custom cell factory for Cars to use in ListView
 * @author seng201 teaching team, with edits by Hannah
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
                    HBox hBox = new HBox(5);
                    /// setting car image
                    // https://creazilla.com/media/clipart/10425/red-toyota-car
                    ImageView imageView = new ImageView(car.getImage());
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(80);
                    imageView.setFitHeight(60);

                    VBox vBox = new VBox(5);
                    /// Add car name label (separated from the others, so we can also change the font size)
                    Label nameLabel = new Label(car.getName());
                    nameLabel.setFont(new Font("DejaVu Serif",20));
                    ///create and set status Label to contain buy price if unowned, otherwise 'owned'
                    vBox.getChildren().addAll(nameLabel, imageView);
                    Label statusLabel = new Label();
                    if (car.isOwned()) {
                        statusLabel.setText("Owned");
                    } else {
                        statusLabel.setText(String.format("$%,d", car.getCost()));
                    }
                    vBox.getChildren().addAll(
                            nameLabel,
                            statusLabel
                    );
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
