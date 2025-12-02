package com.scheduler.algorithms;
import java.util.*;

import com.scheduler.scheduling.ExecutionSlice;
import com.scheduler.scheduling.Process;
import com.scheduler.scheduling.ScheduleResult;
import com.scheduler.scheduling.Scheduler;
import com.scheduler.scheduling.SchedulingOutput;

// Round Robin Scheduling Algorithm Implementation
public class RoundRobin implements Scheduler {
    private int quantum;

    public RoundRobin(int quantum) {
        this.quantum = quantum;
    }

    @Override
    public SchedulingOutput schedule(List<Process> processes) {
        List<ScheduleResult> results = new ArrayList<>();
        List<ExecutionSlice> timeline = new ArrayList<>();
        Queue<Process> queue = new LinkedList<>();
        Map<String, Integer> completionTimes = new HashMap<>();

        // Sort by arrival time
        processes.sort(Comparator.comparingInt(Process::getArrivalTime));

        int currentTime = 0;
        int completed = 0;
        int n = processes.size();

        // Track processes that have arrived
        int index = 0;

        while (completed < n) {
            // Add newly arrived processes to the queue
            while (index < n && processes.get(index).getArrivalTime() <= currentTime) {
                queue.add(processes.get(index));
                index++;
            }

            if (queue.isEmpty()) {
                // If no process is ready, jump to next arrival
                currentTime = processes.get(index).getArrivalTime();
                continue;
            }

            Process current = queue.poll();

            // Run for quantum or remaining time, whichever is smaller
            int runTime = Math.min(quantum, current.getRemainingTime());

            // Add execution slice for Gantt chart
            timeline.add(new ExecutionSlice(current.getId(), currentTime, runTime));

            current.setRemainingTime(current.getRemainingTime() - runTime);
            currentTime += runTime;

            // Add newly arrived processes during this run
            while (index < n && processes.get(index).getArrivalTime() <= currentTime) {
                queue.add(processes.get(index));
                index++;
            }

            if (current.getRemainingTime() > 0) {
                // Not finished, requeue
                queue.add(current);
            } else {
                // Finished
                completed++;
                completionTimes.put(current.getId(), currentTime);
            }
        }

        // Calculate turnaround and waiting times
        for (Process p : processes) {
            int completionTime = completionTimes.get(p.getId());
            int turnaroundTime = completionTime - p.getArrivalTime();
            int waitingTime = turnaroundTime - p.getBurstTime();

            results.add(new ScheduleResult(p.getId(), completionTime, waitingTime, turnaroundTime));
        }

        return new SchedulingOutput(results, timeline);
    }
}