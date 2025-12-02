package com.scheduler.scheduling;

// Holds the data for a single process.

public class Process {
    private String id;
    private int arrivalTime;
    private int burstTime;
    private int priority;
    private int remainingTime;

    public Process(String id, int arrivalTime, int burstTime, int priority) {
        this.id = id;
        this.arrivalTime = arrivalTime;
        this.burstTime = burstTime;
        this.priority = priority;
        this.remainingTime = burstTime;
    }

    // Getters and setters
    public String getId() { return id; }
    public int getArrivalTime() { return arrivalTime; }
    public int getBurstTime() { return burstTime; }
    public int getPriority() { return priority; }
    public int getRemainingTime() { return remainingTime; }
    public void setRemainingTime(int remainingTime) { this.remainingTime = remainingTime; }

    public void resetRemainingTime() {
    this.remainingTime = this.burstTime;
    }
    
    @Override
    public String toString() {
        return String.format("Process[id=%s, arrival=%d, burst=%d, priority=%d]", 
                              id, arrivalTime, burstTime, priority);
    }
}