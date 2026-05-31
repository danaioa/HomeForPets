package gui;

import config.Session;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Animal;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class AnimalDetailsWindow {

    public void show(Animal animal) {
        Stage stage = new Stage();

        String imagePath = getValueFromJson(animal.getId(), "image");
        String description = getValueFromJson(animal.getId(), "description");

        if (imagePath == null) {
            imagePath = "src/images/animals/default.png";
        }

        if (description == null) {
            description = "This animal is waiting for a loving family.";
        }

        ImageView imageView = new ImageView(new Image("file:" + imagePath));
        imageView.setFitWidth(360);
        imageView.setFitHeight(250);
        imageView.setPreserveRatio(true);

        Label title = new Label(animal.getNume());
        title.setStyle("-fx-font-size: 30px; -fx-font-weight: bold;");

        Label info = new Label(
                "Species: " + animal.getSpecie() +
                "\nBreed: " + animal.getRasa() +
                "\nAge: " + animal.getVarsta() +
                "\nSex: " + animal.getSex()
        );

        Label descriptionLabel = new Label(description);
        descriptionLabel.setWrapText(true);
        descriptionLabel.setMaxWidth(450);

        Button requestButton = new Button("Send adoption request");
        requestButton.setStyle(
                "-fx-background-color: #2ecc71;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;"
        );

        Button backButton = new Button("Back");

        Label messageLabel = new Label();

        requestButton.setOnAction(e -> {

            if (Session.username == null) {
                messageLabel.setText("Trebuie sa fii logat.");
                return;
            }

            String request =
                    "Animal: " + animal.getNume() +
                    " | User: " + Session.username +
                    " | Status: IN_ASTEPTARE\n";

            try {
                FileWriter writer = new FileWriter("src/data/adoption_requests.txt", true);
                writer.write(request);
                writer.close();

                messageLabel.setStyle("-fx-text-fill: green;");
                messageLabel.setText("Cererea a fost trimisa.");

            } catch (IOException ex) {
                messageLabel.setStyle("-fx-text-fill: red;");
                messageLabel.setText("Eroare la salvare.");
            }
        });

        backButton.setOnAction(e -> stage.close());

        VBox card = new VBox(
                14,
                imageView,
                title,
                info,
                descriptionLabel,
                requestButton,
                backButton,
                messageLabel
        );

        card.setAlignment(Pos.CENTER);
        card.setPadding(new Insets(30));

        VBox root = new VBox(card);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);");

        Scene scene = new Scene(root, 680, 720);

        stage.setTitle("Animal Details");
        stage.setScene(scene);
        stage.show();
    }

    private String getValueFromJson(int animalId, String key) {
        try {
            String content = Files.readString(Paths.get("src/data/animal_details.json"));

            String idKey = "\"" + animalId + "\"";
            int idIndex = content.indexOf(idKey);

            if (idIndex == -1) {
                return null;
            }

            int keyIndex = content.indexOf("\"" + key + "\"", idIndex);

            if (keyIndex == -1) {
                return null;
            }

            int colonIndex = content.indexOf(":", keyIndex);
            int firstQuote = content.indexOf("\"", colonIndex + 1);
            int secondQuote = content.indexOf("\"", firstQuote + 1);

            return content.substring(firstQuote + 1, secondQuote);

        } catch (Exception e) {
            return null;
        }
    }
}