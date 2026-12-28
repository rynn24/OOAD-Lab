package control;

import entity.EvaluationCriterion;
import entity.EvaluationSection;
import entity.FinalEvaluation;
import entity.Placement;

import java.util.ArrayList;
import java.util.List;

public class EvaluationController {
    private final List<Placement> placements = new ArrayList<>();
    private final List<FinalEvaluation> evaluations = new ArrayList<>();

    public EvaluationController() {
        // Sample placements so you can test immediately
        placements.add(new Placement("P001", "Aina Rahman", "APPROVED"));
        placements.add(new Placement("P002", "Daniel Lim", "APPROVED"));
        placements.add(new Placement("P003", "Siti Nurhaliza", "PENDING"));
    }

    public List<Placement> getAllPlacements() {
        return placements;
    }

    public Placement findPlacement(String placementID) {
        for (Placement p : placements) {
            if (p.getPlacementID().equalsIgnoreCase(placementID.trim())) {
                return p;
            }
        }
        return null;
    }

    public boolean hasExistingEvaluation(String placementID) {
        for (FinalEvaluation e : evaluations) {
            if (e.getPlacementID().equalsIgnoreCase(placementID.trim())) {
                return true;
            }
        }
        return false;
    }

    /**
     * Submits a final evaluation with validation & duplicate prevention.
     * Returns a status message directly matching Sequence Diagram (b).
     */
    public String submitFinalEvaluation(String placementID, int wp, int prof, int comm, String comments) {
        Placement placement = findPlacement(placementID);
        if (placement == null || !"APPROVED".equalsIgnoreCase(placement.getStatus())) {
            return "Rejected: Placement not found or not approved.";
        }

        if (hasExistingEvaluation(placementID)) {
            return "Already submitted: Final evaluation exists for " + placementID + ".";
        }

        if (wp < 1 || wp > 5 || prof < 1 || prof > 5 || comm < 1 || comm > 5) {
            return "Invalid score: All scores must be between 1 and 5.";
        }

        // Composite pattern: bundle criteria into an EvaluationSection
        EvaluationSection overall = new EvaluationSection("Final Evaluation");
        overall.add(new EvaluationCriterion("Work Performance", wp));
        overall.add(new EvaluationCriterion("Professionalism", prof));
        overall.add(new EvaluationCriterion("Communication", comm));

        evaluations.add(new FinalEvaluation(placementID.trim().toUpperCase(), overall, comments));
        return String.format("Submitted! Average Score: %.2f / 5.00", overall.getScore());
    }

    public FinalEvaluation getEvaluationByPlacement(String placementID) {
        for (FinalEvaluation e : evaluations) {
            if (e.getPlacementID().equalsIgnoreCase(placementID.trim())) {
                return e;
            }
        }
        return null;
    }
}
