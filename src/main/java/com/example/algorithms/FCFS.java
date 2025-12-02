package com.example.algorithms;
// FCFSScheduler.java
import java.util.*;

import com.example.scheduling.ExecutionSlice;
import com.example.scheduling.Process;
import com.example.scheduling.ScheduleResult;
import com.example.scheduling.Scheduler;
import com.example.scheduling.SchedulingOutput;

// First-Come, First-Served (FCFS) Scheduling Algorithm Implementation
public class FCFS implements Scheduler {
    @Override
    public SchedulingOutput schedule(List<Process> processes) {
        List<ScheduleResult> results = new ArrayList<>();
        List<ExecutionSlice> timeline = new ArrayList<>();
        int currentTime = 0;

        // Sort by arrival time
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        for (Process p : processes) {
            if (currentTime < p.getArrivalTime()) {
                currentTime = p.getArrivalTime();
            }

            // Add execution slice for Gantt chart
            timeline.add(new ExecutionSlice(p.getId(), currentTime, p.getBurstTime()));

            currentTime += p.getBurstTime();
            int completionTime = currentTime;
            int turnaroundTime = completionTime - p.getArrivalTime();
            int waitingTime = turnaroundTime - p.getBurstTime();

            results.add(new ScheduleResult(p.getId(), completionTime, waitingTime, turnaroundTime));
        }

        return new SchedulingOutput(results, timeline);
    }
}