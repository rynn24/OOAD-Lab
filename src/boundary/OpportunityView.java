package boundary;

import control.ApplicationController;
import entity.Student;
import entity.Opportunity;
import entity.Company;
import entity.Application;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;
import java.util.function.Consumer;

public class OpportunityView extends JPanel {

    private final ApplicationController applicationController;
    private final Student student;

    private List<Opportunity> opportunities;

    private JTable opportunitiesTable;
    private DefaultTableModel tableModel;

    // Called only after the controller successfully submits the application.
    private final Consumer<Opportunity> selectionListener;
    private JButton selectButton;
    private JLabel feedbackLabel;

    public OpportunityView(Student student, ApplicationController applicationController, Consumer<Opportunity> selectionListener) {

        this.student = student;
        this.applicationController = applicationController;
        this.selectionListener = selectionListener;

        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Title
        JLabel title = new JLabel("Available Internship Opportunities");
        title.setFont(UIStyle.TITLE_FONT.deriveFont(22f));

        add(title, BorderLayout.NORTH);

        // Table
        String[] columns = {
            "Opportunity ID",
            "Company",
            "Position",
            "Available Slots"
        };

        tableModel = new DefaultTableModel(columns, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        opportunitiesTable = new JTable(tableModel);

        opportunitiesTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        opportunitiesTable.setRowHeight(30);

        JScrollPane scrollPane =
                new JScrollPane(opportunitiesTable);

        add(scrollPane, BorderLayout.CENTER);

        // Buttons
        selectButton = new JButton("Select Opportunity");
        selectButton.setEnabled(false);
        JButton refreshButton = new JButton("Refresh");

        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(refreshButton);
        buttonPanel.add(selectButton);

        feedbackLabel = new JLabel("Select a position to apply.");
        JPanel footer = new JPanel(new BorderLayout());
        footer.add(feedbackLabel, BorderLayout.CENTER);
        footer.add(buttonPanel, BorderLayout.EAST);
        add(footer, BorderLayout.SOUTH);

        // Button Actions
        opportunitiesTable.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                boolean selected = opportunitiesTable.getSelectedRow() >= 0;
                selectButton.setText(selected ? "Submit Application" : "Select Opportunity");
                selectButton.setEnabled(selected);
            }
        });
        selectButton.addActionListener(e -> selectOpportunity());

        refreshButton.addActionListener(e -> refreshOpportunities());

        // Initial Display
        displayOpportunities();
    }

    // Display Opportunities
    public void displayOpportunities() {

        opportunitiesTable.clearSelection();
        tableModel.setRowCount(0);

        opportunities = applicationController.getAvailableOpportunities();

        for (Opportunity opportunity : opportunities) {

            Company company = opportunity.getCompany();

            String companyName = company != null
                    ? company.getCompanyName()
                    : "Unknown";

            tableModel.addRow(new Object[] {
                opportunity.getOpportunityID(),
                companyName,
                opportunity.getPosition(),
                opportunity.getAvailableSlots()
            });
        }
    }

    // Submit the selected opportunity through the controller
    public void selectOpportunity() {

        int selectedRow = opportunitiesTable.getSelectedRow();

        if (selectedRow == -1) {
            feedbackLabel.setText("Please select an opportunity first.");
            return;
        }

        Opportunity selectedOpportunity =
                opportunities.get(opportunitiesTable.convertRowIndexToModel(selectedRow));

        Application application =
                applicationController.submitApplication(student, selectedOpportunity);

        if (application == null) {
            feedbackLabel.setText("Submission failed: unavailable or already applied.");
            displayOpportunities();
            return;
        }

        feedbackLabel.setText("Submitted: " + application.getApplicationID());
        displayOpportunities();

        if (selectionListener != null) {
            selectionListener.accept(selectedOpportunity);
        }
    }

    // Refresh Opportunities
    public void refreshOpportunities() {

        displayOpportunities();

        feedbackLabel.setText("Opportunity list refreshed.");
    }
}
