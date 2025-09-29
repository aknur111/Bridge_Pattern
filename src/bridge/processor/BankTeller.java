package bridge.processor;

public class BankTeller implements TransactionProcessor {
    @Override
    public void process(String type, double amount, String accountType) {
        System.out.printf("Transaction Process with bank worker \n %s $%.2f from %s (Fee: $%.2f)%n", type, amount, accountType, getFee());
    }

    @Override
    public double getFee() {
        return 5.10;
    }
}
