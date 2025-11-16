package controller;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import service.AuthService;
import model.User;

public class LoginController {

    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private Label messageLabel;

    private final AuthService auth = new AuthService();

    @FXML
    protected void onLoginClick() {
        String u = usernameField.getText();
        String p = passwordField.getText();
        User user = auth.login(u, p);
        if (user != null) {
            messageLabel.setText("Login successful!");
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/calorie.fxml"));
                Scene scene = new Scene(loader.load());
                Stage stage = (Stage) usernameField.getScene().getWindow();
                stage.setScene(scene);
                stage.setTitle("CalTrack - " + user.getUsername());
            } catch (Exception ex) {
                ex.printStackTrace();
                messageLabel.setText("Error loading dashboard.");
            }
        } else {
            messageLabel.setText("Invalid credentials.");
        }
    }
}
