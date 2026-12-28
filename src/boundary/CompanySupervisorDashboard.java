package boundary;

import control.EvaluationController;
import entity.CompanySupervisor;
import entity.Placement;

import javax.swing.*;
import java.awt.*;

public class CompanySupervisorDashboard extends JFrame {
    

    public CompanySupervisorDashboard(CompanySupervisor supervisor, EvaluationController evaluationController) {
        
        UIStyle.setupDashboard(this, "Company Supervisor Dashboard");

        JLabel header = new JLabel(
                "Welcome, " + supervisor.getName() + " (" + supervisor.getCompanyName() + ")",
                SwingConstants.CENTER);
        header.setFont(UIStyle.SUBTITLE_FONT);
        header.setBorder(UIStyle.TITLE_BORDER);
        add(header, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        btnPanel.setBorder(UIStyle.PANEL_BORDER);

        JButton viewInternsBtn = new JButton("View Assigned Interns");
        JButton submitEvalBtn = new JButton("Submit Final Evaluation");
        JButton backBtn = new JButton("Back to Role Selection");

        viewInternsBtn.addActionListener(e -> {
            StringBuilder sb = new StringBuilder("Assigned Placements:\n");
            for (Placement p : evaluationController.getAllPlacements()) {
                sb.append("- ").append(p.getPlacementID())
                  .append(" | ").append(p.getStudentName())
                  .append(" [").append(p.getStatus()).append("]\n");
            }
            JOptionPane.showMessageDialog(this, sb.toString(), "Assigned Interns", JOptionPane.INFORMATION_MESSAGE);
        });

        submitEvalBtn.addActionListener(e ->
                new FinalEvaluationView(evaluationController).setVisible(true));

        backBtn.addActionListener(e -> {
            new RoleSelectionView(evaluationController).setVisible(true);
            dispose();
        });

        btnPanel.add(viewInternsBtn);
        btnPanel.add(submitEvalBtn);
        btnPanel.add(backBtn);

        add(btnPanel, BorderLayout.CENTER);
    }
}
