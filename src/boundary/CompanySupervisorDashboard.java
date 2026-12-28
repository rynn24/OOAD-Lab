package boundary;

import control.EvaluationController;
import entity.CompanySupervisor;
import entity.Placement;

import javax.swing.*;
import java.awt.*;

public class CompanySupervisorDashboard extends JFrame {
    

    public CompanySupervisorDashboard(CompanySupervisor supervisor, EvaluationController evaluationController) {
        

        setTitle("Company Supervisor Dashboard");
        setSize(450, 280);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel header = new JLabel(
                "Welcome, " + supervisor.getName() + " (" + supervisor.getCompanyName() + ")",
                SwingConstants.CENTER);
        header.setFont(new Font("SansSerif", Font.BOLD, 14));
        header.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(header, BorderLayout.NORTH);

        JPanel btnPanel = new JPanel(new GridLayout(3, 1, 10, 10));
        btnPanel.setBorder(BorderFactory.createEmptyBorder(15, 60, 20, 60));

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
