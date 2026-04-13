
sealed interface RiskLevel permits RiskLevel.Low, RiskLevel.Medium, RiskLevel.High {
    record Low(String reason) implements RiskLevel {}
    record Medium(String reason, String flag) implements RiskLevel {}
    record High(String reason, String flag, boolean blockTransaction) implements RiskLevel {}
}


public class Main {
    public static void main(String[] args) {

        record Transaction(String id, double amount, String type) {}

        // Sealed class — only these 3 risk levels can exist, nothing else

        // Assess risk based on amount
        Transaction t1 = new Transaction("TXN001", 15000.00, "DEBIT");

        RiskLevel risk = t1.amount() > 10000
                ? new RiskLevel.High("Large amount", "AMOUNT_THRESHOLD", true)
                : new RiskLevel.Low("Normal transaction");

        // Pattern matching — Java 21 style
        String message = switch (risk) {
            case RiskLevel.Low l -> "Safe: " + l.reason();
            case RiskLevel.Medium m -> "Watch: " + m.flag();
            case RiskLevel.High h -> "BLOCK! " + h.flag() + " | Block=" + h.blockTransaction();
        };

        System.out.println(t1);
        System.out.println("Risk: " + message);
    }
}