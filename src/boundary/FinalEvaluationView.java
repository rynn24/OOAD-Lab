package boundary;

import control.EvaluationController;
import entity.FinalEvaluation;

import javax.swing.*;
import java.awt.*;

public class FinalEvaluationView extends JFrame { 

    public FinalEvaluationView(EvaluationController evaluationController) { 

        setTitle("Final Evaluation Form");
        setSize(420, 340);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel formPanel = new JPanel(new GridLayout(5, 2, 8, 8));
        formPanel.setBorder(BorderFactory.createEmptyBorder(15, 20, 10, 20));

        JTextField placementField = new JTextField("P001");
        JTextField wpField = new JTextField("4");
        JTextField profField = new JTextField("5");
        JTextField commField = new JTextField("4");
        JTextField commentsField = new JTextField();

        formPanel.add(new JLabel("Placement ID (e.g., P001):"));
        formPanel.add(placementField);
        formPanel.add(new JLabel("Work Performance (1-5):"));
        formPanel.add(wpField);
        formPanel.add(new JLabel("Professionalism (1-5):"));
        formPanel.add(profField);
        formPanel.add(new JLabel("Communication (1-5):"));
        formPanel.add(commField);
        formPanel.add(new JLabel("Comments:"));
        formPanel.add(commentsField);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 10, 10));
        JButton submitBtn = new JButton("Submit Evaluation");
        JButton viewBtn = new JButton("View Submitted");

        submitBtn.addActionListener(e -> {
            try {
                String id = placementField.getText();
                int wp = Integer.parseInt(wpField.getText().trim());
                int prof = Integer.parseInt(profField.getText().trim());
                int comm = Integer.parseInt(commField.getText().trim());
                String comments = commentsField.getText().trim();

                String result = evaluationController.submitFinalEvaluation(id, wp, prof, comm, comments);
                JOptionPane.showMessageDialog(this, result, "Evaluation Result", JOptionPane.INFORMATION_MESSAGE);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid integers (1-5) for scores.", "Input Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        viewBtn.addActionListener(e -> {
            String id = placementField.getText();
            FinalEvaluation eval = evaluationController.getEvaluationByPlacement(id);
            if (eval == null) {
                JOptionPane.showMessageDialog(this, "No evaluation found for " + id + ".", "Not Found", JOptionPane.WARNING_MESSAGE);
            } else {
                String msg = String.format("Placement: %s\nAverage Score: %.2f / 5.00\nComments: %s",
                        eval.getPlacementID(), eval.getAverageScore(), eval.getComments());
                JOptionPane.showMessageDialog(this, msg, "Submitted Evaluation", JOptionPane.INFORMATION_MESSAGE);
            }
        });

        btnPanel.add(submitBtn);
        btnPanel.add(viewBtn);

        add(formPanel, BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);
    }
}
