package entity;

import java.time.LocalDate;

public class Application {

    // Attributes
    private String applicationID;
    private LocalDate applicationDate;
    private ApplicationStatus status;

    // Associations
    private Student student;
    private Opportunity opportunity;

    public Application(String applicationID, LocalDate applicationDate, Student student, Opportunity opportunity) {

        this.applicationID = applicationID;
        this.applicationDate = applicationDate;
        this.student = student;
        this.opportunity = opportunity;
        this.status = ApplicationStatus.PENDING;

        if (opportunity != null) {
            opportunity.addApplication(this);
        }
    }

    public String getApplicationID() { return applicationID; }
    public LocalDate getApplicationDate() { return applicationDate; }
    public Student getStudent() { return student; }
    public Opportunity getOpportunity() { return opportunity; }
    public ApplicationStatus getStatus() { return status; }

    public void setStatus(ApplicationStatus status) {

        if (status != null) {
            this.status = status;
        }
    }

    public Student getStudentID() { return student.getStudentID(); }
}

