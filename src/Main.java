import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            TaskManager manager = new TaskManager();
            GanttChartPanel chartPanel = new GanttChartPanel(manager);
            TaskInputPanel inputPanel = new TaskInputPanel(manager, chartPanel);

            JScrollPane scrollPane = new JScrollPane(chartPanel);

            JFrame frame = new JFrame("Project1 - Gantt Scheduler");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(900, 700);
            frame.add(inputPanel, "North");
            frame.add(scrollPane, "Center");
            frame.setVisible(true);
        });
    }
}