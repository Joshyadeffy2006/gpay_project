package strategy;

import java.util.Map;

public interface SplitStrategy {
    Map<String, Double> calculateSplit(double amount, Map<String, Double> users);
}
