package gui;

import config.Session;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Animal;
import service.AnimalService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class AdminDashboard {

    private AnimalService animalService = new AnimalService();
    private final Path requestsPath = Paths.get("src/data/adoption_requests.txt");

    private Animal selectedAnimal = null;

    public void show() {

        Stage stage = new Stage();

        MenuBar menuBar = new MenuBar();

        Menu menu = new Menu("Admin");

        MenuItem refreshItem = new MenuItem("Refresh");
        MenuItem logoutItem = new MenuItem("Logout");
        MenuItem exitItem = new MenuItem("Exit");

        menu.getItems().addAll(refreshItem, logoutItem, exitItem);

        menuBar.getMenus().add(menu);

        Label title = new Label("Admin Dashboard");
        title.setStyle(
                "-fx-font-size: 30px;" +
                "-fx-font-weight: bold;" +
                "-fx-text-fill: #102a43;"
        );

        Label subtitle = new Label("Manage animals and adoption requests.");
        subtitle.setStyle(
                "-fx-font-size: 14px;" +
                "-fx-text-fill: #486581;"
        );

        ListView<String> animalList = new ListView<>();
        animalList.setPrefHeight(350);

        ListView<String> requestsList = new ListView<>();
        requestsList.setPrefHeight(350);

        TextField numeField = new TextField();
        numeField.setPromptText("Animal name");
        numeField.setStyle(inputStyle());

        TextField specieField = new TextField();
        specieField.setPromptText("Species");
        specieField.setStyle(inputStyle());

        TextField rasaField = new TextField();
        rasaField.setPromptText("Breed");
        rasaField.setStyle(inputStyle());

        TextField varstaField = new TextField();
        varstaField.setPromptText("Age");
        varstaField.setStyle(inputStyle());

        TextField sexField = new TextField();
        sexField.setPromptText("Sex");
        sexField.setStyle(inputStyle());

        ComboBox<String> availabilityBox = new ComboBox<>();
        availabilityBox.getItems().addAll("Available", "Adopted");
        availabilityBox.setPromptText("Availability");
        availabilityBox.setStyle(inputStyle());

        Button addButton = new Button("Add Animal");
        addButton.setStyle(greenButton());

        Button updateButton = new Button("Update Animal");
        updateButton.setStyle(blueButton());

        Button deleteButton = new Button("Delete Animal");
        deleteButton.setStyle(redButton());

        Button refreshAnimalsButton = new Button("Refresh Animals");
        refreshAnimalsButton.setStyle(blueButton());

        Button refreshRequestsButton = new Button("Refresh Requests");
        refreshRequestsButton.setStyle(blueButton());

        Button approveButton = new Button("Approve Request");
        approveButton.setStyle(greenButton());

        Button rejectButton = new Button("Reject Request");
        rejectButton.setStyle(redButton());

        Label messageLabel = new Label();
        messageLabel.setWrapText(true);

        refreshAnimalsButton.setOnAction(e -> refreshAnimals(animalList));

        refreshRequestsButton.setOnAction(e -> refreshRequests(requestsList));

        refreshItem.setOnAction(e -> {
            refreshAnimals(animalList);
            refreshRequests(requestsList);
        });

        logoutItem.setOnAction(e -> {

            Session.username = null;
            Session.role = null;

            stage.close();

            try {
                new LoginApp().start(new Stage());
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        exitItem.setOnAction(e -> stage.close());

        refreshAnimals(animalList);
        refreshRequests(requestsList);

        animalList.setOnMouseClicked(e -> {

            int index = animalList.getSelectionModel().getSelectedIndex();

            if (index < 0) {
                return;
            }

            List<Animal> animals = animalService.getAnimale();

            if (index >= animals.size()) {
                return;
            }

            selectedAnimal = animals.get(index);

            numeField.setText(selectedAnimal.getNume());
            specieField.setText(selectedAnimal.getSpecie());
            rasaField.setText(selectedAnimal.getRasa());
            varstaField.setText(String.valueOf(selectedAnimal.getVarsta()));
            sexField.setText(selectedAnimal.getSex());

            availabilityBox.setValue(
                    selectedAnimal.isDisponibilPentruAdoptie()
                            ? "Available"
                            : "Adopted"
            );
        });

        addButton.setOnAction(e -> {

            try {

                String nume = numeField.getText();
                String specie = specieField.getText();
                String rasa = rasaField.getText();
                int varsta = Integer.parseInt(varstaField.getText());
                String sex = sexField.getText();

                boolean disponibil =
                        availabilityBox.getValue() == null ||
                                availabilityBox.getValue().equals("Available");

                Animal animal = new Animal(
                        0,
                        nume,
                        specie,
                        rasa,
                        varsta,
                        sex,
                        disponibil,
                        "Buna"
                );

                animalService.adaugaAnimal(animal);

                messageLabel.setStyle("-fx-text-fill: #27ae60;");
                messageLabel.setText("Animal added successfully.");

                refreshAnimals(animalList);

                clearFields(
                        numeField,
                        specieField,
                        rasaField,
                        varstaField,
                        sexField,
                        availabilityBox
                );

            } catch (Exception ex) {

                messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                messageLabel.setText("Invalid data.");
            }
        });

        updateButton.setOnAction(e -> {

            if (selectedAnimal == null) {

                messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                messageLabel.setText("Select an animal first.");

                return;
            }

            try {

                selectedAnimal.setNume(numeField.getText());
                selectedAnimal.setSpecie(specieField.getText());
                selectedAnimal.setRasa(rasaField.getText());
                selectedAnimal.setVarsta(
                        Integer.parseInt(varstaField.getText())
                );
                selectedAnimal.setSex(sexField.getText());

                selectedAnimal.setDisponibilPentruAdoptie(
                        availabilityBox.getValue().equals("Available")
                );

                animalService.actualizeazaAnimal(selectedAnimal);

                messageLabel.setStyle("-fx-text-fill: #27ae60;");
                messageLabel.setText("Animal updated successfully.");

                refreshAnimals(animalList);

            } catch (Exception ex) {

                messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                messageLabel.setText("Update failed.");
            }
        });

        deleteButton.setOnAction(e -> {

            if (selectedAnimal == null) {

                messageLabel.setStyle("-fx-text-fill: #e74c3c;");
                messageLabel.setText("Select an animal first.");

                return;
            }

            Alert alert = new Alert(Alert.AlertType.CONFIRMATION);

            alert.setTitle("Delete Animal");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Are you sure you want to delete this animal?"
            );

            alert.showAndWait().ifPresent(response -> {

                if (response == ButtonType.OK) {

                    animalService.stergeAnimal(selectedAnimal.getId());

                    messageLabel.setStyle("-fx-text-fill: #27ae60;");
                    messageLabel.setText("Animal deleted successfully.");

                    refreshAnimals(animalList);

                    clearFields(
                            numeField,
                            specieField,
                            rasaField,
                            varstaField,
                            sexField,
                            availabilityBox
                    );

                    selectedAnimal = null;
                }
            });
        });

        approveButton.setOnAction(e -> {
            updateRequestStatus(
                    requestsList,
                    "APROBATA",
                    true,
                    messageLabel
            );

            refreshAnimals(animalList);
        });

        rejectButton.setOnAction(e -> {
            updateRequestStatus(
                    requestsList,
                    "RESPINSA",
                    false,
                    messageLabel
            );
        });

        VBox animalsCard = new VBox(
                12,
                new Label("Animals"),
                animalList,
                refreshAnimalsButton
        );

        animalsCard.setPadding(new Insets(20));
        animalsCard.setPrefWidth(380);
        animalsCard.setStyle(cardStyle());

        VBox requestsCard = new VBox(
                12,
                new Label("Adoption Requests"),
                requestsList,
                refreshRequestsButton,
                approveButton,
                rejectButton
        );

        requestsCard.setPadding(new Insets(20));
        requestsCard.setPrefWidth(380);
        requestsCard.setStyle(cardStyle());

        VBox formCard = new VBox(
                10,
                new Label("Animal Details"),
                numeField,
                specieField,
                rasaField,
                varstaField,
                sexField,
                availabilityBox,
                addButton,
                updateButton,
                deleteButton,
                messageLabel
        );

        formCard.setPadding(new Insets(20));
        formCard.setPrefWidth(260);
        formCard.setStyle(cardStyle());

        HBox mainContent = new HBox(
                18,
                animalsCard,
                requestsCard,
                formCard
        );

        mainContent.setAlignment(Pos.CENTER);

        VBox content = new VBox(18, title, subtitle, mainContent);

        content.setPadding(new Insets(20));
        content.setAlignment(Pos.TOP_CENTER);

        BorderPane root = new BorderPane();

        root.setTop(menuBar);
        root.setCenter(content);

        root.setStyle(
                "-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);"
        );

        Scene scene = new Scene(root, 1250, 700);

        stage.setTitle("HomeForPets - Admin Dashboard");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void refreshAnimals(ListView<String> animalList) {

        animalList.getItems().clear();

        for (Animal animal : animalService.getAnimale()) {

            String availability =
                    animal.isDisponibilPentruAdoptie()
                            ? "Available"
                            : "Adopted";

            animalList.getItems().add(
                    animal.getNume()
                            + " | "
                            + animal.getSpecie()
                            + " | "
                            + availability
            );
        }
    }

    private void refreshRequests(ListView<String> requestsList) {

        requestsList.getItems().clear();

        try {

            if (!Files.exists(requestsPath)) {

                Files.createDirectories(requestsPath.getParent());

                Files.write(requestsPath, new ArrayList<>());
            }

            List<String> requests =
                    Files.readAllLines(requestsPath);

            if (requests.isEmpty()) {

                requestsList.getItems().add(
                        "No adoption requests."
                );
            }

            else {

                requestsList.getItems().addAll(requests);
            }

        } catch (Exception ex) {

            requestsList.getItems().add(
                    "Could not load requests."
            );
        }
    }

    private void updateRequestStatus(
            ListView<String> requestsList,
            String newStatus,
            boolean approveAnimal,
            Label messageLabel
    ) {

        int selectedIndex =
                requestsList.getSelectionModel().getSelectedIndex();

        if (selectedIndex < 0) {

            messageLabel.setStyle("-fx-text-fill: #e74c3c;");
            messageLabel.setText("Select a request first.");

            return;
        }

        try {

            List<String> requests =
                    Files.readAllLines(requestsPath);

            String request = requests.get(selectedIndex);

            request = request
                    .replace("IN_ASTEPTARE", newStatus)
                    .replace("APROBATA", newStatus)
                    .replace("RESPINSA", newStatus);

            requests.set(selectedIndex, request);

            Files.write(requestsPath, requests);

            if (approveAnimal) {

                String animalName =
                        extractAnimalName(request);

                for (Animal animal : animalService.getAnimale()) {

                    if (animal.getNume().equalsIgnoreCase(animalName)) {

                        animal.setDisponibilPentruAdoptie(false);

                        animalService.actualizeazaAnimal(animal);

                        break;
                    }
                }
            }

            refreshRequests(requestsList);

            messageLabel.setStyle("-fx-text-fill: #27ae60;");
            messageLabel.setText(
                    "Request updated successfully."
            );

        } catch (Exception ex) {

            messageLabel.setStyle("-fx-text-fill: #e74c3c;");
            messageLabel.setText(
                    "Could not update request."
            );
        }
    }

    private String extractAnimalName(String request) {

        try {

            int start =
                    request.indexOf("Animal: ");

            int end =
                    request.indexOf(" | User:");

            return request
                    .substring(start + 8, end)
                    .trim();

        } catch (Exception ex) {

            return "";
        }
    }

    private void clearFields(
            TextField numeField,
            TextField specieField,
            TextField rasaField,
            TextField varstaField,
            TextField sexField,
            ComboBox<String> availabilityBox
    ) {

        numeField.clear();
        specieField.clear();
        rasaField.clear();
        varstaField.clear();
        sexField.clear();

        availabilityBox.getSelectionModel().clearSelection();
    }

    private String inputStyle() {

        return "-fx-font-size: 13px;" +
                "-fx-padding: 10;" +
                "-fx-background-color: white;" +
                "-fx-background-radius: 14;" +
                "-fx-border-radius: 14;" +
                "-fx-border-color: #dfe6e9;";
    }

    private String greenButton() {

        return "-fx-background-color: linear-gradient(to right, #2ecc71, #00b894);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 14;" +
                "-fx-padding: 10 16;";
    }

    private String blueButton() {

        return "-fx-background-color: linear-gradient(to right, #3498db, #0984e3);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 14;" +
                "-fx-padding: 10 16;";
    }

    private String redButton() {

        return "-fx-background-color: linear-gradient(to right, #ff7675, #d63031);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 14;" +
                "-fx-padding: 10 16;";
    }

    private String cardStyle() {

        return "-fx-background-color: rgba(255,255,255,0.96);" +
                "-fx-background-radius: 28;" +
                "-fx-effect: dropshadow(gaussian, rgba(35,59,83,0.22), 24, 0, 0, 8);";
    }
}