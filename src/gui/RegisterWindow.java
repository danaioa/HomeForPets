package gui;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Adoptator;
import service.AuthService;
import service.PersoanaService;

public class RegisterWindow {

    private AuthService authService = new AuthService();
    private PersoanaService persoanaService = new PersoanaService();

    public void show() {
        Stage stage = new Stage();

        Label title = new Label("Create Adoptator Account");
        title.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #2c3e50;");

        TextField usernameField = new TextField();
        usernameField.setPromptText("Username");

        PasswordField passwordField = new PasswordField();
        passwordField.setPromptText("Password");

        TextField numeField = new TextField();
        numeField.setPromptText("Full name");

        TextField telefonField = new TextField();
        telefonField.setPromptText("Phone");

        TextField emailField = new TextField();
        emailField.setPromptText("Email");

        TextField adresaField = new TextField();
        adresaField.setPromptText("Address");

        TextField varstaField = new TextField();
        varstaField.setPromptText("Age");

        TextField ocupatieField = new TextField();
        ocupatieField.setPromptText("Occupation");

        TextField cnpField = new TextField();
        cnpField.setPromptText("CNP - 13 digits");

        TextArea timpLiberArea = new TextArea();
        timpLiberArea.setPromptText("What do you like to do in your free time?");
        timpLiberArea.setPrefRowCount(3);

        CheckBox experientaBox = new CheckBox("I have experience with animals");

        Button registerButton = new Button("Create account");
        registerButton.setStyle(
                "-fx-background-color: linear-gradient(to right, #2ecc71, #00b894);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-padding: 12;" +
                "-fx-background-radius: 14;"
        );
        registerButton.setMaxWidth(Double.MAX_VALUE);

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);

        registerButton.setOnAction(e -> {
            try {
                String username = usernameField.getText();
                String password = passwordField.getText();
                String nume = numeField.getText();
                String telefon = telefonField.getText();
                String email = emailField.getText();
                String adresa = adresaField.getText();
                int varsta = Integer.parseInt(varstaField.getText());
                String ocupatie = ocupatieField.getText();
                String cnp = cnpField.getText();
                String timpLiber = timpLiberArea.getText();
                boolean experienta = experientaBox.isSelected();

                if (username.isEmpty() || password.isEmpty() || nume.isEmpty() || cnp.isEmpty()) {
                    messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                    messageLabel.setText("Please complete all required fields.");
                    return;
                }

                if (!cnp.matches("\\d{13}")) {
                    messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                    messageLabel.setText("CNP must contain exactly 13 digits.");
                    return;
                }

                boolean created = authService.registerAdoptator(username, password);

                if (!created) {
                    messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                    messageLabel.setText("Username already exists. Choose another one.");
                    return;
                }

                Adoptator adoptator = new Adoptator(
                        0,
                        nume,
                        telefon,
                        email,
                        adresa,
                        experienta,
                        varsta,
                        ocupatie,
                        cnp,
                        timpLiber
                );

                persoanaService.adaugaAdoptator(adoptator);

                messageLabel.setStyle("-fx-text-fill: #27ae60;");
                messageLabel.setText("Account created successfully. You can now log in.");
                stage.close();
            } catch (NumberFormatException ex) {
                messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                messageLabel.setText("Age must be a number.");
            }
        });

        VBox form = new VBox(
                10,
                title,
                usernameField,
                passwordField,
                numeField,
                telefonField,
                emailField,
                adresaField,
                varstaField,
                ocupatieField,
                cnpField,
                timpLiberArea,
                experientaBox,
                registerButton,
                messageLabel
        );

        form.setPadding(new Insets(28));
        form.setAlignment(Pos.CENTER);
        form.setStyle(
                "-fx-background-color: white;" +
                "-fx-background-radius: 24;" +
                "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.22), 24, 0, 0, 8);"
        );

        VBox root = new VBox(form);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(35));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);");

        Scene scene = new Scene(root, 560, 720);

        stage.setTitle("Register Adoptator");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }
}