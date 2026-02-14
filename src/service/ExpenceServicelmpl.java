package service;

import Enum.SplitType;
import strategy.EqualSplit;
import strategy.ExactSplit;
import strategy.SplitStrategy;

import java.util.Map;

public class ExpenceServicelmpl implements ExpenceService {

    @Override
    public Map<String, Double> addExpense(String paidBy, double amount,
                                          SplitType splitType,
                                          Map<String, Double> users) {

        SplitStrategy strategy;

        if (splitType == SplitType.EQUAL) {
            strategy = new EqualSplit();
        } else {
            strategy = new ExactSplit();
        }

        System.out.println("Paid By : " + paidBy);
        return strategy.calculateSplit(amount, users);
    }
}
