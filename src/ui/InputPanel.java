package ui;

import input.InputValidator;
import input.ProcessInput;
import input.SampleData;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class InputPanel extends JPanel {
    public static final int MAX_PROCESSES = 20;
    public static final int DEFAULT_PROCESSES = 3;

    private static final int COL_PID = 0;
    private static final int COL_ARRIVAL = 1;
    private static final int COL_BURST = 2;
    private static final int COL_PRIORITY = 3;

    private final JSpinner processCount;
    private final DefaultTableModel model;
    private final JTable table;

    public InputPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Input (lower number = higher priority)"));

        JPanel countRow = new JPanel(new FlowLayout(FlowLayout.LEFT));
        countRow.add(new JLabel("Number of processes (1-" + MAX_PROCESSES + "):"));
        processCount = new JSpinner(new SpinnerNumberModel(DEFAULT_PROCESSES, 1, MAX_PROCESSES, 1));
        countRow.add(processCount);
        add(countRow, BorderLayout.NORTH);

        String[] columns = {"PID", "Arrival Time", "Burst Time", "Priority"};
        model = new DefaultTableModel(columns, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        processCount.addChangeListener(e -> setRows((Integer) processCount.getValue()));
        setRows(DEFAULT_PROCESSES);
    }

    private void setRows(int count) {
        int oldCount = model.getRowCount();
        model.setRowCount(count);
        for (int i = oldCount; i < count; i++) {
            model.setValueAt("P" + (i + 1), i, COL_PID);
        }
    }

    public ProcessInput readInput() {
        stopEditing();

        int n = model.getRowCount();
        ProcessInput in = new ProcessInput(n);

        for (int row = 0; row < n; row++) {
            in.pid[row] = cellText(row, COL_PID);
            if (failed(InputValidator.checkPid(in.pid, row))) return null;

            String arrival = cellText(row, COL_ARRIVAL);
            if (failed(InputValidator.checkNumber(arrival, "Arrival time", row, InputValidator.MIN_ARRIVAL))) return null;
            in.arrival[row] = Integer.parseInt(arrival);

            String burst = cellText(row, COL_BURST);
            if (failed(InputValidator.checkNumber(burst, "Burst time", row, InputValidator.MIN_BURST))) return null;
            in.burst[row] = Integer.parseInt(burst);

            String priority = cellText(row, COL_PRIORITY);
            if (failed(InputValidator.checkNumber(priority, "Priority", row, InputValidator.MIN_PRIORITY))) return null;
            in.priority[row] = Integer.parseInt(priority);
        }

        return in;
    }

    public void loadSample() {
        stopEditing();
        int[][] sample = SampleData.PROCESSES;

        processCount.setValue(sample.length);
        setRows(sample.length);

        for (int i = 0; i < sample.length; i++) {
            model.setValueAt("P" + (i + 1), i, COL_PID);
            model.setValueAt("" + sample[i][0], i, COL_ARRIVAL);
            model.setValueAt("" + sample[i][1], i, COL_BURST);
            model.setValueAt("" + sample[i][2], i, COL_PRIORITY);
        }
    }

    public void reset() {
        if (table.isEditing()) {
            table.getCellEditor().cancelCellEditing();
        }
        model.setRowCount(0);
        processCount.setValue(DEFAULT_PROCESSES);
        setRows(DEFAULT_PROCESSES);
    }

    private void stopEditing() {
        if (table.isEditing()) {
            table.getCellEditor().stopCellEditing();
        }
    }

    private String cellText(int row, int col) {
        Object cell = model.getValueAt(row, col);
        return (cell == null) ? "" : cell.toString().trim();
    }

    private boolean failed(String error) {
        if (error == null) {
            return false;
        }
        JOptionPane.showMessageDialog(this, error, "Invalid input", JOptionPane.ERROR_MESSAGE);
        return true;
    }
}
