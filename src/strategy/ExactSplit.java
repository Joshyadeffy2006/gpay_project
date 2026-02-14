package strategy;

import java.util.Map;

public class ExactSplit implements SplitStrategy {

    @Override
    public Map<String, Double> calculateSplit(double amount, Map<String, Double> users) {
        double total = users.values().stream()
                .mapToDouble(Double::doubleValue)
                .sum();

        if (total != amount) {
            throw new RuntimeException("Exact split total mismatch!");
        }
        return users;
    }
}
