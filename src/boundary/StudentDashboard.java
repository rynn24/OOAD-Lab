package boundary;

import javax.swing.*;
import java.awt.*;

public class StudentDashboard extends JFrame {

    private String studentID;
    private String studentName;

    public StudentDashboard(String studentID, String studentName) {

        this.studentID = studentID;
        this.studentName = studentName;

        setTitle("ITMS - Student Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Header
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(new Color(23, 54, 93));
        header.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel title = new JLabel("ITMS | Student Portal");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel welcome = new JLabel("Welcome, " + studentName + " (" + studentID + ")");
        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.PLAIN, 14));

        header.add(title, BorderLayout.NORTH);
        header.add(welcome, BorderLayout.SOUTH);

        // Menu
        JPanel menu = new JPanel(new GridLayout(4, 1, 10, 10));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        JButton opportunitiesButton = new JButton("Browse Opportunities");

        JButton applicationsButton = new JButton("My Applications");

        JButton reportsButton = new JButton("Weekly Reports");

        JButton logbookButton = new JButton("Upload Logbook");

        menu.add(opportunitiesButton);
        menu.add(applicationsButton);
        menu.add(reportsButton);
        menu.add(logbookButton);

        // Main Content
        JPanel content = new JPanel(new BorderLayout());

        JLabel message = new JLabel(
            "Welcome to Industrial Training Management System",
            SwingConstants.CENTER
        );

        message.setFont(new Font("Arial", Font.BOLD, 18));

        content.add(message, BorderLayout.CENTER);

        // Logout
        JButton logoutButton = new JButton("Logout");

        JPanel bottom = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        bottom.add(logoutButton);

        // Add components
        add(header, BorderLayout.NORTH);
        add(menu, BorderLayout.WEST);
        add(content, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        setVisible(true);
    }
}
