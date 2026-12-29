package control;

import entity.AcademicSupervisor;
import entity.Application;
import entity.ApplicationStatus;
import entity.FinalEvaluation;
import entity.Opportunity;
import entity.Placement;
import entity.ReportStatus;
import entity.WeeklyReport;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class CoordinatorController {
    private final OpportunityController opportunityController;
    private final List<Application> applications;
    private final List<Placement> placements;
    private final List<WeeklyReport> weeklyReports;
    private final List<FinalEvaluation> evaluations;

    public CoordinatorController(
            OpportunityController opportunityController,
            List<Application> applications,
            List<Placement> placements,
            List<WeeklyReport> weeklyReports,
            List<FinalEvaluation> evaluations) {
        this.opportunityController = opportunityController;
        this.applications = applications;
        this.placements = placements;
        this.weeklyReports = weeklyReports;
        this.evaluations = evaluations;
    }

    public String approveApplication(Application targetApp) {
        if (targetApp == null) {
            return "No application selected.";
        }
        if (targetApp.getStatus() != ApplicationStatus.PENDING) {
            return "Only Pending applications can be approved.";
        }
        if (hasApprovedPlacement(targetApp.getStudentId())) {
            return "Student already has an approved placement.";
        }

        Opportunity opp = targetApp.getOpportunity();
        if (!opportunityController.hasCapacity(opp)) {
            return "Approval rejected: opportunity has reached capacity.";
        }

        targetApp.setStatus(ApplicationStatus.APPROVED);

        Placement placement = new Placement(
                "PL-" + UUID.randomUUID().toString().substring(0, 6),
                targetApp.getApplicationId(),
                targetApp.getStudentId(),
                opp.getOpportunityId(),
                LocalDate.now());
        placements.add(placement);

        // Automatically cancel all other applications for this student
        for (Application app : applications) {
            if (app != targetApp
                    && app.getStudentId().equals(targetApp.getStudentId())
                    && app.getStatus() != ApplicationStatus.APPROVED) {
                app.setStatus(ApplicationStatus.CANCELLED);
            }
        }
        return "Approved and created placement " + placement.getPlacementId() + ".";
    }

    public String rejectApplication(Application targetApp) {
        if (targetApp == null) {
            return "No application selected.";
        }
        if (targetApp.getStatus() != ApplicationStatus.PENDING) {
            return "Only Pending applications can be rejected.";
        }
        targetApp.setStatus(ApplicationStatus.REJECTED);
        return "Application rejected.";
    }

    public String assignAcademicSupervisor(Placement placement, AcademicSupervisor supervisor) {
        if (placement == null || supervisor == null) {
            return "Select both a placement and an academic supervisor.";
        }
        placement.setAcademicSupervisor(supervisor);
        return "Assigned " + supervisor.getName() + " to " + placement.getPlacementId() + ".";
    }

    public boolean hasApprovedPlacement(String studentId) {
        for (Placement p : placements) {
            if (p.getStudentId().equals(studentId)) {
                return true;
            }
        }
        return false;
    }

    public SummaryCounts getSummaryCounts() {
        int reviewedReports = 0;
        for (WeeklyReport report : weeklyReports) {
            if (report.getReviewStatus() == ReportStatus.REVIEWED) {
                reviewedReports++;
            }
        }
        return new SummaryCounts(
                applications.size(),
                placements.size(),
                reviewedReports,
                evaluations.size());
    }

    public List<Application> getApplications() {
        return new ArrayList<>(applications);
    }

    public List<Placement> getPlacements() {
        return new ArrayList<>(placements);
    }

    public record SummaryCounts(
            int applicationsCount,
            int approvedPlacementsCount,
            int reviewedReportsCount,
            int evaluationsCount) {}
}