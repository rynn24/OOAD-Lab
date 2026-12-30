package entity;

import java.time.LocalDate;

public class WeeklyReport {

    // Attributes
    private String reportID;
    private int weekNumber;
    private String activitySummary;
    private LocalDate submissionDate;
    private String reviewStatus;
    private String feedback;

    // Association
    private Placement placement;

    public WeeklyReport(String reportID, int weekNumber, String activitySummary, LocalDate submissionDate, Placement placement) {

        this.reportID = reportID;
        this.weekNumber = weekNumber;
        this.activitySummary = activitySummary;
        this.submissionDate = submissionDate;
        this.placement = placement;
        this.reviewStatus = "PENDING";
        this.feedback = "";
    }

    public String getReportID() { return reportID; }
    public int getWeekNumber() { return weekNumber; }
    public String getActivitySummary() { return activitySummary; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    public String getReviewStatus() { return reviewStatus; }
    public String getFeedback() { return feedback; }
    public Placement getPlacement() { return placement; }

    public String getReportDetails() {
        return "Report ID: " + reportID
                + "\nWeek Number: " + weekNumber
                + "\nActivity Summary: " + activitySummary
                + "\nSubmission Date: " + submissionDate
                + "\nReview Status: " + reviewStatus
                + "\nFeedback: " + feedback;
    }

    public void updateStatus(String status) {

        if ("PENDING".equals(status) ||
            "REVIEWED".equals(status) ||
            "REVISION_REQUIRED".equals(status)) {

            this.reviewStatus = status;
        }
    }

    public void addFeedback(String feedback) {
        if (feedback != null && !feedback.trim().isEmpty()) {
            this.feedback = feedback;
        }
    }

    public void resubmitReport(String activitySummary) {
        
        if (activitySummary != null && !activitySummary.trim().isEmpty()) {
            
            this.activitySummary = activitySummary;
            this.submissionDate = LocalDate.now();
            this.reviewStatus = "PENDING";
            this.feedback = "";
        }
    }
}
