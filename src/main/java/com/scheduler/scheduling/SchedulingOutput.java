package com.scheduler.scheduling;
import java.util.List;
import java.util.ArrayList;
import java.util.Comparator;

// Wrapping class to hold scheduling results and timeline (for Gantt chart).

public class SchedulingOutput {
    private final List<ScheduleResult> results;
    private final List<ExecutionSlice> timeline;

    public SchedulingOutput(List<ScheduleResult> results, List<ExecutionSlice> timeline) {
        // make a defensive copy and sort by completion time so UI shows completed order
        List<ScheduleResult> copy = new ArrayList<>(results);
        copy.sort(Comparator.comparingInt(ScheduleResult::getCompletionTime));
        this.results = List.copyOf(copy);
        this.timeline = List.copyOf(timeline);
    }

    public List<ScheduleResult> getResults() { return results; }
    public List<ExecutionSlice> getTimeline() { return timeline; }
}