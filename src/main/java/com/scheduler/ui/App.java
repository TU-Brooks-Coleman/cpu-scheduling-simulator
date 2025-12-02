/*
 *  Brooks Coleman
 *  COSC 439 Operating Systems
 *  CPU Scheduling Simulation
 *  2 December 2025
 * 
 *  This project simulates various CPU scheduling algorithms with a GUI.
 */

package com.scheduler.ui;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import com.scheduler.algorithms.FCFS;
import com.scheduler.algorithms.RoundRobin;
import com.scheduler.algorithms.SJF;
import com.scheduler.algorithms.SRTF;
import com.scheduler.scheduling.*;
import com.scheduler.scheduling.Process;

// Main application class that sets up the UI and handles interactions.

public class App extends Application {

    @SuppressWarnings("exports")
    @Override
    public void start(Stage stage) {
        // New separated components
        Label title = new Label("CPU Scheduling Simulation");
        title.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
        AlgorithmSelection algorithmSelection = new AlgorithmSelection();
        ProcessForm processForm = new ProcessForm();
        ProcessListPane processListPane = new ProcessListPane();
        Results resultsPane = new Results();
        Simulation simulationPane = new Simulation();

        Button runButton = new Button("Run Simulation");
        runButton.setOnAction(e -> {
            runButton.setDisable(true); // prevent double-clicks

            // Gather processes and run selected algorithm
            try {
                var processes = processListPane.getProcessList();
                if (processes.isEmpty()) {
                    Alert alert = new Alert(Alert.AlertType.WARNING, "No processes entered!");
                    alert.showAndWait();
                    return;
                }

                String algo = algorithmSelection.getSelectedAlgorithm();
                Integer quantum = algorithmSelection.getQuantum();

                // resets time for re-running simulations
                for (Process p : processes) {
                    p.resetRemainingTime();
                }

                SchedulingOutput output = runSimulation(algo, quantum, processes);

                if (output != null) {
                    resultsPane.setResults(output.getResults());       // summary table
                    simulationPane.setSimulation(output.getTimeline()); // gantt chart
                }
            } finally {
                runButton.setDisable(false); // re-enable after run
            }
        });

        VBox algorithmSelectionPane = new VBox(15, algorithmSelection, runButton);
        algorithmSelectionPane.setAlignment(Pos.TOP_CENTER);
        algorithmSelectionPane.setPrefWidth(200);
        algorithmSelectionPane.getStyleClass().add("panel");

        // Button row (actions)
        Button addButton = new Button("Add Process");
        addButton.setOnAction(e -> {
            var p = processForm.buildProcess();
            if (p != null) {
                processListPane.getProcessList().add(p);
            }
        });

        Button preset1Button = new Button("Preset 1");
        preset1Button.setOnAction(e -> {
            processListPane.getProcessList().setAll(
                new Process("P1", 0, 6, 3),
                new Process("P2", 1, 2, 2),
                new Process("P3", 2, 1, 5),
                new Process("P4", 2, 4, 1)
            );
        });

        Button preset2Button = new Button("Preset 2");
        preset2Button.setOnAction(e -> {
            processListPane.getProcessList().setAll(
                new Process("P1", 0, 4, 1),
                new Process("P2", 0, 3, 1),
                new Process("P3", 1, 1, 1)
            );
        });

        Button preset3Button = new Button("Preset 3");
        preset3Button.setOnAction(e -> {
            processListPane.getProcessList().setAll(
                new Process("P1", 0, 10, 5),
                new Process("P2", 3, 2, 1)
            );
        });

        Button clearButton = new Button("Clear Processes");
        clearButton.setOnAction(e -> processListPane.getProcessList().clear());

        HBox buttonRow = new HBox(10, addButton, preset1Button, preset2Button, preset3Button, clearButton);
        buttonRow.setAlignment(Pos.CENTER);

        // Three-column layout
        HBox threeColumns = new HBox(40, processListPane, algorithmSelectionPane, resultsPane);
        threeColumns.setAlignment(Pos.TOP_CENTER);
        // Responsive growth: list and results expand, center (algorithm) stays minimal
        HBox.setHgrow(processListPane, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(resultsPane, javafx.scene.layout.Priority.ALWAYS);
        processListPane.setPrefWidth(300);
        resultsPane.setPrefWidth(300);
        algorithmSelectionPane.setPrefWidth(220);

        // Center simulation below
        // Allow horizontal scroll for long timelines
        ScrollPane simulationScroll = new ScrollPane(simulationPane);
        simulationScroll.setFitToWidth(true);
        simulationScroll.setPannable(true);
        simulationScroll.setHbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        simulationScroll.setVbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        HBox simulationWrapper = new HBox(simulationScroll);
        simulationWrapper.setAlignment(Pos.CENTER);

        // Theme toggle (top-right)
        ToggleButton themeToggle = new ToggleButton("Dark Mode");
        themeToggle.getStyleClass().add("panel");
        
        // Place title and toggle together BEFORE adding to root
        HBox titleRow = new HBox(10, title, themeToggle);
        titleRow.setAlignment(Pos.CENTER);

        VBox root = new VBox(18, titleRow, processForm, buttonRow, threeColumns, simulationWrapper);
        root.setAlignment(Pos.TOP_CENTER);
        root.setStyle("-fx-padding: 15px;");
        
        Scene scene = new Scene(root, 900, 700);

        // Load stylesheet and default to light mode
        scene.getStylesheets().add(getClass().getResource("/styles.css").toExternalForm());
        root.getStyleClass().add("light");

        themeToggle.setSelected(false);
        themeToggle.selectedProperty().addListener((obs, wasDark, isDark) -> {
            root.getStyleClass().removeAll("light", "dark");
            root.getStyleClass().add(isDark ? "dark" : "light");
            themeToggle.setText(isDark ? "Light Mode" : "Dark Mode");
        });

        stage.setScene(scene);
        stage.setTitle("CPU Scheduling Simulation");
        stage.show();
    }

    // Logic for running the selected scheduling algorithm
    private SchedulingOutput runSimulation(String algo, Integer quantum, java.util.List<Process> processes) {
        switch (algo) {
            case "FCFS":
                return new FCFS().schedule(processes);

            case "SJF":
                return new SJF().schedule(processes);

            case "SRTF":
                return new SRTF().schedule(processes);

            case "Round Robin":
                if (quantum != null) {
                    return new RoundRobin(quantum).schedule(processes);
                } else {
                    Alert alert = new Alert(Alert.AlertType.ERROR, "Quantum required for Round Robin!");
                    alert.showAndWait();
                    return null;
                }

            case "Priority":
                return new com.scheduler.algorithms.Priority().schedule(processes);

            default:
                Alert alert = new Alert(Alert.AlertType.ERROR, "Unknown algorithm selected!");
                alert.showAndWait();
                return null;
        }
    }

    public static void main(String[] args) {
        launch();
    }
}