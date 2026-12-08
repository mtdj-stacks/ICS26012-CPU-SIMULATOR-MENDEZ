package ui;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import scheduler.PriorityScheduler;

public class ResultsPanel extends JPanel {
    private final DefaultTableModel model;
    private final JTextArea summary;

    public ResultsPanel() {
        setLayout(new BorderLayout(5, 5));

        String[] columns = {"PID", "Arrival", "Burst", "Priority",
                            "Completion", "Turnaround", "Waiting", "Response"};
        model = new DefaultTableModel(columns, 0) {
            @Override
            public boolean isCellEditable(int row, int col) {
                return false;
            }
        };
        JPanel tableBox = new JPanel(new BorderLayout());
        tableBox.setBorder(BorderFactory.createTitledBorder("Results"));
        tableBox.add(new JScrollPane(new JTable(model)), BorderLayout.CENTER);
        add(tableBox, BorderLayout.CENTER);

        summary = new JTextArea(4, 40);
        summary.setEditable(false);
        summary.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        JPanel summaryBox = new JPanel(new BorderLayout());
        summaryBox.setBorder(BorderFactory.createTitledBorder("Summary"));
        summaryBox.add(summary, BorderLayout.CENTER);
        add(summaryBox, BorderLayout.SOUTH);
    }

    public void show(PriorityScheduler cpu) {
        model.setRowCount(0);
        for (int i = 0; i < cpu.n; i++) {
            model.addRow(new Object[] {
                cpu.pid[i], cpu.arrival[i], cpu.burst[i], cpu.priority[i],
                cpu.completion[i], cpu.turnaround[i], cpu.waiting[i], cpu.response[i]
            });
        }

        String text = "";
        text += String.format("Avg. Completion Time : %.2f ms%n", cpu.average(cpu.completion));
        text += String.format("Avg. Turnaround Time : %.2f ms      CPU Utilization : %.2f %%%n",
                              cpu.average(cpu.turnaround), cpu.cpuUtilization());
        text += String.format("Avg. Waiting Time    : %.2f ms      Throughput      : %.4f processes/ms%n",
                              cpu.average(cpu.waiting), cpu.throughput());
        text += String.format("Avg. Response Time   : %.2f ms", cpu.average(cpu.response));
        summary.setText(text);
    }

    public void clear() {
        model.setRowCount(0);
        summary.setText("");
    }
}
