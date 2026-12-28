package entity;

public class FinalEvaluation {
    private final String placementID;
    private final EvaluationSection evaluationRoot;
    private final String comments;

    public FinalEvaluation(String placementID, EvaluationSection evaluationRoot, String comments) {
        this.placementID = placementID;
        this.evaluationRoot = evaluationRoot;
        this.comments = comments;
    }

    public String getPlacementID() { return placementID; }
    public EvaluationSection getEvaluationRoot() { return evaluationRoot; }
    public double getAverageScore() { return evaluationRoot.getScore(); }
    public String getComments() { return comments; }
}
