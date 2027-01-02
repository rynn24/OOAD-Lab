package boundary;

import control.ApplicationController;
import entity.Student;
import entity.Opportunity;
import entity.Application;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class ApplicationView extends JPanel {

    private final ApplicationController applicationController;
    private final Student student;

    private JLabel feedbackLabel;

    private List<Application> applications;

    private JTable applicationsTable;
    private DefaultTableModel tableModel;

    public ApplicationView(Student student, ApplicationController applicationController) {

        this.student = student;
        this.applicationController = applicationController;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("My Applications");

        title.setFont(UIStyle.TITLE_FONT.deriveFont(22f));

        add(title, BorderLayout.NORTH);

        // Table
        String[] columns = {
            "Application ID",
            "Opportunity",
            "Application Date",
            "Status"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        applicationsTable = new JTable(tableModel);

        applicationsTable.setRowHeight(30);

        JScrollPane scrollPane =
                new JScrollPane(applicationsTable);

        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(refreshButton);

        feedbackLabel = new JLabel(" ");
        JPanel footer = new JPanel(new BorderLayout());
        footer.add(feedbackLabel, BorderLayout.CENTER);
        footer.add(buttonPanel, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);

        // Button Actions

        refreshButton.addActionListener(e -> {
            feedbackLabel.setText(" ");
            displayApplications();
        });

        displayApplications();
    }

    // Display Applications
    public void displayApplications() {

        tableModel.setRowCount(0);

        applications =
                applicationController.checkApplicationStatus(student);

        for (Application application : applications) {

            Opportunity opportunity = application.getOpportunity();

            String position = opportunity != null
                    ? opportunity.getPosition()
                    : "Unknown";

            tableModel.addRow(new Object[] {
                application.getApplicationID(),
                position,
                application.getApplicationDate(),
                application.getStatus()
            });
        }
    }

    // Display confirmation after a successful submission in OpportunityView.
    public void displaySubmissionSuccess() {
        feedbackLabel.setText("Application submitted successfully. Awaiting approval.");
        displayApplications();
    }

    // Display Application Status
    public void displayApplicationStatus() {

        displayApplications();
    }
}