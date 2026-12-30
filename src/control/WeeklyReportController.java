package control;

import entity.Placement;
import entity.Student;
import entity.WeeklyReport;
import entity.ReportStatus;

import java.util.ArrayList;
import java.util.List;

public class WeeklyReportController {

    // Use array first (maybe use csv file later)
    private List<WeeklyReport> reports;

    public WeeklyReportController() {
        reports = new ArrayList<>();
    }

    public boolean submitReport(Placement placement, WeeklyReport report) {

        if (placement == null || report == null) { return false; }

        if (!validatePlacement(placement)) { return false; }

        if (report.getPlacement() == null || !placement.getPlacementID().equals(report.getPlacement().getPlacementID())) { return false; }
        
        for (WeeklyReport existingReport : reports) {
            
        if (existingReport.getPlacement() != null && existingReport.getPlacement().getPlacementID().equals(placement.getPlacementID()) && existingReport.getWeekNumber() == report.getWeekNumber()) {
            
            if (existingReport.getReviewStatus() == ReportStatus.REVISION_REQUIRED) {

                existingReport.resubmitReport(report.getActivitySummary());

                return true;
            }

            return false;
        }
    }

    reports.add(report);
    return true;
    }

    public boolean validatePlacement(Placement placement) {

        return placement != null && "APPROVED".equalsIgnoreCase(placement.getStatus());
    }

    public boolean checkDuplicateWeek(Placement placement, int weekNumber) {

        if (placement == null) { return false; }

        for (WeeklyReport report : reports) {

            if (report.getPlacement() != null && report.getPlacement().getPlacementID().equals(placement.getPlacementID()) && report.getWeekNumber() == weekNumber) {

                return true;
            }
        }

        return false;
    }

    public List<WeeklyReport> getStudentReports(Student student) {

        List<WeeklyReport> studentReports = new ArrayList<>();

        if (student == null) { return studentReports; }

        for (WeeklyReport report : reports) {

            Placement placement = report.getPlacement();

            if (placement != null && student.getStudentID().equals(placement.getStudentID())) {

                studentReports.add(report);
            }
        }

        return studentReports;
    }

    public void reviewReports(WeeklyReport report) {

        if (report != null) { report.updateStatus(ReportStatus.REVIEWED); }
    }

    public void updateReportStatus(WeeklyReport report, ReportStatus status) {

        if (report != null) { report.updateStatus(status); }
    }

    public void addFeedback(WeeklyReport report, String feedback) {

        if (report != null && feedback != null && !feedback.trim().isEmpty()) {

            report.addFeedback(feedback);
        }
    }
}
