package com.example.ui;

import com.example.scheduling.Process;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

/**
 * Holds only the input fields for creating a Process.
 * Button logic lives elsewhere to keep separated.
 */
public class ProcessForm extends VBox {
    private final TextField idField = new TextField();
    private final TextField arrivalField = new TextField();
    private final TextField burstField = new TextField();
    private final TextField priorityField = new TextField();

    public ProcessForm() {
        idField.setPromptText("Process ID");
        arrivalField.setPromptText("Arrival Time");
        burstField.setPromptText("Burst Time");
        priorityField.setPromptText("Priority");
        
        idField.setPrefWidth(100);
        arrivalField.setPrefWidth(100);
        burstField.setPrefWidth(100);
        priorityField.setPrefWidth(100);

        Label header = new Label("Add Process");
        header.setStyle("-fx-font-weight: bold; -fx-font-size: 14px;");

        HBox row1 = new HBox(8, idField, arrivalField);
        row1.setAlignment(Pos.CENTER);
        HBox row2 = new HBox(8, burstField, priorityField);
        row2.setAlignment(Pos.CENTER);

        this.setSpacing(6);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(10));
        this.setMaxWidth(450);
        this.getStyleClass().add("process-form");
        this.getChildren().addAll(header, row1, row2);
    }

    /**
     * Builds a Process from current field values. Returns null on validation error.
     */
    public Process buildProcess() {
        try {
            String id = idField.getText();
            if (id == null || id.isBlank()) throw new NumberFormatException();
            int arrival = Integer.parseInt(arrivalField.getText());
            int burst = Integer.parseInt(burstField.getText());
            int priority = Integer.parseInt(priorityField.getText());
            Process p = new Process(id, arrival, burst, priority);
            clearFields();
            return p;
        } catch (NumberFormatException ex) {
            Alert alert = new Alert(Alert.AlertType.ERROR, "Please enter a non-empty ID and valid numbers for arrival, burst, and priority.");
            alert.showAndWait();
            return null;
        }
    }

    public void clearFields() {
        idField.clear();
        arrivalField.clear();
        burstField.clear();
        priorityField.clear();
    }
}
