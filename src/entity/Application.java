package entity;

import java.time.LocalDate;

public class Application {

    // Attributes
    private String applicationID;
    private LocalDate applicationDate;
    private String status;

    // Associations
    private Student student;
    private Opportunity opportunity;

    public Application(String applicationID, LocalDate applicationDate, Student student, Opportunity opportunity) {

        this.applicationID = applicationID;
        this.applicationDate = applicationDate;
        this.student = student;
        this.opportunity = opportunity;
        this.status = "PENDING";

        if (opportunity != null) {
            opportunity.addApplication(this);
        }
    }

    public String getApplicationID() { return applicationID; }
    public LocalDate getApplicationDate() { return applicationDate; }
    public Student getStudent() { return student; }
    public Opportunity getOpportunity() { return opportunity; }
    public String getApplicationStatus() { return status; }

    public void updateStatus(String status) {

        if ("PENDING".equals(status) ||
            "APPROVED".equals(status) ||
            "REJECTED".equals(status) ||
            "CANCELLED".equals(status)) {

            this.status = status;
        }
    }
}
