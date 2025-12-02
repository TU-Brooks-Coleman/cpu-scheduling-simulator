package com.scheduler.algorithms;
import java.util.*;

import com.scheduler.scheduling.ExecutionSlice;
import com.scheduler.scheduling.Process;
import com.scheduler.scheduling.ScheduleResult;
import com.scheduler.scheduling.Scheduler;
import com.scheduler.scheduling.SchedulingOutput;

// Shortest Job First (SJF) Scheduling Algorithm Implementation (Non-Preemptive)
public class SJF implements Scheduler {
    @Override
    public SchedulingOutput schedule(List<Process> processes) {
        List<ScheduleResult> results = new ArrayList<>();
        List<ExecutionSlice> timeline = new ArrayList<>();
        List<Process> readyQueue = new ArrayList<>(processes);

        int currentTime = 0;

        // Sort initially by arrival time
        readyQueue.sort(Comparator.comparingInt(Process::getArrivalTime));

        while (!readyQueue.isEmpty()) {
            // Find all processes that have arrived by currentTime
            List<Process> available = new ArrayList<>();
            for (Process p : readyQueue) {
                if (p.getArrivalTime() <= currentTime) {
                    available.add(p);
                }
            }
            Process next;
            if (!available.isEmpty()) {
                // Sort available by burst time and pick shortest
                available.sort(Comparator.comparingInt(Process::getBurstTime));
                next = available.get(0);
            } else {
                // If no process has arrived, jump to the next arrival and re-evaluate
                currentTime = readyQueue.get(0).getArrivalTime();
                continue;
            }

            // Add execution slice for Gantt chart (non-preemptive: full burst)
            timeline.add(new ExecutionSlice(next.getId(), currentTime, next.getBurstTime()));

            // Run the chosen process
            currentTime += next.getBurstTime();
            int completionTime = currentTime;
            int turnaroundTime = completionTime - next.getArrivalTime();
            int waitingTime = turnaroundTime - next.getBurstTime();

            results.add(new ScheduleResult(next.getId(), completionTime, waitingTime, turnaroundTime));
            readyQueue.remove(next);
        }

        return new SchedulingOutput(results, timeline);
    }
}