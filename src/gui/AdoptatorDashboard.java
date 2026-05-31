package gui;

import config.Session;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.*;
import javafx.geometry.*;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.*;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import model.Animal;
import model.Donatie;
import service.AnimalService;
import service.DonatieService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;





public class AdoptatorDashboard {

    private AnimalService animalService = new AnimalService();
    private DonatieService donatieService = new DonatieService();
    private ObservableList<Animal> animaleObservable = FXCollections.observableArrayList();

    private final Path requestsPath = Paths.get("src/data/adoption_requests.txt");

    public void show() {
        Stage stage = new Stage();

        MenuBar menuBar = new MenuBar();

        Menu animalsMenu = new Menu("Animals");
        MenuItem refreshAnimalsItem = new MenuItem("Refresh animals");
        animalsMenu.getItems().add(refreshAnimalsItem);

        Menu requestsMenu = new Menu("My Requests");
        MenuItem viewRequestsItem = new MenuItem("View my requests");
        requestsMenu.getItems().add(viewRequestsItem);

        Menu accountMenu = new Menu("Account");
        MenuItem logoutItem = new MenuItem("Logout");
        MenuItem exitItem = new MenuItem("Exit");
        accountMenu.getItems().addAll(logoutItem, exitItem);

        menuBar.getMenus().addAll(animalsMenu, requestsMenu, accountMenu);

        Label title = new Label("Adoptator Dashboard");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        Label subtitle = new Label("Explore available pets, follow your requests, and support the shelter.");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #486581;");

        ComboBox<String> filterCombo = new ComboBox<>();
        filterCombo.getItems().addAll("Specie", "Rasa", "Varsta", "Sex", "Status");
        filterCombo.setPromptText("Filter by");
        filterCombo.setPrefWidth(120);
        filterCombo.setStyle(inputStyle());

        TextField filterField = new TextField();
        filterField.setPromptText("Value");
        filterField.setPrefWidth(150);
        filterField.setStyle(inputStyle());

        Button applyFilterButton = new Button("Apply");
        applyFilterButton.setStyle(blueButton());

        Button clearFilterButton = new Button("Clear");
        clearFilterButton.setStyle(darkButton());

        HBox filterBar = new HBox(8, filterCombo, filterField, applyFilterButton, clearFilterButton);
        filterBar.setAlignment(Pos.CENTER_LEFT);

        TableView<Animal> tableView = new TableView<>();
        tableView.setPrefHeight(300);
        tableView.setMaxHeight(300);
        tableView.setStyle("-fx-background-radius: 16; -fx-border-radius: 16;");

        TableColumn<Animal, String> numeCol = new TableColumn<>("Name");
        numeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNume()));

        TableColumn<Animal, String> specieCol = new TableColumn<>("Species");
        specieCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSpecie()));

        TableColumn<Animal, String> rasaCol = new TableColumn<>("Breed");
        rasaCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRasa()));

        TableColumn<Animal, Number> varstaCol = new TableColumn<>("Age");
        varstaCol.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getVarsta()));

        TableColumn<Animal, String> sexCol = new TableColumn<>("Sex");
        sexCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSex()));

        TableColumn<Animal, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().isDisponibilPentruAdoptie() ? "Available" : "Adopted"));

        tableView.getColumns().setAll(numeCol, specieCol, rasaCol, varstaCol, sexCol, statusCol);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);

        refreshAnimals(tableView);

        tableView.setRowFactory(tv -> {
            TableRow<Animal> row = new TableRow<>();

            row.setOnMouseClicked(event -> {
                if (event.getClickCount() == 2 && !row.isEmpty()) {
                    new AnimalDetailsWindow().show(row.getItem());
                }
            });

            return row;
        });

        applyFilterButton.setOnAction(e -> {
            String criteriu = filterCombo.getValue();
            String valoare = filterField.getText().toLowerCase();

            if (criteriu == null || valoare.isEmpty()) {
                return;
            }

            List<Animal> filtrate = animaleObservable.stream()
                    .filter(animal -> {
                        switch (criteriu) {
                            case "Specie":
                                return animal.getSpecie().toLowerCase().contains(valoare);
                            case "Rasa":
                                return animal.getRasa().toLowerCase().contains(valoare);
                            case "Varsta":
                                return String.valueOf(animal.getVarsta()).contains(valoare);
                            case "Sex":
                                return animal.getSex().toLowerCase().contains(valoare);
                            case "Status":
                                return (animal.isDisponibilPentruAdoptie() ? "available" : "adopted").contains(valoare);
                            default:
                                return true;
                        }
                    })
                    .collect(Collectors.toList());

            tableView.setItems(FXCollections.observableArrayList(filtrate));
        });

        clearFilterButton.setOnAction(e -> {
            filterField.clear();
            filterCombo.getSelectionModel().clearSelection();
            refreshAnimals(tableView);
        });

        refreshAnimalsItem.setOnAction(e -> refreshAnimals(tableView));

        ListView<String> myRequestsList = new ListView<>();
        myRequestsList.setPrefHeight(135);

        Button refreshMyRequestsButton = new Button("Refresh my requests");
        refreshMyRequestsButton.setStyle(blueButton());
        refreshMyRequestsButton.setMaxWidth(Double.MAX_VALUE);

        Label requestNotificationLabel = new Label();
        requestNotificationLabel.setWrapText(true);
        requestNotificationLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #102a43;");

        refreshMyRequestsButton.setOnAction(e -> refreshMyRequests(myRequestsList, requestNotificationLabel));
        
        viewRequestsItem.setOnAction(e -> {

    Stage requestsStage = new Stage();

    Label requestsTitle = new Label("My Adoption Requests");
    requestsTitle.setStyle(
            "-fx-font-size: 24px;" +
            "-fx-font-weight: bold;" +
            "-fx-text-fill: #102a43;"
    );

    ListView<String> requestsView = new ListView<>();
    requestsView.setPrefHeight(350);

    Label infoLabel = new Label();
    infoLabel.setWrapText(true);

    try {

        Path path = Paths.get("src/data/adoption_requests.txt");

        if (!Files.exists(path)) {

            requestsView.getItems().add("You have no adoption requests.");
        }
        else {

            List<String> allRequests = Files.readAllLines(path);

            boolean found = false;

            for (String request : allRequests) {

                if (request.contains("User: " + Session.username)) {

                    requestsView.getItems().add(request);

                    found = true;

                    if (request.contains("APROBATA")) {

                        infoLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-size: 13px;");
                        infoLabel.setText("One of your requests was approved.");
                    }

                    else if (request.contains("RESPINSA")) {

                        infoLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px;");
                        infoLabel.setText("One of your requests was rejected.");
                    }

                    else {

                        infoLabel.setStyle("-fx-text-fill: #102a43; -fx-font-size: 13px;");
                        infoLabel.setText("Your request is still pending.");
                    }
                }
            }

            if (!found) {
                requestsView.getItems().add("You have no adoption requests.");
            }
        }

    } catch (Exception ex) {

        requestsView.getItems().add("Could not load requests.");
    }

    Button closeButton = new Button("Close");
    closeButton.setStyle(
            "-fx-background-color: linear-gradient(to right, #3498db, #0984e3);" +
            "-fx-text-fill: white;" +
            "-fx-font-weight: bold;" +
            "-fx-background-radius: 14;" +
            "-fx-padding: 10 18;"
    );

    closeButton.setOnAction(ev -> requestsStage.close());

    VBox layout = new VBox(
            16,
            requestsTitle,
            requestsView,
            infoLabel,
            closeButton
    );

    layout.setAlignment(Pos.CENTER);
    layout.setPadding(new Insets(24));

    layout.setStyle(
            "-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);"
    );

    Scene scene = new Scene(layout, 650, 500);

    requestsStage.setTitle("My Adoption Requests");
    requestsStage.setScene(scene);
    requestsStage.show();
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

        VBox leftCard = new VBox(13, title, subtitle, filterBar, tableView);
        leftCard.setPadding(new Insets(20));
        leftCard.setPrefWidth(560);
        leftCard.setMaxWidth(560);
        leftCard.setStyle(cardStyle());

        ImageView heroImage = new ImageView(new Image("file:src/images/adoption-family.png"));
        heroImage.setFitWidth(460);
        heroImage.setFitHeight(175);
        heroImage.setPreserveRatio(true);
        heroImage.setSmooth(true);

        StackPane heroCard = new StackPane(heroImage);
        heroCard.setPrefSize(460, 175);
        heroCard.setMaxSize(460, 175);
        heroCard.setStyle(
                "-fx-background-color: rgba(255,255,255,0.30);" +
                "-fx-background-radius: 24;" +
                "-fx-padding: 8;" +
                "-fx-effect: dropshadow(gaussian, rgba(35,59,83,0.25), 18, 0, 0, 6);"
        );

        Label requestsTitle = new Label("My Adoption Requests");
        requestsTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        VBox requestsCard = new VBox(
                9,
                requestsTitle,
                myRequestsList,
                refreshMyRequestsButton,
                requestNotificationLabel
        );
        requestsCard.setPadding(new Insets(16));
        requestsCard.setStyle(cardStyle());

        Label donationTitle = new Label("Donation Form");
        donationTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        TextField donorField = new TextField();
        donorField.setPromptText("Donor name");
        donorField.setPrefHeight(35);
        donorField.setStyle(inputStyle());

        TextField amountField = new TextField();
        amountField.setPromptText("Amount");
        amountField.setPrefHeight(35);
        amountField.setStyle(inputStyle());

        TextField dateField = new TextField();
        dateField.setPromptText("YYYY-MM-DD");
        dateField.setPrefHeight(35);
        dateField.setStyle(inputStyle());

        TextField typeField = new TextField();
        typeField.setPromptText("Donation type");
        typeField.setPrefHeight(35);
        typeField.setStyle(inputStyle());

        Button donateButton = new Button("♡ Add donation");
        donateButton.setStyle(greenButton());
        donateButton.setMaxWidth(Double.MAX_VALUE);

        Label donationMessage = new Label();
        donationMessage.setWrapText(true);

        donateButton.setOnAction(e -> {
            try {
                String donor = donorField.getText();
                String amountText = amountField.getText();
                String date = dateField.getText();
                String type = typeField.getText();

                if (donor.isEmpty() || amountText.isEmpty() || date.isEmpty() || type.isEmpty()) {
                    donationMessage.setStyle("-fx-text-fill: #e74c3c;");
                    donationMessage.setText("Please complete all donation fields.");
                    return;
                }

                Donatie donatie = new Donatie(
                        0,
                        donor,
                        Double.parseDouble(amountText),
                        date,
                        type
                );

                donatieService.adaugaDonatie(donatie);

                donationMessage.setStyle("-fx-text-fill: #27ae60;");
                donationMessage.setText("Donation added successfully.");

                donorField.clear();
                amountField.clear();
                dateField.clear();
                typeField.clear();

            } catch (NumberFormatException ex) {
                donationMessage.setStyle("-fx-text-fill: #e74c3c;");
                donationMessage.setText("Amount must be a number.");
            }
        });

        VBox donationCard = new VBox(
                9,
                donationTitle,
                donorField,
                amountField,
                dateField,
                typeField,
                donateButton,
                donationMessage
        );

        donationCard.setPadding(new Insets(16));
        donationCard.setMaxHeight(300);
        donationCard.setStyle(cardStyle());

        VBox rightPanel = new VBox(14, heroCard, requestsCard, donationCard);
        rightPanel.setPrefWidth(460);
        rightPanel.setMaxWidth(460);

        HBox content = new HBox(20, leftCard, rightPanel);
        content.setPadding(new Insets(18));
        content.setAlignment(Pos.CENTER);

        BorderPane root = new BorderPane();
        root.setTop(menuBar);
        root.setCenter(content);
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);");

        Scene scene = new Scene(root, 1080, 690);

        stage.setTitle("HomeForPets - Adoptator Dashboard");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();

        refreshMyRequests(myRequestsList, requestNotificationLabel);
    }

    private void refreshAnimals(TableView<Animal> tableView) {
        animaleObservable.clear();

        for (Animal animal : animalService.getAnimale()) {
            if (animal.isDisponibilPentruAdoptie()) {
                animaleObservable.add(animal);
            }
        }

        tableView.setItems(animaleObservable);
    }

    private void refreshMyRequests(ListView<String> myRequestsList, Label notificationLabel) {
        myRequestsList.getItems().clear();
        notificationLabel.setText("");

        if (Session.username == null) {
            myRequestsList.getItems().add("You are not logged in.");
            return;
        }

        try {
            if (!Files.exists(requestsPath)) {
                myRequestsList.getItems().add("You have no adoption requests yet.");
                return;
            }

            List<String> allRequests = Files.readAllLines(requestsPath);

            int count = 0;
            boolean hasApproved = false;
            boolean hasRejected = false;

            for (String request : allRequests) {
                if (request.contains("User: " + Session.username)) {
                    myRequestsList.getItems().add(request);
                    count++;

                    if (request.contains("Status: APROBATA")) {
                        hasApproved = true;
                    }

                    if (request.contains("Status: RESPINSA")) {
                        hasRejected = true;
                    }
                }
            }

            if (count == 0) {
                myRequestsList.getItems().add("You have no adoption requests yet.");
            } else if (hasApproved) {
                notificationLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #27ae60;");
                notificationLabel.setText("Good news! One of your adoption requests was approved.");
            } else if (hasRejected) {
                notificationLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #e74c3c;");
                notificationLabel.setText("One of your adoption requests was rejected. You can still apply for another pet.");
            } else {
                notificationLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #102a43;");
                notificationLabel.setText("Your adoption request is still pending.");
            }

        } catch (Exception ex) {
            myRequestsList.getItems().add("Could not load your adoption requests.");
        }
    }

    private String inputStyle() {
        return "-fx-font-size: 12px;" +
                "-fx-padding: 8;" +
                "-fx-background-color: white;" +
                "-fx-background-radius: 13;" +
                "-fx-border-radius: 13;" +
                "-fx-border-color: #dfe6e9;";
    }

    private String blueButton() {
        return "-fx-background-color: linear-gradient(to right, #3498db, #0984e3);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 13;" +
                "-fx-padding: 8 14;";
    }

    private String darkButton() {
        return "-fx-background-color: #2d3436;" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 13;" +
                "-fx-padding: 8 14;";
    }

    private String greenButton() {
        return "-fx-background-color: linear-gradient(to right, #2ecc71, #00b894);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-font-size: 13px;" +
                "-fx-padding: 10;" +
                "-fx-background-radius: 15;";
    }

    private String cardStyle() {
        return "-fx-background-color: rgba(255,255,255,0.96);" +
                "-fx-background-radius: 26;" +
                "-fx-effect: dropshadow(gaussian, rgba(35,59,83,0.20), 20, 0, 0, 7);";
    }
}