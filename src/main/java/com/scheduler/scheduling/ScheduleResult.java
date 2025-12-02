package com.scheduler.scheduling;

// Holds the scheduling results for a single process.

public class ScheduleResult {
    private String processId;
    private int completionTime;
    private int waitingTime;
    private int turnaroundTime;

    public ScheduleResult(String processId, int completionTime, int waitingTime, int turnaroundTime) {
        this.processId = processId;
        this.completionTime = completionTime;
        this.waitingTime = waitingTime;
        this.turnaroundTime = turnaroundTime;
    }

    public String getProcessId() { return processId; }
    public int getCompletionTime() { return completionTime; }
    public int getWaitingTime() { return waitingTime; }
    public int getTurnaroundTime() { return turnaroundTime; }

    @Override
    public String toString() {
        return String.format("Result[process=%s, CT=%d, WT=%d, TAT=%d]", 
                              processId, completionTime, waitingTime, turnaroundTime);
    }
}