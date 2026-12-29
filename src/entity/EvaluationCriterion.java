// Composite Pattern - Leaf
package entity;

public class EvaluationCriterion implements EvaluationComponent {
    private final String name;
    private final int score;

    public EvaluationCriterion(String name, int score) {
        this.name = name;
        this.score = score;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getScore() { return score; }
}
