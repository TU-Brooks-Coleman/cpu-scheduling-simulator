package com.scheduler.ui;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

import java.util.List;

import com.scheduler.scheduling.ExecutionSlice;

/**
 * Displays a Gantt chart with a centered title above it.
 */
public class Simulation extends VBox {
    private final HBox ganttChart;
    private final Label titleLabel;

    public Simulation() {
        titleLabel = new Label("Simulation (Gantt Chart)");
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 16px;");
        ganttChart = new HBox(5); // spacing between blocks

        this.setSpacing(12);
        this.setAlignment(Pos.CENTER);
        this.getChildren().addAll(titleLabel, ganttChart);
    }

    // Update chart with scaled blocks
    public void setSimulation(List<ExecutionSlice> timeline){
        ganttChart.getChildren().clear();

        for (ExecutionSlice slice : timeline) {
            Label block = new Label(slice.getProcessId());
            block.getStyleClass().add("gantt-block");
            block.setStyle("-fx-alignment: center;");

            int width = slice.getDuration() * 30; // scale by duration
            block.setMinWidth(width);
            block.setPrefWidth(width);
            block.setMaxWidth(width);
            block.setMinHeight(40);

            // duration label (burst time)
            Label durationLabel = new Label(String.valueOf(slice.getDuration()));
            durationLabel.setMinWidth(width);
            durationLabel.setAlignment(Pos.CENTER);
            durationLabel.setStyle("-fx-text-fill: inherit;");

            VBox blockWithLabel = new VBox(block, durationLabel);
            blockWithLabel.setAlignment(Pos.CENTER);
            ganttChart.getChildren().add(blockWithLabel);
        }

        // Add total completion time to right of chart
        if (!timeline.isEmpty()) {
            ExecutionSlice last = timeline.get(timeline.size() - 1);
            int totalCompletionTime = last.getStartTime() + last.getDuration();

            Label completionLabel = new Label("CT = " + totalCompletionTime);
            completionLabel.setStyle("-fx-font-weight: bold;");

            VBox container = new VBox(8, ganttChart, completionLabel);
            container.setAlignment(Pos.CENTER);
            this.getChildren().setAll(titleLabel, container);
        } else {
            this.getChildren().setAll(titleLabel, ganttChart);
        }
    }
}