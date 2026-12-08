package ui;

import java.awt.*;
import java.util.ArrayList;
import javax.swing.JPanel;

public class GanttPanel extends JPanel {
    private static final int UNIT = 30;
    private static final int LEFT = 20;
    private static final int TOP = 15;
    private static final int BOX_HEIGHT = 40;
    private static final Color PROCESS_COLOR = new Color(173, 216, 230);
    private static final Color IDLE_COLOR = Color.LIGHT_GRAY;

    private ArrayList<String> labels = null;
    private ArrayList<Integer> starts = null;
    private ArrayList<Integer> ends = null;

    public GanttPanel() {
        setBackground(Color.WHITE);
        setPreferredSize(new Dimension(600, 90));
    }

    public void draw(ArrayList<String> labels, ArrayList<Integer> starts, ArrayList<Integer> ends) {
        this.labels = labels;
        this.starts = starts;
        this.ends = ends;

        int lastTime = ends.get(ends.size() - 1);
        setPreferredSize(new Dimension(LEFT * 2 + lastTime * UNIT, 90));
        revalidate();
        repaint();
    }

    public void clear() {
        labels = null;
        starts = null;
        ends = null;
        setPreferredSize(new Dimension(600, 90));
        revalidate();
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        if (labels == null || labels.isEmpty()) {
            return;
        }

        FontMetrics fm = g.getFontMetrics();

        for (int i = 0; i < labels.size(); i++) {
            String label = labels.get(i);
            int start = starts.get(i);
            int end = ends.get(i);

            int x = LEFT + start * UNIT;
            int width = (end - start) * UNIT;

            g.setColor(label.equals("Idle") ? IDLE_COLOR : PROCESS_COLOR);
            g.fillRect(x, TOP, width, BOX_HEIGHT);
            g.setColor(Color.BLACK);
            g.drawRect(x, TOP, width, BOX_HEIGHT);

            g.drawString(label, x + (width - fm.stringWidth(label)) / 2, TOP + 25);

            drawTime(g, fm, start, x);
        }

        int lastTime = ends.get(ends.size() - 1);
        drawTime(g, fm, lastTime, LEFT + lastTime * UNIT);
    }

    private void drawTime(Graphics g, FontMetrics fm, int time, int x) {
        String text = "" + time;
        g.drawString(text, x - fm.stringWidth(text) / 2, TOP + BOX_HEIGHT + 15);
    }
}
