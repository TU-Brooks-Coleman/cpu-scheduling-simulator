package com.example.scheduling;
// Scheduler.java
import java.util.List;

public interface Scheduler {
    SchedulingOutput schedule(List<Process> processes);
}