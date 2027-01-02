package boundary;

import control.WeeklyReportController;

import entity.Student;
import entity.Placement;
import entity.WeeklyReport;
import entity.ReportStatus;
import entity.Opportunity;
import entity.Company;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class WeeklyReportView extends JPanel {

    private final Student student;
    private final Placement placement;
    private final WeeklyReportController weeklyReportController;

    private JTable reportsTable;
    private DefaultTableModel tableModel;

    private JTextField weekField;
    private JTextArea activityArea;
    private JLabel companyLabel;
    private JLabel positionLabel;

    public WeeklyReportView(Student student, Placement placement, WeeklyReportController weeklyReportController) {

        this.student = student;
        this.placement = placement;
        this.weeklyReportController = weeklyReportController;

        setLayout(new BorderLayout(10, 10));

        setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        // Title
        JLabel title = new JLabel("Weekly Report Management");

        title.setFont(UIStyle.TITLE_FONT.deriveFont(22f));

        companyLabel = new JLabel("Company: Not available");
        positionLabel = new JLabel("Position: Not available");

        JPanel heading = new JPanel(new GridLayout(3, 1, 0, 4));
        heading.add(title);
        heading.add(companyLabel);
        heading.add(positionLabel);
        add(heading, BorderLayout.NORTH);

        // Report Table
        String[] columns = {
            "Report ID",
            "Week",
            "Submission Date",
            "Status",
            "Feedback"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        reportsTable = new JTable(tableModel);

        reportsTable.setRowHeight(30);

        JScrollPane scrollPane = new JScrollPane(reportsTable);

        // Submission Form
        JPanel formPanel = new JPanel(new BorderLayout(8, 8));

        JPanel inputPanel = new JPanel(new GridLayout(1, 2, 10, 10));

        weekField = new JTextField();

        inputPanel.add(new JLabel("Week Number:"));
        inputPanel.add(weekField);

        activityArea = new JTextArea(4, 30);

        activityArea.setLineWrap(true);
        activityArea.setWrapStyleWord(true);

        JScrollPane activityScroll = new JScrollPane(activityArea);

        JButton submitButton = new JButton("Submit Report");
        JButton refreshButton = new JButton("Refresh Reports");
        JButton resubmitButton = new JButton("Resubmit Selected Report");

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));

        buttonPanel.add(refreshButton);
        buttonPanel.add(submitButton);
        buttonPanel.add(resubmitButton);

        formPanel.add(inputPanel, BorderLayout.NORTH);
        formPanel.add(activityScroll, BorderLayout.CENTER);
        formPanel.add(buttonPanel, BorderLayout.SOUTH);

        JSplitPane splitPane = new JSplitPane(
                JSplitPane.VERTICAL_SPLIT,
                scrollPane,
                formPanel
        );

        splitPane.setResizeWeight(0.55);

        add(splitPane, BorderLayout.CENTER);

        // Button Actions
        submitButton.addActionListener(e -> submitReport());

        refreshButton.addActionListener(e -> displayReports());

        resubmitButton.addActionListener(e -> resubmitReport());

        displayReports();
    }

    // Update company and position from the Opportunity of the approved Application.
    public void displayPlacementDetails(Opportunity opportunity) {
        Company company = opportunity != null ? opportunity.getCompany() : null;
        companyLabel.setText("Company: " + (company != null ? company.getCompanyName() : "Not available"));
        positionLabel.setText("Position: " + (opportunity != null ? opportunity.getPosition() : "Not available"));
    }

    private boolean isApprovedPlacement() {
        return placement != null && student != null
                && student.getStudentID().equals(placement.getStudentID())
                && weeklyReportController.validatePlacement(placement);
    }

    private boolean belongsToPlacement(WeeklyReport report) {
        return placement != null && report.getPlacement() != null
                && placement.getPlacementID().equals(report.getPlacement().getPlacementID());
    }

    // Submit Weekly Report
    public void submitReport() {

        if (!isApprovedPlacement()) {

            JOptionPane.showMessageDialog(
                    this, "No approved placement found."
            );

            return;
        }

        int weekNumber;

        try {

            weekNumber = Integer.parseInt(weekField.getText().trim());

            if (weekNumber < 1) {
                throw new NumberFormatException();
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this, "Please enter a valid week number."
            );

            return;
        }

        String activitySummary = activityArea.getText().trim();

        if (activitySummary.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter your activity summary."
            );

            return;
        }

        WeeklyReport report = new WeeklyReport(
                "WR-" + UUID.randomUUID().toString().substring(0, 8),
                weekNumber,
                activitySummary,
                LocalDate.now(),
                placement
        );

        boolean success = weeklyReportController.submitReport(placement, report);

        if (success) {

            JOptionPane.showMessageDialog(
                    this,
                    "Weekly report submitted successfully."
            );

            weekField.setText("");
            activityArea.setText("");

            displayReports();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Submission failed. This week may already have a report."
            );
        }
    }

    // Display Student Reports
    public void displayReports() {

        tableModel.setRowCount(0);

        List<WeeklyReport> reports = weeklyReportController.getStudentReports(student);

        for (WeeklyReport report : reports) {

            tableModel.addRow(new Object[] {
                report.getReportID(),
                report.getWeekNumber(),
                report.getSubmissionDate(),
                report.getReviewStatus(),
                report.getFeedback()
            });
        }
    }

    // Resubmit Report
    public void resubmitReport() {

        int selectedRow = reportsTable.getSelectedRow();

        if (selectedRow == -1) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please select a report first."
            );

            return;
        }

        WeeklyReport selectedReport = getSelectedReport(selectedRow);

        if (selectedReport == null ||
                selectedReport.getReviewStatus() != ReportStatus.REVISION_REQUIRED) {

            JOptionPane.showMessageDialog(
                    this,
                    "Only reports requiring revision can be resubmitted."
            );

            return;
        }

        String revisedSummary = activityArea.getText().trim();

        if (revisedSummary.isEmpty()) {

            JOptionPane.showMessageDialog(
                    this,
                    "Please enter the revised activity summary."
            );

            return;
        }

        WeeklyReport revision = new WeeklyReport(
                selectedReport.getReportID(), selectedReport.getWeekNumber(),
                revisedSummary, LocalDate.now(), placement);
        if (!weeklyReportController.submitReport(placement, revision)) {
            JOptionPane.showMessageDialog(this, "Resubmission failed.");
            return;
        }

        JOptionPane.showMessageDialog(
                this,
                "Report resubmitted successfully."
        );

        weekField.setText("");
        activityArea.setText("");

        displayReports();
    }

    private WeeklyReport getSelectedReport(int selectedRow) {

        String reportID = tableModel.getValueAt(reportsTable.convertRowIndexToModel(selectedRow), 0).toString();

        for (WeeklyReport report : weeklyReportController.getStudentReports(student)) {

            if (belongsToPlacement(report) && report.getReportID().equals(reportID)) {
                return report;
            }
        }

        return null;
    }
}
