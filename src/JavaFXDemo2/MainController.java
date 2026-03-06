package JavaFXDemo2;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

public class MainController {

    @FXML
    private Label testLabel;

    @FXML
    private Button testButton;

    @FXML
    private void handleAction(ActionEvent event) {
        testLabel.setText("Success! Controller is linked.");
        // Changes the button color to green to prove it works
        testButton.setStyle("-fx-background-color: #4CAF50; -fx-text-fill: white;");
        testButton.setText("Linked!");
    }
}