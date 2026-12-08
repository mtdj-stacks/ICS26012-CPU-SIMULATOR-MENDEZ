# Priority Scheduling (Non-Preemptive) Simulator

ICS26012 – Operating Systems
Final Period Project
Mendez, John Daniel T. – Priority, Non-Preemptive (CPU Scheduling)

Repository: https://github.com/mtdj-stacks/ICS26012-CPU-SIMULATOR-MENDEZ

---

## Specifications

- Java 8 or newer
- Java SE and Swing only (no external libraries)
- No database or internet connection required
- Works on Windows, macOS, and Linux
- Screen resolution of 1280 × 768 or larger

**What it does**

- Up to 20 processes
- Inputs: PID, arrival time, burst time, and priority (whole numbers)
- Outputs: Gantt chart (including idle time), completion, turnaround, waiting, and response time of each process, their averages, CPU utilization, and throughput
- Lower priority number = higher priority. Ties go to the earlier arrival, then the lower PID.
- Non-preemptive: a running process is never interrupted.

---

## How to Run

Double-click **PrioritySimulator.jar**. The simulator window opens.

If double-clicking does not work, open Command Prompt or Terminal in this folder and type:

```
java -jar PrioritySimulator.jar
```

If you get "java is not recognized", install Java from **https://adoptium.net/**, then close and reopen Command Prompt or Terminal.

---

## How to Use

1. Set the number of processes (1–20), then type the arrival time, burst time, and priority for each row. Or click **Load Sample Data** to load the hand-solved worked example from the documentation (8 processes).
2. Click **Compute** to see the results table, summary, and Gantt chart.
3. Click **Reset** to start over, or **Exit** to close.

If an input is wrong, a message tells you which row and what to fix.

---

## Project Structure

The code is split into folders by job, so each file does one thing.

```
PrioritySimulator/
├── PrioritySimulator.jar        <- the program (double-click to run)
├── README.md
└── src/
    ├── app/
    │   └── Main.java            <- starting point; opens the window
    ├── scheduler/
    │   └── PriorityScheduler.java  <- THE ALGORITHM and all computations (no GUI code)
    ├── input/
    │   ├── ProcessInput.java    <- holds the values the user typed
    │   ├── InputValidator.java  <- the input rules and error messages
    │   └── SampleData.java      <- the sample processes
    └── ui/
        ├── MainWindow.java      <- the window and its buttons
        ├── InputPanel.java      <- process count + input table
        ├── ResultsPanel.java    <- results table + summary
        └── GanttPanel.java      <- draws the Gantt chart
```

**What happens when you click Compute**

1. `ui/InputPanel` reads the table and checks each value with `input/InputValidator`.
2. `scheduler/PriorityScheduler` runs the algorithm.
3. `ui/ResultsPanel` and `ui/GanttPanel` show the answers.

**Where to start reading:** `scheduler/PriorityScheduler.java`. Its `run()` method follows the same steps as the pseudocode in the documentation.

---

## Rebuilding the JAR after changing the code

Open Command Prompt or Terminal in this folder (you need the JDK, not just the JRE) and type:

```
javac --release 8 -d bin src/app/*.java src/scheduler/*.java src/input/*.java src/ui/*.java
jar cfe PrioritySimulator.jar app.Main -C bin .
```

The first command compiles everything in `src` into a `bin` folder. The second one packs it into a new `PrioritySimulator.jar`.
