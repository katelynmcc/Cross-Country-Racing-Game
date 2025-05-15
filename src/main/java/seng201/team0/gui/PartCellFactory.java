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
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;

/**
 * Custom cell factory for Cars and Parts to use in ListView
 * @author seng201 teaching team
 */
public class PartCellFactory implements Callback<ListView<Part>, ListCell<Part>> {
    @Override
    public ListCell<Part> call(ListView<Part> param) {
        return new ListCell<>() {
            @Override
            public void updateItem(Part part, boolean empty) {
                super.updateItem(part, empty);
                if (empty || part == null) {
                    setGraphic(null);
                } else {

                    // Create a new HBox to store the elements to be displayed
                    HBox hBox = new HBox(5);
                    // Add a 'hero' image of a rocket
                    // Rocket emoji taken from: https://creazilla.com/media/clipart/3172319/gears
                    ImageView imageView = new ImageView(part.getImageURL());
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(60);
                    imageView.setFitHeight(60);

                    // Add an inner VBox to hold rocket info
                    VBox vBox = new VBox(5);
                    // Add rocket name label (separated from the others, so we can also change the font size)
                    Label nameLabel = new Label(part.getName());
                    nameLabel.setFont(new Font(20));
                    // Add the fuel and cleanliness labels to the VBox
                    vBox.getChildren().addAll(
                            nameLabel,
                            new Label(String.format("$%,d", part.getCost()))
                    );
                    // Add the image and the VBox to the HBox

                    hBox.getChildren().addAll(
                            imageView,
                            vBox
                    );
                    /*
                    if (!ShopService.getUnownedParts().contains(part)) {
                        setStyle("-fx-background-color: tan;"); /* distinction between owned and unowned parts
                    } else {
                        setStyle("-fx-background-color: pink;");
                    }
                    */
                    hBox.setAlignment(Pos.CENTER_LEFT);

                    setGraphic(hBox);
                }
            }
        };
    }
}
