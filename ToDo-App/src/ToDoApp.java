import javax.swing.*;
import java.awt.*;

public class ToDoApp {

    public static void main(String[] args) {

        JFrame frame = new JFrame("To-Do App");
        frame.setSize(400, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout());

        JTextField taskField = new JTextField();

        JButton addButton = new JButton("Add Task");
        JButton deleteButton = new JButton("Delete Selected");

        DefaultListModel<String> model = new DefaultListModel<>();
        JList<String> taskList = new JList<>(model);

        JScrollPane scrollPane = new JScrollPane(taskList);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(taskField, BorderLayout.CENTER);
        topPanel.add(addButton, BorderLayout.EAST);

        JPanel bottomPanel = new JPanel();
        bottomPanel.add(deleteButton);

        addButton.addActionListener(e -> {
            String task = taskField.getText().trim();

            if (!task.isEmpty()) {
                model.addElement(task);
                taskField.setText("");
            }
        });

        deleteButton.addActionListener(e -> {
            int selectedIndex = taskList.getSelectedIndex();

            if (selectedIndex != -1) {
                model.remove(selectedIndex);
            }
        });

        frame.add(topPanel, BorderLayout.NORTH);
        frame.add(scrollPane, BorderLayout.CENTER);
        frame.add(bottomPanel, BorderLayout.SOUTH);

        frame.setVisible(true);
    }
}