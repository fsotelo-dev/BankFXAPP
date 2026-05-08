package org.example.Bank_APP_JavaFX;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
/**
 * @author Freddy Sotelo
 * created: 5/6/26
 * @since Assignment: Bank_APP_JavaFx
 **/
public class LoginController {
    @FXML
    private Label label;

    @FXML
    private void handleClick() {
        label.setText("Button clicked!");
    }
}
