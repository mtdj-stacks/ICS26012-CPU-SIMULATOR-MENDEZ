package scheduler;

import java.util.ArrayList;

public class PriorityScheduler {
    public int n;
    public String[] pid;
    public int[] arrival;
    public int[] burst;
    public int[] priority;

    public int[] completion;
    public int[] turnaround;
    public int[] waiting;
    public int[] response;

    public ArrayList<String> ganttLabel = new ArrayList<>();
    public ArrayList<Integer> ganttStart = new ArrayList<>();
    public ArrayList<Integer> ganttEnd = new ArrayList<>();

    public PriorityScheduler(String[] pid, int[] arrival, int[] burst, int[] priority) {
        this.n = pid.length;
        this.pid = pid;
        this.arrival = arrival;
        this.burst = burst;
        this.priority = priority;

        completion = new int[n];
        turnaround = new int[n];
        waiting = new int[n];
        response = new int[n];
    }

    public void run() {
        boolean[] done = new boolean[n];
        int time = 0;
        int finished = 0;

        while (finished < n) {
            int pick = pickNextProcess(done, time);

            if (pick == -1) {
                int next = nextArrivalTime(done);
                addGanttBlock("Idle", time, next);
                time = next;
                continue;
            }

            int start = time;
            time = time + burst[pick];

            completion[pick] = time;
            turnaround[pick] = completion[pick] - arrival[pick];
            waiting[pick] = turnaround[pick] - burst[pick];
            response[pick] = start - arrival[pick];

            addGanttBlock(pid[pick], start, time);

            done[pick] = true;
            finished++;
        }
    }

    private int pickNextProcess(boolean[] done, int time) {
        int pick = -1;

        for (int i = 0; i < n; i++) {
            if (done[i] || arrival[i] > time) {
                continue;
            }

            if (pick == -1) {
                pick = i;
            } else if (priority[i] < priority[pick]) {
                pick = i;
            } else if (priority[i] == priority[pick] && arrival[i] < arrival[pick]) {
                pick = i;
            }
        }

        return pick;
    }

    private int nextArrivalTime(boolean[] done) {
        int next = Integer.MAX_VALUE;
        for (int i = 0; i < n; i++) {
            if (!done[i] && arrival[i] < next) {
                next = arrival[i];
            }
        }
        return next;
    }

    private void addGanttBlock(String label, int start, int end) {
        ganttLabel.add(label);
        ganttStart.add(start);
        ganttEnd.add(end);
    }

    public double average(int[] values) {
        double sum = 0;
        for (int v : values) {
            sum = sum + v;
        }
        return sum / n;
    }

    public int totalTime() {
        return ganttEnd.get(ganttEnd.size() - 1);
    }

    public double cpuUtilization() {
        int busy = 0;
        for (int b : burst) {
            busy = busy + b;
        }
        return busy * 100.0 / totalTime();
    }

    public double throughput() {
        return (double) n / totalTime();
    }
}
