package boundary;

import control.EvaluationController;
import entity.CompanySupervisor;

import javax.swing.*;
import java.awt.*;

public class RoleSelectionView extends JFrame {
    // TODO (Teammates): Add your controller parameter to this constructor once ready
    public RoleSelectionView(EvaluationController evaluationController) {
        UIStyle.setupDashboard(this, "ITMS - Select Role");

        JLabel title = new JLabel("Industrial Training Management System", SwingConstants.CENTER);
        title.setFont(UIStyle.TITLE_FONT);
        title.setBorder(UIStyle.TITLE_BORDER);
        add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        buttonPanel.setBorder(UIStyle.PANEL_BORDER);
        
        // TODO (Teammates): Enable your button below and add an ActionListener to open your Dashboard
        JButton studentBtn = new JButton("Student (Pending Teammate)");
        JButton coordinatorBtn = new JButton("Coordinator (Pending Teammate)");
        JButton academicBtn = new JButton("Academic Supervisor (Pending Teammate)");
        JButton companyBtn = new JButton("Company Supervisor");

        studentBtn.setEnabled(false);
        coordinatorBtn.setEnabled(false);
        academicBtn.setEnabled(false);

        companyBtn.addActionListener(e -> {
            CompanySupervisor supervisor = new CompanySupervisor(
                    "CS01", "Lee Min Ting", "supervisor@company.com", "TechCorp Sdn Bhd");
            new CompanySupervisorDashboard(supervisor, evaluationController).setVisible(true);
            dispose();
        });

        buttonPanel.add(studentBtn);
        buttonPanel.add(coordinatorBtn);
        buttonPanel.add(academicBtn);
        buttonPanel.add(companyBtn);

        add(buttonPanel, BorderLayout.CENTER);
    }
}
