import javax.swing.*;
import java.awt.*;

public class TaskInputPanel extends JPanel {
    public TaskInputPanel(TaskManager manager, GanttChartPanel chartPanel) {
        setLayout(new FlowLayout());

        JTextField nameField = new JTextField(10);
        JTextField startField = new JTextField(5);
        JTextField endField = new JTextField(5);
        JButton addButton = new JButton("Add Task");

        add(new JLabel("Name:"));
        add(nameField);
        add(new JLabel("Start:"));
        add(startField);
        add(new JLabel("End:"));
        add(endField);
        add(addButton);

        addButton.addActionListener(e -> {
            try {
                String name = nameField.getText();
                int start = Integer.parseInt(startField.getText());
                int end = Integer.parseInt(endField.getText());

                if (start >= end) {
                    JOptionPane.showMessageDialog(this, "Start must be before end.");
                    return;
                }

                manager.addTask(new Task(name, start, end));
                chartPanel.repaint();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numbers.");
            }
        });
    }
}
