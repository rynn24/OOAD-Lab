// Composite Pattern - Composite
package entity;

import java.util.ArrayList;
import java.util.List;

public class EvaluationSection implements EvaluationComponent {
    private final String name;
    private final List<EvaluationComponent> children = new ArrayList<>();

    public EvaluationSection(String name) {
        this.name = name;
    }

    public void add(EvaluationComponent component) {
        children.add(component);
    }

    public List<EvaluationComponent> getChildren() {
        return children;
    }

    @Override
    public String getName() { return name; }

    @Override
    public double getScore() {
        if (children.isEmpty()) return 0.0;
        double total = 0.0;
        for (EvaluationComponent c : children) {
            total += c.getScore();
        }
        return total / children.size();
    }
}
