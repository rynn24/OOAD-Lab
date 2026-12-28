package boundary;

import control.EvaluationController;
import entity.CompanySupervisor;

import javax.swing.*;
import java.awt.*;

public class RoleSelectionView extends JFrame {
    // TODO (Teammates): Add your controller parameter to this constructor once ready
    public RoleSelectionView(EvaluationController evaluationController) {
        setTitle("ITMS - Select Role");
        setSize(400, 260);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JLabel title = new JLabel("Industrial Training Management System", SwingConstants.CENTER);
        title.setFont(new Font("SansSerif", Font.BOLD, 16));
        title.setBorder(BorderFactory.createEmptyBorder(15, 10, 5, 10));
        add(title, BorderLayout.NORTH);

        JPanel buttonPanel = new JPanel(new GridLayout(4, 1, 8, 8));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));
        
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
