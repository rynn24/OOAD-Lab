//will do changes later

package boundary;

import control.ApplicationController;
import control.WeeklyReportController;
import control.LogbookController;

import entity.Student;
import entity.Placement;
import entity.Opportunity;
import entity.Application;
import entity.ApplicationStatus;

import javax.swing.*;
import java.awt.*;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public class StudentDashboard extends JFrame {

    // Student Information
    private String studentID;
    private String studentName;
    private Student student;
    // Shared list owned by the application; do not copy it.
    private final List<Placement> placements;
    private Placement reportPlacement;
    private Placement logbookPlacement;
    private JPanel reportsCard;
    private JPanel logbookCard;

    // Controllers
    private ApplicationController applicationController;
    private WeeklyReportController weeklyReportController;
    private LogbookController logbookController;

    // CardLayout
    private CardLayout cardLayout;
    private JPanel cardPanel;

    // Boundary Views
    private OpportunityView opportunityView;
    private ApplicationView applicationView;
    private WeeklyReportView weeklyReportView;
    private LogbookView logbookView;


    // =====================================
    // Original Constructor
    // =====================================

    public StudentDashboard(String studentID, String studentName) {

        this(studentID, studentName, null, null, null, null);
    }


    // =====================================
    // Application Constructor
    // =====================================

    public StudentDashboard(
            String studentID,
            String studentName,
            Student student,
            ApplicationController applicationController) {

        this(studentID, studentName, student,
                applicationController, null, null);
    }


    // =====================================
    // Existing Six-Parameter Constructor
    // =====================================

    public StudentDashboard(
            String studentID,
            String studentName,
            Student student,
            ApplicationController applicationController,
            WeeklyReportController weeklyReportController,
            Placement placement) {

        this(studentID, studentName, student,
                applicationController,
                weeklyReportController,
                placement,
                null);
    }


    // =====================================
    // Full Integration Constructor
    // =====================================

    public StudentDashboard(
            String studentID,
            String studentName,
            Student student,
            ApplicationController applicationController,
            WeeklyReportController weeklyReportController,
            Placement placement,
            LogbookController logbookController) {

        this(studentID, studentName, student, applicationController,
                weeklyReportController, placement, logbookController, null);
    }

    // Shared-list constructor: reads the latest placements on every page opening.
    // The existing single-placement argument remains the fallback for older callers.
    public StudentDashboard(
            String studentID,
            String studentName,
            Student student,
            ApplicationController applicationController,
            WeeklyReportController weeklyReportController,
            Placement placement,
            LogbookController logbookController,
            List<Placement> placements) {

        this.studentID = studentID;
        this.studentName = studentName;
        this.student = student;

        this.applicationController = applicationController;
        this.weeklyReportController = weeklyReportController;
        this.placements = placements != null ? placements
                : placement == null ? Collections.emptyList()
                : Collections.singletonList(placement);
        this.logbookController = logbookController;


        // =====================================
        // Frame Setup
        // =====================================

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
        title.setFont(UIStyle.TITLE_FONT.deriveFont(24f));

        JLabel welcome = new JLabel(
                "Welcome, " + studentName + " (" + studentID + ")"
        );

        JLabel programme = new JLabel(
                "Programme: " + (student != null ? student.getProgramme() : "Not available")
        );

        welcome.setForeground(Color.WHITE);
        welcome.setFont(UIStyle.SUBTITLE_FONT.deriveFont(Font.PLAIN, 14f));
        programme.setForeground(Color.WHITE);
        programme.setFont(UIStyle.SUBTITLE_FONT.deriveFont(Font.PLAIN, 13f));

        JPanel studentInfo = new JPanel(new GridLayout(2, 1, 0, 3));
        studentInfo.setOpaque(false);
        studentInfo.add(welcome);
        studentInfo.add(programme);

        header.add(title, BorderLayout.NORTH);
        header.add(studentInfo, BorderLayout.SOUTH);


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
        // CardLayout Setup
        // =====================================

        cardLayout = new CardLayout();

        cardPanel = new JPanel(cardLayout);


        // Home Page
        JPanel homePage = createPage(
                "Welcome to Industrial Training Management System"
        );


        // =====================================
        // Create Four Boundary Views
        // =====================================

        // 1. Application View
        if (student != null && applicationController != null) {

            applicationView = new ApplicationView(
                    student,
                    applicationController
            );

        } else {

            applicationView = null;
        }


        // 2. Opportunity View
        if (student != null && applicationController != null) {

            opportunityView = new OpportunityView(
                    student,
                    applicationController,
                    opportunity -> {
                        applicationView.displaySubmissionSuccess();
                        cardLayout.show(cardPanel, "APPLICATIONS");
                    }
            );

        } else {

            opportunityView = null;
        }


        // 3 and 4. Create placement-dependent pages when opened.
        reportsCard = new JPanel(new BorderLayout());
        logbookCard = new JPanel(new BorderLayout());
        reportsCard.add(createPage("Open Weekly Reports to check your placement."));
        logbookCard.add(createPage("Open Upload Logbook to check your placement."));


        // =====================================
        // Add Views to CardLayout
        // =====================================

        cardPanel.add(homePage, "HOME");

        cardPanel.add(
                opportunityView != null
                        ? opportunityView
                        : createPage("Opportunity Controller Not Connected"),
                "OPPORTUNITIES"
        );

        cardPanel.add(
                applicationView != null
                        ? applicationView
                        : createPage("Application Controller Not Connected"),
                "APPLICATIONS"
        );

        cardPanel.add(reportsCard, "REPORTS");
        cardPanel.add(logbookCard, "LOGBOOK");


        // =====================================
        // Navigation Actions
        // =====================================

        opportunitiesButton.addActionListener(e -> {

            if (opportunityView != null) {
                opportunityView.displayOpportunities();
            }

            cardLayout.show(cardPanel, "OPPORTUNITIES");
        });


        applicationsButton.addActionListener(e -> {

            if (applicationView != null) {
                applicationView.displayApplications();
            }

            cardLayout.show(cardPanel, "APPLICATIONS");
        });


        reportsButton.addActionListener(e -> showWeeklyReports());

        logbookButton.addActionListener(e -> showLogbook());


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


    // Find a placement belonging to this student and backed by its approved application.
    private static Placement findApprovedPlacement(Student student,
            List<Placement> placements, List<Application> applications) {
        if (student == null) {
            return null;
        }
        for (Placement candidate : placements) {
            if (candidate != null
                    && Objects.equals(student.getStudentID(), candidate.getStudentID())
                    && "APPROVED".equalsIgnoreCase(candidate.getStatus())
                    && findApprovedApplication(candidate, applications) != null) {
                return candidate;
            }
        }
        return null;
    }

    private static Application findApprovedApplication(Placement placement,
            List<Application> applications) {
        if (placement == null) {
            return null;
        }
        for (Application application : applications) {
            Opportunity opportunity = application.getOpportunity();
            if (application.getStatus() == ApplicationStatus.APPROVED
                    && application.getStudent() != null
                    && Objects.equals(placement.getStudentID(), application.getStudentID())
                    && Objects.equals(placement.getApplicationID(), application.getApplicationID())
                    && opportunity != null
                    && Objects.equals(placement.getOpportunityID(), opportunity.getOpportunityID())) {
                return application;
            }
        }
        return null;
    }

    private List<Application> getCurrentApplications() {
        return student != null && applicationController != null
                ? applicationController.checkApplicationStatus(student)
                : Collections.emptyList();
    }

    private void showWeeklyReports() {
        List<Application> applications = getCurrentApplications();
        Placement approvedPlacement = findApprovedPlacement(student, placements, applications);
        if (weeklyReportController == null || approvedPlacement == null) {
            weeklyReportView = null;
            reportPlacement = null;
            replaceCard(reportsCard, createPage(weeklyReportController == null
                    ? "Weekly Report Controller Not Connected"
                    : "Weekly Reports Available After Placement Approval"));
        } else {
            Opportunity opportunity = findApprovedApplication(approvedPlacement, applications).getOpportunity();

            // Keep the existing form when the placement has not changed.
            if (weeklyReportView == null || reportPlacement != approvedPlacement) {
                weeklyReportView = new WeeklyReportView(student, approvedPlacement, weeklyReportController);
                reportPlacement = approvedPlacement;
                replaceCard(reportsCard, weeklyReportView);
            }
            weeklyReportView.displayPlacementDetails(opportunity);
            weeklyReportView.displayReports();
        }
        cardLayout.show(cardPanel, "REPORTS");
    }

    private void showLogbook() {
        Placement approvedPlacement = findApprovedPlacement(student, placements, getCurrentApplications());
        if (logbookController == null || approvedPlacement == null) {
            logbookView = null;
            logbookPlacement = null;
            replaceCard(logbookCard, createPage(logbookController == null
                    ? "Logbook Controller Not Connected"
                    : "Logbook Available After Placement Approval"));
        } else if (logbookView == null || logbookPlacement != approvedPlacement) {
            logbookView = new LogbookView(approvedPlacement, logbookController);
            logbookPlacement = approvedPlacement;
            replaceCard(logbookCard, logbookView);
        }
        cardLayout.show(cardPanel, "LOGBOOK");
    }

    private void replaceCard(JPanel card, JPanel content) {
        card.removeAll();
        card.add(content, BorderLayout.CENTER);
        card.revalidate();
        card.repaint();
    }


    // =====================================
    // Create Home Page
    // =====================================

    private JPanel createPage(String message) {

        JPanel panel = new JPanel(new BorderLayout());

        panel.setBorder(
                BorderFactory.createEmptyBorder(30, 30, 30, 30)
        );

        JLabel label = new JLabel(
                "<html><div style='text-align:center; width:400px'>" + message + "</div></html>",
                SwingConstants.CENTER
        );

        label.setFont(
                new Font("Arial", Font.BOLD, 20)
        );

        panel.add(label, BorderLayout.CENTER);

        return panel;
    }
}
