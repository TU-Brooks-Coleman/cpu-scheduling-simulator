package com.example.scheduling;
import java.util.List;

// Common interface for all scheduling algorithms.

public interface Scheduler {
    SchedulingOutput schedule(List<Process> processes);
}