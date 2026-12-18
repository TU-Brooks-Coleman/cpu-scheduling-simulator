# CPU Scheduling Simulator

A JavaFX desktop app for comparing five CPU scheduling algorithms on the same workload. The Gantt chart shows when each process runs, and the results table shows how long each process waits and when it finishes.

**Java 21 · JavaFX · Maven**  
Independent project by Brooks Coleman · Operating Systems, Towson University

## What changes when a short job arrives?

Select **Preset 3**. Process P1 starts at time 0 and needs 10 units of CPU time. P2 arrives at time 3 and needs only 2. Run the simulation with each policy to see how it handles the new arrival.

| Scheduling policy | P1 finishes | P2 finishes | Average wait |
| --- | ---: | ---: | ---: |
| First Come, First Served (FCFS) | 10 | 12 | 3.5 |
| Shortest Job First (SJF) | 10 | 12 | 3.5 |
| Shortest Remaining Time First (SRTF) | 12 | 5 | 1.0 |
| Preemptive Priority | 12 | 5 | 1.0 |
| Round Robin (quantum of 2) | 12 | 6 | 1.5 |

**SJF and SRTF make different decisions at time 3.** SJF lets P1 finish, so P2 waits 7 units. SRTF pauses P1 because P2 needs less time than P1 has left. P2 starts immediately, and P1 finishes 2 units later than it would under SJF. Both schedules finish all work at time 12.

## Run locally

1. Open [pom.xml](pom.xml) as a Maven project in a Java IDE, select JDK 21, and load the Maven dependencies.
2. Run the `main` method in [App.java](src/main/java/com/scheduler/ui/App.java).
3. Choose one of three presets or enter a process ID, arrival time, burst time, and priority for each process. Lower numbers indicate higher priority.
4. Select an algorithm and click **Run Simulation**. For Round Robin, enter a positive time quantum.

## How it works

Each [scheduling algorithm](src/main/java/com/scheduler/algorithms) implements the same [Scheduler interface](src/main/java/com/scheduler/scheduling/Scheduler.java). The JavaFX interface can switch policies without changing how it collects processes or displays results.

[SchedulingOutput](src/main/java/com/scheduler/scheduling/SchedulingOutput.java) carries two views of each run. The chart draws one block per execution interval, so a process that pauses and resumes appears more than once. The table keeps one row per process, ordered by completion time.

- **Turnaround time** = completion time − arrival time
- **Waiting time** = turnaround time − CPU burst time
