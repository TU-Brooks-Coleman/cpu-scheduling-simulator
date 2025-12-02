package com.scheduler.ui;

import com.scheduler.scheduling.ScheduleResult;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

// Displays the results table with averages below it.

public class Results extends VBox {
    private final ObservableList<ScheduleResult> resultsList;
    private final TableView<ScheduleResult> table;
    private final Label averagesLabel;

    public Results() {
        this.resultsList = FXCollections.observableArrayList();

        // TableView setup
        table = new TableView<>(resultsList);

        TableColumn<ScheduleResult, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(data -> new javafx.beans.property.SimpleStringProperty(data.getValue().getProcessId()));

        TableColumn<ScheduleResult, Number> ctCol = new TableColumn<>("CT");
        ctCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getCompletionTime()));

        TableColumn<ScheduleResult, Number> tatCol = new TableColumn<>("TAT");
        tatCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getTurnaroundTime()));

        TableColumn<ScheduleResult, Number> wtCol = new TableColumn<>("WT");
        wtCol.setCellValueFactory(data -> new javafx.beans.property.SimpleIntegerProperty(data.getValue().getWaitingTime()));

        // disable UI column sorting to keep order from SchedulingOutput
        table.getColumns().forEach(col -> col.setSortable(false));

        table.getColumns().addAll(java.util.Arrays.asList(idCol, ctCol, tatCol, wtCol));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(200);
        
        // Label for averages
        averagesLabel = new Label("Averages: WT = -, TAT = -");
        averagesLabel.setStyle("-fx-font-weight: bold;");

        Label outputTableLabel = new Label("Output Table");
        outputTableLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");
        outputTableLabel.maxWidthProperty().bind(table.widthProperty());
        outputTableLabel.setAlignment(Pos.CENTER);

        this.setPadding(new Insets(10,0,0,0));
        this.getChildren().addAll(outputTableLabel, table, averagesLabel);
        VBox.setVgrow(table, Priority.ALWAYS);

    }

    // Method to update results
    public void setResults(java.util.List<ScheduleResult> results) {
        resultsList.setAll(results);

        // Compute averages
        double avgWT = results.stream().mapToInt(ScheduleResult::getWaitingTime).average().orElse(0);
        double avgTAT = results.stream().mapToInt(ScheduleResult::getTurnaroundTime).average().orElse(0);

        averagesLabel.setText(String.format("Averages: WT = %.2f, TAT = %.2f", avgWT, avgTAT));
    }

    public TableView<ScheduleResult> getTable() {
        return table;
    }
}