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
import model.Adoptator;
import model.Animal;
import model.Programare;
import service.AnimalService;
import service.ProgramareService;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;

public class AdoptatorDashboard {

    private AnimalService animalService = new AnimalService();
    private ProgramareService programareService = new ProgramareService();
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
        MenuItem myWalksItem = new MenuItem("My walk schedules");
        requestsMenu.getItems().addAll(viewRequestsItem, myWalksItem);

        Menu accountMenu = new Menu("Account");
        MenuItem logoutItem = new MenuItem("Logout");
        MenuItem exitItem = new MenuItem("Exit");
        accountMenu.getItems().addAll(logoutItem, exitItem);

        menuBar.getMenus().addAll(animalsMenu, requestsMenu, accountMenu);

        Label title = new Label("Adoptator Dashboard");
        title.setStyle("-fx-font-size: 26px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        Label subtitle = new Label("Explore available pets, follow your requests, and schedule a walk.");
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
        tableView.setPrefHeight(390);
        tableView.setMaxHeight(390);
        tableView.setFixedCellSize(36);
        tableView.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        tableView.setStyle(tableStyle());

        TableColumn<Animal, String> numeCol = new TableColumn<>("Name");
        numeCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getNume()));
        numeCol.setStyle("-fx-alignment: CENTER_LEFT;");

        TableColumn<Animal, String> specieCol = new TableColumn<>("Species");
        specieCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSpecie()));
        specieCol.setStyle("-fx-alignment: CENTER_LEFT;");

        TableColumn<Animal, String> rasaCol = new TableColumn<>("Breed");
        rasaCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getRasa()));
        rasaCol.setStyle("-fx-alignment: CENTER_LEFT;");

        TableColumn<Animal, Number> varstaCol = new TableColumn<>("Age");
        varstaCol.setCellValueFactory(data -> new SimpleIntegerProperty(data.getValue().getVarsta()));
        varstaCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Animal, String> sexCol = new TableColumn<>("Sex");
        sexCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getSex()));
        sexCol.setStyle("-fx-alignment: CENTER;");

        TableColumn<Animal, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(data ->
                new SimpleStringProperty(data.getValue().isDisponibilPentruAdoptie() ? "Available" : "Adopted"));
        statusCol.setStyle("-fx-alignment: CENTER;");

        tableView.getColumns().setAll(numeCol, specieCol, rasaCol, varstaCol, sexCol, statusCol);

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
        myRequestsList.setPrefHeight(120);

        Button refreshMyRequestsButton = new Button("Refresh my requests");
        refreshMyRequestsButton.setStyle(blueButton());
        refreshMyRequestsButton.setMaxWidth(Double.MAX_VALUE);

        Label requestNotificationLabel = new Label();
        requestNotificationLabel.setWrapText(true);
        requestNotificationLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #102a43;");

        refreshMyRequestsButton.setOnAction(e -> refreshMyRequests(myRequestsList, requestNotificationLabel));

        viewRequestsItem.setOnAction(e -> showMyAdoptionRequests());
        myWalksItem.setOnAction(e -> showMyWalkSchedules());

        logoutItem.setOnAction(e -> {
            Session.username = null;
            Session.role = null;
            Session.userId = 0;
            Session.adoptatorId = 0;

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
        leftCard.setPrefHeight(560);
        leftCard.setMaxHeight(560);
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

        Label walkTitle = new Label("Schedule a Pet Walk");
        walkTitle.setStyle("-fx-font-size: 18px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        Label walkInfo = new Label("Select a pet from the table, choose a date, then schedule a walk.");
        walkInfo.setWrapText(true);
        walkInfo.setStyle("-fx-font-size: 12px; -fx-text-fill: #486581;");

        DatePicker walkDatePicker = new DatePicker();
        walkDatePicker.setPromptText("Choose date");
        walkDatePicker.setPrefHeight(35);
        walkDatePicker.setMaxWidth(Double.MAX_VALUE);
        walkDatePicker.setStyle(inputStyle());

        ComboBox<String> walkTimeCombo = new ComboBox<>();
        walkTimeCombo.getItems().addAll(
                "09:00", "10:00", "11:00", "12:00",
                "14:00", "15:00", "16:00", "17:00"
        );
        walkTimeCombo.setPromptText("Choose hour");
        walkTimeCombo.setPrefHeight(35);
        walkTimeCombo.setMaxWidth(Double.MAX_VALUE);
        walkTimeCombo.setStyle(inputStyle());

        Button walkButton = new Button("🐾 Schedule walk");
        walkButton.setStyle(greenButton());
        walkButton.setMaxWidth(Double.MAX_VALUE);

        Label selectedPetLabel = new Label("Selected pet: none");
        selectedPetLabel.setWrapText(true);
        selectedPetLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: #102a43;");

        Label walkMessage = new Label();
        walkMessage.setWrapText(true);

        tableView.getSelectionModel().selectedItemProperty().addListener((obs, oldSelection, newSelection) -> {
            if (newSelection != null) {
                selectedPetLabel.setText("Selected pet: " + newSelection.getNume() + " (" + newSelection.getSpecie() + ")");
            } else {
                selectedPetLabel.setText("Selected pet: none");
            }
        });

        walkButton.setOnAction(e -> {
            Animal selectedAnimal = tableView.getSelectionModel().getSelectedItem();

            if (selectedAnimal == null) {
                walkMessage.setStyle("-fx-text-fill: #e74c3c;");
                walkMessage.setText("Please select a pet from the table.");
                return;
            }

            if (walkDatePicker.getValue() == null || walkTimeCombo.getValue() == null) {
                walkMessage.setStyle("-fx-text-fill: #e74c3c;");
                walkMessage.setText("Please choose date and hour.");
                return;
            }

            if (Session.adoptatorId == 0) {
                walkMessage.setStyle("-fx-text-fill: #e74c3c;");
                walkMessage.setText("Could not identify the logged adoptator.");
                return;
            }

            Adoptator adoptator = new Adoptator();
            adoptator.setId(Session.adoptatorId);

            String dataProgramare = walkDatePicker.getValue().toString();
            String tipProgramare = "Plimbare animal - ora " + walkTimeCombo.getValue();

            if (programareService.existaProgramare(
                    selectedAnimal.getId(),
                    dataProgramare,
                    tipProgramare)) {

                walkMessage.setStyle("-fx-text-fill: #e74c3c;");
                walkMessage.setText("This pet is already scheduled at this time.");
                return;
            }

            Programare programare = new Programare(
                    0,
                    selectedAnimal,
                    adoptator,
                    dataProgramare,
                    tipProgramare
            );

            programareService.adaugaProgramare(programare);

            walkMessage.setStyle("-fx-text-fill: #27ae60;");
            walkMessage.setText("Walk scheduled successfully for " + selectedAnimal.getNume() + ".");

            walkDatePicker.setValue(null);
            walkTimeCombo.getSelectionModel().clearSelection();
        });

        VBox walkCard = new VBox(
                9,
                walkTitle,
                walkInfo,
                selectedPetLabel,
                walkDatePicker,
                walkTimeCombo,
                walkButton,
                walkMessage
        );

        walkCard.setPadding(new Insets(16));
        walkCard.setMaxHeight(300);
        walkCard.setStyle(cardStyle());

        VBox rightPanel = new VBox(14, heroCard, requestsCard, walkCard);
        rightPanel.setPrefWidth(460);
        rightPanel.setMaxWidth(460);

        HBox content = new HBox(20, leftCard, rightPanel);
        content.setPadding(new Insets(18));
        content.setAlignment(Pos.TOP_CENTER);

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

    private void showMyAdoptionRequests() {
        Stage requestsStage = new Stage();

        Label requestsTitle = new Label("My Adoption Requests");
        requestsTitle.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        ListView<String> requestsView = new ListView<>();
        requestsView.setPrefHeight(350);

        Label infoLabel = new Label();
        infoLabel.setWrapText(true);

        try {
            Path path = Paths.get("src/data/adoption_requests.txt");

            if (!Files.exists(path)) {
                requestsView.getItems().add("You have no adoption requests.");
            } else {
                List<String> allRequests = Files.readAllLines(path);
                boolean found = false;

                for (String request : allRequests) {
                    if (request.contains("User: " + Session.username)) {
                        requestsView.getItems().add(request);
                        found = true;

                        if (request.contains("APROBATA")) {
                            infoLabel.setStyle("-fx-text-fill: #27ae60; -fx-font-size: 13px;");
                            infoLabel.setText("One of your requests was approved.");
                        } else if (request.contains("RESPINSA")) {
                            infoLabel.setStyle("-fx-text-fill: #e74c3c; -fx-font-size: 13px;");
                            infoLabel.setText("One of your requests was rejected.");
                        } else {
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
        closeButton.setStyle(blueButton());
        closeButton.setOnAction(ev -> requestsStage.close());

        VBox layout = new VBox(16, requestsTitle, requestsView, infoLabel, closeButton);
        layout.setAlignment(Pos.CENTER);
        layout.setPadding(new Insets(24));
        layout.setStyle("-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);");

        Scene scene = new Scene(layout, 650, 500);

        requestsStage.setTitle("My Adoption Requests");
        requestsStage.setScene(scene);
        requestsStage.show();
    }

    private void showMyWalkSchedules() {
        Stage stage = new Stage();

        Label title = new Label("My Walk Schedules");
        title.setStyle("-fx-font-size: 25px; -fx-font-weight: bold; -fx-text-fill: #102a43;");

        Label subtitle = new Label("Here you can see and cancel your scheduled pet walks.");
        subtitle.setStyle("-fx-font-size: 13px; -fx-text-fill: #486581;");

        TableView<Programare> table = new TableView<>();
        table.setPrefHeight(360);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY_FLEX_LAST_COLUMN);
        table.setStyle(tableStyle());

        TableColumn<Programare, String> animalCol = new TableColumn<>("Animal");
        animalCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getAnimal() != null ? data.getValue().getAnimal().getNume() : "-"
        ));

        TableColumn<Programare, String> speciesCol = new TableColumn<>("Species");
        speciesCol.setCellValueFactory(data -> new SimpleStringProperty(
                data.getValue().getAnimal() != null ? data.getValue().getAnimal().getSpecie() : "-"
        ));

        TableColumn<Programare, String> dateCol = new TableColumn<>("Date");
        dateCol.setCellValueFactory(data -> new SimpleStringProperty(data.getValue().getDataProgramare()));

        TableColumn<Programare, String> hourCol = new TableColumn<>("Hour");
        hourCol.setCellValueFactory(data -> new SimpleStringProperty(extractHour(data.getValue().getTipProgramare())));

        TableColumn<Programare, String> typeCol = new TableColumn<>("Type");
        typeCol.setCellValueFactory(data -> new SimpleStringProperty("Pet walk"));

        table.getColumns().setAll(animalCol, speciesCol, dateCol, hourCol, typeCol);

        ObservableList<Programare> programari = FXCollections.observableArrayList(
                programareService.getProgramariAdoptator(Session.adoptatorId)
        );

        table.setItems(programari);

        Label message = new Label();
        message.setWrapText(true);
        message.setStyle("-fx-font-size: 12px; -fx-text-fill: #102a43;");

        Button deleteButton = new Button("Cancel selected walk");
        deleteButton.setStyle(redButton());
        deleteButton.setMaxWidth(Double.MAX_VALUE);

        deleteButton.setOnAction(e -> {
            Programare selected = table.getSelectionModel().getSelectedItem();

            if (selected == null) {
                message.setStyle("-fx-text-fill: #e74c3c;");
                message.setText("Please select a schedule first.");
                return;
            }

            programareService.stergeProgramare(selected.getId());
            programari.remove(selected);

            message.setStyle("-fx-text-fill: #27ae60;");
            message.setText("Walk schedule cancelled successfully.");
        });

        Button refreshButton = new Button("Refresh");
        refreshButton.setStyle(blueButton());
        refreshButton.setMaxWidth(Double.MAX_VALUE);

        refreshButton.setOnAction(e -> {
            programari.setAll(programareService.getProgramariAdoptator(Session.adoptatorId));
            message.setText("");
        });

        HBox buttons = new HBox(10, refreshButton, deleteButton);
        buttons.setAlignment(Pos.CENTER);
        HBox.setHgrow(refreshButton, Priority.ALWAYS);
        HBox.setHgrow(deleteButton, Priority.ALWAYS);

        VBox card = new VBox(14, title, subtitle, table, buttons, message);
        card.setPadding(new Insets(22));
        card.setStyle(cardStyle());

        BorderPane root = new BorderPane(card);
        root.setPadding(new Insets(20));
        root.setStyle("-fx-background-color: linear-gradient(to bottom right, #6dd5fa, #a29bfe, #55efc4);");

        Scene scene = new Scene(root, 760, 560);

        stage.setTitle("My Walk Schedules");
        stage.setScene(scene);
        stage.show();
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

    private String extractHour(String tipProgramare) {
        if (tipProgramare == null) {
            return "-";
        }

        if (tipProgramare.contains("ora ")) {
            return tipProgramare.substring(tipProgramare.indexOf("ora ") + 4);
        }

        return "-";
    }

    private String inputStyle() {
        return "-fx-font-size: 12px;" +
                "-fx-padding: 8;" +
                "-fx-background-color: white;" +
                "-fx-background-radius: 13;" +
                "-fx-border-radius: 13;" +
                "-fx-border-color: #dfe6e9;";
    }

    private String tableStyle() {
        return "-fx-background-color: white;" +
                "-fx-background-radius: 18;" +
                "-fx-border-radius: 18;" +
                "-fx-border-color: #d7eef8;" +
                "-fx-border-width: 1;" +
                "-fx-padding: 6;" +
                "-fx-font-size: 13px;" +
                "-fx-selection-bar: #13a8d8;" +
                "-fx-selection-bar-non-focused: #13a8d8;";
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

    private String redButton() {
        return "-fx-background-color: linear-gradient(to right, #e74c3c, #c0392b);" +
                "-fx-text-fill: white;" +
                "-fx-font-weight: bold;" +
                "-fx-background-radius: 13;" +
                "-fx-padding: 8 14;";
    }

    private String cardStyle() {
        return "-fx-background-color: rgba(255,255,255,0.96);" +
                "-fx-background-radius: 26;" +
                "-fx-effect: dropshadow(gaussian, rgba(35,59,83,0.20), 20, 0, 0, 7);";
    }
}