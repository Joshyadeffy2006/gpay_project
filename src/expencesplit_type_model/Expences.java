package expencesplit_type_model;

import Enum.SplitType;
import java.util.Map;

public class Expences {
    private String paidBy;
    private double amount;
    private SplitType splitType;
    private Map<String, Double> splitDetails;

    public Expences(String paidBy, double amount,
                    SplitType splitType, Map<String, Double> splitDetails) {
        this.paidBy = paidBy;
        this.amount = amount;
        this.splitType = splitType;
        this.splitDetails = splitDetails;
    }

    public double getAmount() {
        return amount;
    }

    public Map<String, Double> getSplitDetails() {
        return splitDetails;
    }
}
