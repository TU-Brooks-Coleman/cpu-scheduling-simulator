package com.scheduler.scheduling;

// Holds a single execution slice for the Gantt chart.

public class ExecutionSlice {
    private final String processId;
    private final int startTime;
    private final int duration;

    public ExecutionSlice(String processId, int startTime, int duration) {
        this.processId = processId;
        this.startTime = startTime;
        this.duration = duration;
    }

    public String getProcessId() { return processId; }
    public int getStartTime() { return startTime; }
    public int getDuration() { return duration; }
}