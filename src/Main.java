import Enum.SplitType;
import service.ExpenceService;
import service.ExpenceServicelmpl;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ExpenceService service = new ExpenceServicelmpl();

        System.out.println("===== GPay Expense Split App =====");


        System.out.print("Paid by (name): ");
        String paidBy = sc.nextLine();


        System.out.print("Total amount: ");
        double amount = sc.nextDouble();


        System.out.print("Number of users: ");
        int n = sc.nextInt();
        sc.nextLine();


        System.out.print("Split type (EQUAL / EXACT): ");
        SplitType splitType = SplitType.valueOf(sc.nextLine().toUpperCase());

        Map<String, Double> users = new HashMap<>();

        for (int i = 1; i <= n; i++) {
            System.out.print("User " + i + " name: ");
            String name = sc.nextLine();

            if (splitType == SplitType.EXACT) {
                System.out.print("Amount for " + name + ": ");
                double share = sc.nextDouble();
                sc.nextLine();
                users.put(name, share);
            } else {
                users.put(name, 0.0);
            }
        }

        System.out.println("\n===== SPLIT RESULT =====");
        Map<String, Double> result =
                service.addExpense(paidBy, amount, splitType, users);

        for (Map.Entry<String, Double> entry : result.entrySet()) {
            System.out.println(entry.getKey() + " owes ₹" + entry.getValue());
        }

        sc.close();
    }
}
