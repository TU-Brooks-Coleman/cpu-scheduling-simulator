package com.example.ui;

import com.example.scheduling.Process;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Alert;
import javafx.scene.control.TextField;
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

        this.setSpacing(8);
        this.setAlignment(Pos.CENTER);
        this.setPadding(new Insets(10,0,0,0));
        this.getChildren().addAll(idField, arrivalField, burstField, priorityField);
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
