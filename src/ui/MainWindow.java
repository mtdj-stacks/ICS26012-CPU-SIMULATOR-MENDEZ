package ui;

import input.ProcessInput;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import javax.swing.*;
import scheduler.PriorityScheduler;

public class MainWindow extends JFrame {
    private final InputPanel inputPanel = new InputPanel();
    private final ResultsPanel resultsPanel = new ResultsPanel();
    private final GanttPanel ganttPanel = new GanttPanel();

    public MainWindow() {
        setTitle("Priority Scheduling (Non-Preemptive) Simulator");
        setSize(950, 760);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        add(buildButtonRow(), BorderLayout.NORTH);

        JPanel ganttBox = new JPanel(new BorderLayout());
        ganttBox.setBorder(BorderFactory.createTitledBorder("Gantt Chart"));
        ganttBox.add(new JScrollPane(ganttPanel), BorderLayout.CENTER);

        JPanel middle = new JPanel(new GridLayout(3, 1, 5, 5));
        middle.add(inputPanel);
        middle.add(resultsPanel);
        middle.add(ganttBox);
        add(middle, BorderLayout.CENTER);
    }

    private JPanel buildButtonRow() {
        JButton computeBtn = new JButton("Compute");
        JButton sampleBtn = new JButton("Load Sample Data");
        JButton resetBtn = new JButton("Reset");
        JButton exitBtn = new JButton("Exit");

        computeBtn.addActionListener(e -> compute());
        sampleBtn.addActionListener(e -> inputPanel.loadSample());
        resetBtn.addActionListener(e -> reset());
        exitBtn.addActionListener(e -> System.exit(0));

        JPanel row = new JPanel(new FlowLayout(FlowLayout.LEFT));
        row.add(computeBtn);
        row.add(sampleBtn);
        row.add(resetBtn);
        row.add(exitBtn);
        return row;
    }

    private void compute() {
        ProcessInput in = inputPanel.readInput();
        if (in == null) {
            return;
        }

        PriorityScheduler cpu = new PriorityScheduler(in.pid, in.arrival, in.burst, in.priority);
        cpu.run();

        resultsPanel.show(cpu);
        ganttPanel.draw(cpu.ganttLabel, cpu.ganttStart, cpu.ganttEnd);
    }

    private void reset() {
        inputPanel.reset();
        resultsPanel.clear();
        ganttPanel.clear();
    }
}
