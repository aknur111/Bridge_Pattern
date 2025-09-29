package bridge.transaction;

import bridge.processor.TransactionProcessor;

public class Withdraw extends Transaction {
    public Withdraw(TransactionProcessor processor, String accountType) {
        super(processor, accountType);
    }

    @Override
    public void execute(double amount) {
        processor.process("Withdraw", amount, accountType);
    }
}
