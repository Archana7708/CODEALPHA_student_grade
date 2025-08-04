import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

public class GradeTrackerGUI extends JFrame {
    private ArrayList<Student> students = new ArrayList<>();
    private JTextArea outputArea;

    public GradeTrackerGUI() {
        setTitle("Student Grade Tracker");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Font setup
        outputArea = new JTextArea();
        outputArea.setEditable(false);
        Font font = new Font("Monospaced", Font.PLAIN, 16);
        outputArea.setFont(font);
        outputArea.setLineWrap(true);
        outputArea.setWrapStyleWord(true);
        outputArea.setMargin(new Insets(10, 10, 10, 10));
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JPanel buttonPanel = new JPanel(new GridLayout(2, 2, 10, 10));
        JButton addStudentBtn = new JButton("Add Student");
        JButton viewSummaryBtn = new JButton("View Summary");
        JButton calculateStatsBtn = new JButton("Calculate Stats");
        JButton clearDataBtn = new JButton("Clear All");

        buttonPanel.add(addStudentBtn);
        buttonPanel.add(viewSummaryBtn);
        buttonPanel.add(calculateStatsBtn);
        buttonPanel.add(clearDataBtn);
        add(buttonPanel, BorderLayout.NORTH);

        // Actions
        addStudentBtn.addActionListener(e -> addStudentDialog());
        viewSummaryBtn.addActionListener(e -> displayStudents());
        calculateStatsBtn.addActionListener(e -> calculateStats());
        clearDataBtn.addActionListener(e -> clearAll());

        setVisible(true);
    }

    // Student class
    class Student {
        String name;
        double grade;

        Student(String name, double grade) {
            this.name = name;
            this.grade = grade;
        }

        public String toString() {
            return name + " - Grade: " + grade;
        }
    }

    // Add student input dialog
    private void addStudentDialog() {
        JTextField nameField = new JTextField();
        JTextField gradeField = new JTextField();

        JPanel panel = new JPanel(new GridLayout(2, 2));
        panel.add(new JLabel("Student Name:"));
        panel.add(nameField);
        panel.add(new JLabel("Grade (0-100):"));
        panel.add(gradeField);

        int result = JOptionPane.showConfirmDialog(this, panel, "Add Student", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                String name = nameField.getText();
                double grade = Double.parseDouble(gradeField.getText());
                if (grade < 0 || grade > 100) {
                    JOptionPane.showMessageDialog(this, "Grade must be between 0 and 100.");
                    return;
                }
                students.add(new Student(name, grade));
                outputArea.setText("Student added: " + name + " - Grade: " + grade);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid grade.");
            }
        }
    }

    // Display all students
    private void displayStudents() {
        if (students.isEmpty()) {
            outputArea.setText("No student records available.");
            return;
        }
        StringBuilder sb = new StringBuilder("Student List:\n");
        for (Student s : students) {
            sb.append(s).append("\n");
        }
        outputArea.setText(sb.toString());
    }

    // Calculate average, highest, and lowest
    private void calculateStats() {
        if (students.isEmpty()) {
            outputArea.setText("No student records to calculate.");
            return;
        }
        double total = 0;
        double highest = Double.MIN_VALUE;
        double lowest = Double.MAX_VALUE;

        for (Student s : students) {
            total += s.grade;
            if (s.grade > highest) highest = s.grade;
            if (s.grade < lowest) lowest = s.grade;
        }

        double average = total / students.size();
        outputArea.setText(String.format("Statistics:\nAverage: %.2f\nHighest: %.2f\nLowest: %.2f",
                average, highest, lowest));
    }

    // Clear all data
    private void clearAll() {
        students.clear();
        outputArea.setText("All student data cleared.");
    }

    // Main method
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new GradeTrackerGUI());
    }
}
