package com.example.ui;

import com.example.scheduling.Process;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;

public class ProcessInput extends VBox {
    private final ObservableList<Process> processList;
    private final TableView<Process> table;

    public ProcessInput() {
        this.processList = FXCollections.observableArrayList();

        // Input fields
        TextField idField = new TextField();
        idField.setPromptText("Process ID");

        TextField arrivalField = new TextField();
        arrivalField.setPromptText("Arrival Time");

        TextField burstField = new TextField();
        burstField.setPromptText("Burst Time");

        TextField priorityField = new TextField();
        priorityField.setPromptText("Priority");

        // Add button
        Button addButton = new Button("Add Process");
        addButton.setOnAction(e -> {
            try {
                String id = idField.getText();
                int arrival = Integer.parseInt(arrivalField.getText());
                int burst = Integer.parseInt(burstField.getText());
                int priority = Integer.parseInt(priorityField.getText());

                Process p = new Process(id, arrival, burst, priority);
                processList.add(p);

                idField.clear();
                arrivalField.clear();
                burstField.clear();
                priorityField.clear();
            } catch (NumberFormatException ex) {
                Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter valid numbers for arrival, burst, and priority.");
                alert.showAndWait();
            }
        });

        Button preset1Button = new Button("Load Preset 1");
        preset1Button.setOnAction(e -> {
            processList.clear();
            processList.addAll(
                new Process("P1", 0, 6, 3),
                new Process("P2", 1, 2, 2),
                new Process("P3", 2, 1, 5),
                new Process("P4", 2, 4, 1)
            );
        });

        Button preset2Button = new Button("Load Preset 2");
        preset2Button.setOnAction(e -> {
            processList.clear();
            processList.addAll(
                new Process("P1", 0, 4, 1),
                new Process("P2", 0, 3, 1),
                new Process("P3", 1, 1, 1)
            );
        });

        // SRTF: multiple preemptions — P1 runs, P2 preempts, P3 preempts P2
        Button preset3Button = new Button("Load Preset 3");
        preset3Button.setOnAction(e -> {
            processList.clear();
            processList.addAll(
                new Process("P1", 0, 10, 5),  // long job, medium priority
                new Process("P2", 3, 2, 1)
            );
        });

        // Clear button
        Button clearButton = new Button("Clear Processes");
        clearButton.setOnAction(e -> processList.clear());

        // Put all buttons in a horizontal row
        HBox buttonRow = new HBox(10, addButton, preset1Button, preset2Button, preset3Button, clearButton);
        buttonRow.setAlignment(Pos.CENTER);

        // TableView setup
        table = new TableView<>(processList);

        TableColumn<Process, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getId()));

        TableColumn<Process, Number> arrivalCol = new TableColumn<>("Arrival");
        arrivalCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getArrivalTime()));

        TableColumn<Process, Number> burstCol = new TableColumn<>("Burst");
        burstCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getBurstTime()));

        TableColumn<Process, Number> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getPriority()));

        table.getColumns().addAll(java.util.Arrays.asList(idCol, arrivalCol, burstCol, priorityCol));
        table.setPrefHeight(200);

        // Label for process list
        Label processListLabel = new Label("Process List");
        processListLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        // Header wrapper that matches table width and centers the label
        StackPane processHeader = new StackPane(processListLabel);
        processHeader.maxWidthProperty().bind(table.widthProperty());
        StackPane.setAlignment(processListLabel, Pos.CENTER);

        // Section: header + table
        VBox tableSection = new VBox(5, processHeader, table);

        // Layout
        this.setSpacing(10);
        this.setPadding(new Insets(10,0,0,0));
        this.getChildren().addAll(idField, arrivalField, burstField, priorityField, buttonRow, tableSection);
    }

    public ObservableList<Process> getProcessList() {
        return processList;
    }

    public TableView<Process> getTable() {
        return table;
    }

}