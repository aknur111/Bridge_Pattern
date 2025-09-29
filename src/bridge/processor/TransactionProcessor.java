package bridge.processor;

public interface TransactionProcessor {
    void process(String type, double amount, String accountType);
    default double getFee() {
        return 0.0;
    }
}
