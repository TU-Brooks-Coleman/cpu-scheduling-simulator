package com.scheduler.algorithms;
import java.util.*;

import com.scheduler.scheduling.ExecutionSlice;
import com.scheduler.scheduling.Process;
import com.scheduler.scheduling.ScheduleResult;
import com.scheduler.scheduling.Scheduler;
import com.scheduler.scheduling.SchedulingOutput;

// Shortest Remaining Time First (SRTF) Scheduling Algorithm Implementation (Preemptive)
public class SRTF implements Scheduler {
    @Override
    public SchedulingOutput schedule(List<Process> processes) {
        List<ScheduleResult> results = new ArrayList<>();
        List<ExecutionSlice> timeline = new ArrayList<>();
        List<Process> readyQueue = new ArrayList<>(processes);

        // Sort by arrival time initially
        readyQueue.sort(Comparator.comparingInt(Process::getArrivalTime));

        int currentTime = 0;
        int completed = 0;
        int n = readyQueue.size();

        // Track completion times
        Map<String, Integer> completionTimes = new HashMap<>();

        // Track the currently running process for timeline slicing
        Process current = null;
        int sliceStart = 0;

        while (completed < n) {
            // Find process with shortest remaining time among those that have arrived
            Process next = null;
            for (Process p : readyQueue) {
                if (p.getArrivalTime() <= currentTime && p.getRemainingTime() > 0) {
                    if (next == null || p.getRemainingTime() < next.getRemainingTime()) {
                        next = p;
                    }
                }
            }

            if (next == null) {
                // No process has arrived yet, advance time
                currentTime++;
                continue;
            }

            // If we switched processes, close the previous slice
            if (current != null && current != next) {
                int duration = currentTime - sliceStart;
                timeline.add(new ExecutionSlice(current.getId(), sliceStart, duration));
                sliceStart = currentTime;
            }

            // Start new slice if no process was running
            if (current == null) {
                sliceStart = currentTime;
            }

            current = next;

            // Run process for 1 unit of time
            current.setRemainingTime(current.getRemainingTime() - 1);
            currentTime++;

            // If process finished, close its slice
            if (current.getRemainingTime() == 0) {
                completed++;
                completionTimes.put(current.getId(), currentTime);

                int duration = currentTime - sliceStart;
                timeline.add(new ExecutionSlice(current.getId(), sliceStart, duration));

                current = null; // reset so next process starts a new slice
            }
        }

        // Calculate turnaround and waiting times
        for (Process p : processes) {
            int completionTime = completionTimes.get(p.getId());
            int turnaroundTime = completionTime - p.getArrivalTime();
            int waitingTime = turnaroundTime - p.getBurstTime();

            results.add(new ScheduleResult(p.getId(), completionTime, waitingTime, turnaroundTime));
        }

        // Sort results by process ID for consistency
        results.sort(Comparator.comparing(ScheduleResult::getProcessId));

        return new SchedulingOutput(results, timeline);
    }
}