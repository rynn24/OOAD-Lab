//will do changes later

package boundary;

import control.ApplicationController;
import control.WeeklyReportController;

import entity.Student;
import entity.Opportunity;
import entity.Company;
import entity.Application;
import entity.Placement;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class StudentDashboard extends JFrame {

    // Student Information
    private String studentID;
    private String studentName;
    private Student student;
    private Placement placement;

    // Controller
    private ApplicationController applicationController;
    private WeeklyReportController weeklyReportController;

    // CardLayout
    private CardLayout cardLayout;
    private JPanel cardPanel;

    // Tables
    private JTable opportunitiesTable;
    private JTable applicationsTable;

    // Available Opportunities
    private List<Opportunity> availableOpportunities =
            new ArrayList<>();


    // =====================================
    // Original Constructor
    // =====================================

    public StudentDashboard(String studentID, String studentName) {

        this(studentID, studentName, null, null, null, null);
    }


    // =====================================
    // New Constructor
    // =====================================

    public StudentDashboard(
            String studentID,
            String studentName,
            Student student,
            ApplicationController applicationController) {

        this(studentID, studentName, student, applicationController, null, null);
    }


    public StudentDashboard(
            String studentID,
            String studentName,
            Student student,
            ApplicationController applicationController,
            WeeklyReportController weeklyReportController,
            Placement placement) {
        this.studentID = studentID;
        this.studentName = studentName;
        this.student = student;
        this.applicationController = applicationController;
        this.weeklyReportController = weeklyReportController;
        this.placement = placement;


        setTitle("ITMS - Student Dashboard");
        setSize(900, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());


        // =====================================
        // Header
        // =====================================

        JPanel header = new JPanel(new BorderLayout());

        header.setBackground(new Color(23, 54, 93));

        header.setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25)
        );

        JLabel title = new JLabel("ITMS | Student Portal");

        title.setForeground(Color.WHITE);
        title.setFont(new Font("Arial", Font.BOLD, 24));

        JLabel welcome = new JLabel(
                "Welcome, " + studentName + " (" + studentID + ")"
        );

        welcome.setForeground(Color.WHITE);
        welcome.setFont(new Font("Arial", Font.PLAIN, 14));

        header.add(title, BorderLayout.NORTH);
        header.add(welcome, BorderLayout.SOUTH);


        // =====================================
        // Menu Buttons
        // =====================================

        JPanel menu = new JPanel(new GridLayout(4, 1, 10, 10));

        menu.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        menu.setPreferredSize(new Dimension(220, 0));

        JButton opportunitiesButton =
                new JButton("Browse Opportunities");

        JButton applicationsButton =
                new JButton("My Applications");

        JButton reportsButton =
                new JButton("Weekly Reports");

        JButton logbookButton =
                new JButton("Upload Logbook");

        menu.add(opportunitiesButton);
        menu.add(applicationsButton);
        menu.add(reportsButton);
        menu.add(logbookButton);


        // =====================================
        // CardLayout
        // =====================================

        cardLayout = new CardLayout();

        cardPanel = new JPanel(cardLayout);


        // Home Page
        JPanel homePage = createPage(
                "Welcome to Industrial Training Management System"
        );


        // Opportunities Page
        JPanel opportunitiesPage = createOpportunitiesPage();


        // Applications Page
        JPanel applicationsPage = createApplicationsPage();


        // Weekly Reports Page
        JPanel reportsPage = createPage(
                "Weekly Report Management"
        );


        // Logbook Page
        JPanel logbookPage = createPage(
                "Upload Your Training Logbook"
        );


        // Add Pages
        cardPanel.add(homePage, "HOME");

        cardPanel.add(opportunitiesPage, "OPPORTUNITIES");

        cardPanel.add(applicationsPage, "APPLICATIONS");

        cardPanel.add(reportsPage, "REPORTS");

        cardPanel.add(logbookPage, "LOGBOOK");


        // =====================================
        // Button Actions
        // =====================================

        opportunitiesButton.addActionListener(e -> {

            refreshOpportunities();

            cardLayout.show(cardPanel, "OPPORTUNITIES");
        });


        applicationsButton.addActionListener(e -> {

            refreshApplications();

            cardLayout.show(cardPanel, "APPLICATIONS");
        });


        reportsButton.addActionListener(e -> {

            cardLayout.show(cardPanel, "REPORTS");
        });


        logbookButton.addActionListener(e -> {

            cardLayout.show(cardPanel, "LOGBOOK");
        });


        // =====================================
        // Logout
        // =====================================

        JButton logoutButton = new JButton("Logout");

        logoutButton.addActionListener(e -> {

            int choice = JOptionPane.showConfirmDialog(
                    this,
                    "Are you sure you want to logout?",
                    "Logout Confirmation",
                    JOptionPane.YES_NO_OPTION
            );

            if (choice == JOptionPane.YES_OPTION) {
                dispose();
            }
        });

        JPanel bottom = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        bottom.add(logoutButton);


        // =====================================
        // Add Components
        // =====================================

        add(header, BorderLayout.NORTH);
        add(menu, BorderLayout.WEST);
        add(cardPanel, BorderLayout.CENTER);
        add(bottom, BorderLayout.SOUTH);

        cardLayout.show(cardPanel, "HOME");

        setVisible(true);
    }


    // =====================================
    // Create General Page
    // =====================================

    private JPanel createPage(String message) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel label = new JLabel(
                message,
                SwingConstants.CENTER
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }


    // =====================================
    // Browse Opportunities Page
    // =====================================

    private JPanel createOpportunitiesPage() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel heading = new JLabel(
                "Available Internship Opportunities"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 20)
        );


        // Table Columns
        String[] columns = {
                "Opportunity ID",
                "Company",
                "Position",
                "Available Slots"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row, int column) {

                        return false;
                    }
                };

        opportunitiesTable = new JTable(model);

        opportunitiesTable.setRowHeight(30);

        opportunitiesTable.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollPane =
                new JScrollPane(opportunitiesTable);


        // Apply Button
        JButton applyButton = new JButton("Apply");

        applyButton.addActionListener(e -> {

            int selectedRow =
                    opportunitiesTable.getSelectedRow();

            if (selectedRow == -1) {

                JOptionPane.showMessageDialog(
                        this,
                        "Please select an opportunity first."
                );

                return;
            }

            if (student == null ||
                    applicationController == null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Student or Application Controller is not connected."
                );

                return;
            }

            int modelRow =
                    opportunitiesTable.convertRowIndexToModel(
                            selectedRow
                    );

            if (modelRow < 0 ||
                    modelRow >= availableOpportunities.size()) {

                return;
            }

            Opportunity selectedOpportunity =
                    availableOpportunities.get(modelRow);


            // Submit Application
            Application application =
                    applicationController.submitApplication(
                            student,
                            selectedOpportunity
                    );


            if (application != null) {

                JOptionPane.showMessageDialog(
                        this,
                        "Application submitted successfully!\n"
                        + "Application ID: "
                        + application.getApplicationID(),
                        "Success",
                        JOptionPane.INFORMATION_MESSAGE
                );

                refreshOpportunities();
                refreshApplications();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Application failed.\n"
                        + "You may have already applied or "
                        + "the opportunity is unavailable.",
                        "Application Failed",
                        JOptionPane.WARNING_MESSAGE
                );
            }
        });


        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(applyButton);


        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }


    // =====================================
    // Refresh Opportunities
    // =====================================

    private void refreshOpportunities() {

        if (opportunitiesTable == null) {
            return;
        }

        DefaultTableModel model =
                (DefaultTableModel) opportunitiesTable.getModel();

        model.setRowCount(0);

        availableOpportunities.clear();


        if (applicationController == null) {

            model.addRow(new Object[]{
                    "N/A",
                    "N/A",
                    "Controller Not Connected",
                    0
            });

            return;
        }


        availableOpportunities =
                applicationController.getAvailableOpportunities();


        for (Opportunity opportunity :
                availableOpportunities) {

            Company company = opportunity.getCompany();

            String companyName =
                    company == null
                    ? "Unknown"
                    : company.getCompanyName();

            model.addRow(new Object[]{

                    opportunity.getOpportunityID(),

                    companyName,

                    opportunity.getPosition(),

                    opportunity.getAvailableSlots()
            });
        }
    }


    // =====================================
    // My Applications Page
    // =====================================

    private JPanel createApplicationsPage() {

        JPanel panel = new JPanel(
                new BorderLayout(10, 10)
        );

        panel.setBorder(
                BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel heading = new JLabel(
                "My Application Records"
        );

        heading.setFont(
                new Font("Arial", Font.BOLD, 20)
        );


        // Table Columns
        String[] columns = {
                "Application ID",
                "Position",
                "Application Date",
                "Status"
        };

        DefaultTableModel model =
                new DefaultTableModel(columns, 0) {

                    @Override
                    public boolean isCellEditable(
                            int row, int column) {

                        return false;
                    }
                };

        applicationsTable = new JTable(model);

        applicationsTable.setRowHeight(30);

        JScrollPane scrollPane =
                new JScrollPane(applicationsTable);


        // Refresh Button
        JButton refreshButton = new JButton("Refresh");

        refreshButton.addActionListener(e ->
                refreshApplications()
        );


        JPanel buttonPanel = new JPanel(
                new FlowLayout(FlowLayout.RIGHT)
        );

        buttonPanel.add(refreshButton);


        panel.add(heading, BorderLayout.NORTH);
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buttonPanel, BorderLayout.SOUTH);

        return panel;
    }


    // =====================================
    // Refresh Applications
    // =====================================

    private void refreshApplications() {

        if (applicationsTable == null) {
            return;
        }

        DefaultTableModel model =
                (DefaultTableModel) applicationsTable.getModel();

        model.setRowCount(0);


        if (student == null ||
                applicationController == null) {

            return;
        }


        List<Application> studentApplications =
                applicationController.checkApplicationStatus(student);


        for (Application application :
                studentApplications) {

            Opportunity opportunity =
                    application.getOpportunity();

            String position =
                    opportunity == null
                    ? "Unknown"
                    : opportunity.getPosition();

            model.addRow(new Object[]{

                    application.getApplicationID(),

                    position,

                    application.getApplicationDate(),

                    application.getStatus()
            });
        }
    }
}
