package strategy;

import java.util.HashMap;
import java.util.Map;

public class EqualSplit implements SplitStrategy {

    @Override
    public Map<String, Double> calculateSplit(double amount, Map<String, Double> users) {
        int count = users.size();
        double splitAmount = amount / count;

        Map<String, Double> result = new HashMap<>();
        for (String user : users.keySet()) {
            result.put(user, splitAmount);
        }
        return result;
    }
}
