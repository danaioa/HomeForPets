package gui;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import model.User;
import service.AuthService;
import config.Session;

public class LoginApp extends Application {

    private AuthService authService = new AuthService();

    @Override
    public void start(Stage stage) {
        ImageView logo = new ImageView(new Image("file:src/images/logo.png"));
        logo.setFitWidth(215);
        logo.setPreserveRatio(true);

        Label motto = new Label("Every pet deserves a loving home.");
        motto.setStyle("-fx-font-size: 15px; -fx-font-style: italic; -fx-text-fill: #486581; -fx-font-weight: bold;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");
        usernameField.setMaxWidth(320);
        usernameField.setStyle(inputStyle());

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");
        passwordField.setMaxWidth(320);
        passwordField.setStyle(inputStyle());

        Button loginButton = new Button("Login");
        loginButton.setMaxWidth(320);
        loginButton.setStyle(primaryButtonStyle());

        Button registerButton = new Button("Register adoptator");
        registerButton.setMaxWidth(320);
        registerButton.setStyle(secondaryButtonStyle());

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);
        messageLabel.setMaxWidth(320);
        messageLabel.setAlignment(Pos.CENTER);
        messageLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px;");

        loginButton.setOnAction(e -> {
            String username = usernameField.getText();
            String password = passwordField.getText();

            if (username.isEmpty() || password.isEmpty()) {
                messageLabel.setText("Completeaza username si parola.");
                return;
            }

            User user = authService.login(username, password);

            if (user == null) {
                messageLabel.setText("Username sau parola gresita.");
            } else {
                Session.username = username;
                Session.role = user.getRol().toString();

                if (user.getRol().toString().equals("ADMIN")) {
                    new AdminDashboard().show();
                } else {
                    new AdoptatorDashboard().show();
                }

                stage.close();
            }
        });

        registerButton.setOnAction(e -> new RegisterWindow().show());

        VBox card = new VBox(17);
        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(38));
        card.setMaxWidth(440);
        card.setStyle(
                "-fx-background-color: rgba(255,255,255,0.95);" +
                "-fx-background-radius: 34;" +
                "-fx-border-color: rgba(255,255,255,0.55);" +
                "-fx-border-width: 1;" +
                "-fx-border-radius: 34;"
        );
        card.setEffect(new DropShadow(28, Color.rgb(35, 59, 83, 0.32)));

        card.getChildren().addAll(
                logo,
                motto,
                usernameField,
                passwordField,
                loginButton,
                registerButton,
                messageLabel
        );

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(45));
        root.setStyle(
                "-fx-background-color: radial-gradient(center 50% 35%, radius 80%, #ffffff33, transparent)," +
                "linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);"
        );

        Scene scene = new Scene(root, 590, 700);

        stage.setTitle("HomeForPets - Login");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private String inputStyle() {
        return "-fx-font-size: 14px;" +
                "-fx-padding: 14;" +
                "-fx-background-color: #ffffff;" +
                "-fx-background-radius: 16;" +
                "-fx-border-radius: 16;" +
                "-fx-border-color: #dfe6e9;" +
                "-fx-border-width: 1.5;";
    }

    private String primaryButtonStyle() {
        return "-fx-background-color: linear-gradient(to right, #2ecc71, #00b894);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 15px;" +
                "-fx-padding: 14;" +
                "-fx-background-radius: 18;" +
                "-fx-cursor: hand;";
    }

    private String secondaryButtonStyle() {
        return "-fx-background-color: linear-gradient(to right, #3498db, #0984e3);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 15px;" +
                "-fx-padding: 14;" +
                "-fx-background-radius: 18;" +
                "-fx-cursor: hand;";
    }

    public static void main(String[] args) {
        launch(args);
    }
}