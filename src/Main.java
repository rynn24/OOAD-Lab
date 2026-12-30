import boundary.RoleSelectionView;
import control.EvaluationController;
import control.ApplicationController;
import control.OpportunityController;
import control.WeeklyReportController;
import control.LogbookController;

import entity.Student;
import entity.Company;
import entity.Opportunity;
import entity.Application;
import entity.Placement;

import java.util.ArrayList;
import java.util.List;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EvaluationController evaluationController = new EvaluationController();

            List<Company> companies = new ArrayList<>();
            List<Opportunity> opportunities = new ArrayList<>();
            List<Application> applications = new ArrayList<>();
            List<Placement> placements = new ArrayList<>();

            // TODO (Teammates): Initialize your own controllers here and pass them into RoleSelectionView
            // e.g., ApplicationController applicationController = new ApplicationController();
            ApplicationController applicationController = new ApplicationController(opportunities, applications);

            // e.g., OpportunityController opportunityController = new OpportunityController();
            OpportunityController opportunityController = new OpportunityController(companies, opportunities, placements);

            // e.g., ReportController reportController = new ReportController();
            WeeklyReportController weeklyReportController = new WeeklyReportController();

            LogbookController logbookController = new LogbookController();

            new RoleSelectionView(evaluationController).setVisible(true);
        });
    }
}