package bridge.processor;

public class OnlineSystem implements TransactionProcessor {
    @Override
    public void process(String type, double amount, String accountType) {
        System.out.printf("Online Transaction Process \n %s $%.2f from %s (Fee: $%.2f)%n", type, amount, accountType, getFee());
    }

    @Override
    public double getFee() {
        return 0.50;
    }
}
