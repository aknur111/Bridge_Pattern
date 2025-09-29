package bridge.transaction;
import bridge.processor.TransactionProcessor;

public abstract class Transaction {
    protected final TransactionProcessor processor;
    protected final String accountType;

    protected Transaction(TransactionProcessor processor, String accountType) {
        this.processor = processor;
        this.accountType = accountType;
    }

    public abstract void execute(double amount);
}
