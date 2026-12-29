import boundary.RoleSelectionView;
import control.EvaluationController;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            EvaluationController evaluationController = new EvaluationController();

            // TODO (Teammates): Initialize your own controllers here and pass them into RoleSelectionView
            // e.g., ApplicationController applicationController = new ApplicationController();
            // e.g., OpportunityController opportunityController = new OpportunityController();
            // e.g., ReportController reportController = new ReportController();

            new RoleSelectionView(evaluationController).setVisible(true);
        });
    }
}