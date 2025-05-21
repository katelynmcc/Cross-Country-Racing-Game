package seng201.team0.gui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.util.Callback;
import seng201.team0.models.Part;
import seng201.team0.services.ShopService;

/**
 * Custom cell factory for Parts to use in ListView
 *
 * @author seng201 teaching team, with edits by Hannah
 */
public class PartCellFactory implements Callback<ListView<Part>, ListCell<Part>> {
    /**
     * constructor of a ListCell put into a ListView
     * @param param a listView to put the cell into
     * @return a complete ListCell with an image and a title/description
     */
    @Override
    public ListCell<Part> call(ListView<Part> param) {
        return new ListCell<>() {
            @Override
            public void updateItem(Part part, boolean empty) {
                super.updateItem(part, empty);
                if (empty || part == null) {
                    setGraphic(null);
                } else {
                    HBox hBox = new HBox(5);
                    /// Add image of Part to listView
                    ImageView imageView = new ImageView(part.getImageURL());
                    imageView.setPreserveRatio(true);
                    imageView.setFitWidth(60);
                    imageView.setFitHeight(60);

                    VBox vBox = new VBox(5);
                    /// Add Part name label and detail label
                    Label nameLabel = new Label(part.getName());
                    nameLabel.setFont(Font.font("DejaVu Serif", FontWeight.BOLD, 16));
                    Label detailsLabel = getDetailsLabel(part);
                    vBox.getChildren().addAll(
                            nameLabel,
                            detailsLabel
                    );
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

    /**
     * Sets the detail Label based on the users purchase history
     * @param part the part the label is for
     * @return a Label of the parts relevant shop information
     * @author Hannah
     */
    private static Label getDetailsLabel(Part part) {
        Label detailsLabel = new Label();
        if (ShopService.getOwnedParts().contains(part)) {
            detailsLabel.setText(String.format("$%,d\tOwned", part.getCost()));
        } else if (!ShopService.getUnownedParts().contains(part)) {
            detailsLabel.setText("You have bought out all stock of this part");
        } else {
            detailsLabel.setText(String.format("$%,d", part.getCost()));
        }
        return detailsLabel;
    }
}
