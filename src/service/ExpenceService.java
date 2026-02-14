package service;

import Enum.SplitType;
import java.util.Map;

public interface ExpenceService {
    Map<String, Double> addExpense(
            String paidBy,
            double amount,
            SplitType splitType,
            Map<String, Double> users
    );
}
