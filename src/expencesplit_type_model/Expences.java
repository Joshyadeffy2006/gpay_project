package expencesplit_type_model;
import Enum.SplitType;
import java.util.HashMap;

public class Expences {
    private int expence_id;
    private SplitType split_type;
    private int group_id;
    private int paidBy;
    private Double amount;
    private HashMap<User, Double> userAccountMap;

}
