package boundary;

import control.CoordinatorController;
import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JPanel;
import javax.swing.JTextArea;

public class SummaryView extends JPanel {
    private final CoordinatorController coordinatorController;
    private final JTextArea summaryArea = new JTextArea(8, 36);

    public SummaryView(CoordinatorController coordinatorController) {
        this.coordinatorController = coordinatorController;
        setLayout(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));

        summaryArea.setEditable(false);
        summaryArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 13));
        add(summaryArea, BorderLayout.CENTER);

        JButton refreshButton = new JButton("Refresh Summary");
        refreshButton.addActionListener(e -> refreshSummary());
        add(refreshButton, BorderLayout.SOUTH);

        refreshSummary();
    }

    public void refreshSummary() {
        CoordinatorController.SummaryCounts counts = coordinatorController.getSummaryCounts();
        summaryArea.setText(
                "ITMS Coordinator Summary\n"
                        + "------------------------\n"
                        + "Applications:             " + counts.applicationsCount() + "\n"
                        + "Approved Placements:      " + counts.approvedPlacementsCount() + "\n"
                        + "Reviewed Weekly Reports:  " + counts.reviewedReportsCount() + "\n"
                        + "Final Evaluations:        " + counts.evaluationsCount());
    }
}