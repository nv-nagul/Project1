import javax.swing.*;
import java.awt.*;

public class GanttChartPanel extends JPanel {
    private final TaskManager manager;

    public GanttChartPanel(TaskManager manager) {
        this.manager = manager;
        setPreferredSize(new Dimension(800, 600));
    }

    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        int y = 30;

        for (Task task : manager.getTasks()) {
            g.setColor(Color.CYAN);
            g.fillRect(task.start * 10, y, (task.end - task.start) * 10, 20);
            g.setColor(Color.BLACK);
            g.drawRect(task.start * 10, y, (task.end - task.start) * 10, 20);
            g.drawString(task.name, task.start * 10, y - 5);
            y += 40;
        }
    }
}