package com.scheduler.ui;

import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.geometry.Pos;

// Allows user to select scheduling algorithm and input quantum if needed.

public class AlgorithmSelection extends VBox {
    private final ComboBox<String> algorithmBox;
    private final TextField quantumField;

    public AlgorithmSelection() {
        Label label = new Label("Select Scheduling Algorithm:");

        // ComboBox for algorithms
        algorithmBox = new ComboBox<>();
        algorithmBox.getItems().addAll("FCFS", "SJF", "SRTF", "Round Robin", "Priority");
        algorithmBox.setValue("FCFS"); // default selection

        // Quantum field (only relevant for Round Robin)
        quantumField = new TextField();
        quantumField.setPromptText("Quantum (for Round Robin)");
        quantumField.setDisable(true);

        // Enable quantum field only when Round Robin is chosen
        algorithmBox.setOnAction(e -> {
            if ("Round Robin".equals(algorithmBox.getValue())) {
                quantumField.setDisable(false);
            } else {
                quantumField.setDisable(true);
                quantumField.clear();
            }
        });

        this.setSpacing(10);
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(label, algorithmBox, quantumField);
    }

    // Getters so App.java can use the selection
    public String getSelectedAlgorithm() {
        return algorithmBox.getValue();
    }

    public Integer getQuantum() {
        if (!quantumField.isDisabled() && !quantumField.getText().isEmpty()) {
            try {
                return Integer.parseInt(quantumField.getText());
            } catch (NumberFormatException e) {
                return null; // invalid input
            }
        }
        return null;
    }
}