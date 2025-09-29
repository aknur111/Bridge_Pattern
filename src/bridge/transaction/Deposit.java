package bridge.transaction;

import bridge.processor.TransactionProcessor;

public class Deposit extends Transaction {
    public Deposit(TransactionProcessor processor, String accountType) {
        super(processor, accountType);
    }

    @Override
    public void execute(double amount) {
        processor.process("Deposit", amount, accountType);
    }
}
