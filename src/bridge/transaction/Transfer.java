package bridge.transaction;

import bridge.processor.TransactionProcessor;

public class Transfer extends Transaction {
    public Transfer(TransactionProcessor processor, String accountType) {
        super(processor, accountType);
    }

    @Override
    public void execute(double amount) {
        processor.process("Transfer", amount, accountType);
    }
}
