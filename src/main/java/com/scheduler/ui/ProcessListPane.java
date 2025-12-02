package com.scheduler.ui;

import com.scheduler.scheduling.Process;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import java.util.Arrays;

/**
 * Displays the list of processes in a table. No input fields here.
 */
public class ProcessListPane extends VBox {
    private final ObservableList<Process> processList = FXCollections.observableArrayList();
    private final TableView<Process> table = new TableView<>(processList);

    public ProcessListPane() {
        TableColumn<Process, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(d -> new javafx.beans.property.SimpleStringProperty(d.getValue().getId()));

        TableColumn<Process, Number> arrivalCol = new TableColumn<>("Arrival");
        arrivalCol.setCellValueFactory(d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getArrivalTime()));

        TableColumn<Process, Number> burstCol = new TableColumn<>("Burst");
        burstCol.setCellValueFactory(d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getBurstTime()));

        TableColumn<Process, Number> priorityCol = new TableColumn<>("Priority");
        priorityCol.setCellValueFactory(d -> new javafx.beans.property.SimpleIntegerProperty(d.getValue().getPriority()));
        table.getColumns().addAll(Arrays.asList(idCol, arrivalCol, burstCol, priorityCol));
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setPrefHeight(220);

        Label header = new Label("Process List");
        header.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        StackPane headerWrapper = new StackPane(header);
        headerWrapper.maxWidthProperty().bind(table.widthProperty());
        StackPane.setAlignment(header, Pos.CENTER);

        this.setSpacing(8);
        this.setAlignment(Pos.TOP_CENTER);
        this.getChildren().addAll(headerWrapper, table);
        VBox.setVgrow(table, Priority.ALWAYS);
    }

    public ObservableList<Process> getProcessList() { return processList; }
    public TableView<Process> getTable() { return table; }
}
