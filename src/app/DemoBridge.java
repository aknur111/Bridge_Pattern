package app;

import bridge.processor.ATM;
import bridge.processor.BankTeller;
import bridge.processor.OnlineSystem;
import bridge.processor.TransactionProcessor;
import bridge.transaction.Deposit;
import bridge.transaction.Transaction;
import bridge.transaction.Transfer;
import bridge.transaction.Withdraw;
import domain.Account;
import util.InputValidator;

final class DemoBridge {
    static void run() {
        Account savingsAknur = new Account("Savings", "Aknur");
        Account checkingAknur = new Account("Checking", "Aknur");

        Account savingsAlua = new Account("Savings", "Alua");
        Account checkingAlua = new Account("Checking", "Alua");

        TransactionProcessor online = new OnlineSystem();
        TransactionProcessor atm = new ATM();
        TransactionProcessor teller = new BankTeller();

        System.out.println("Transactions for Aknur");
        Transaction depOnlineAknur = new Deposit(online, savingsAknur.getType() + " (" + savingsAknur.getOwner() + ")");
        Transaction wdAtmAknur = new Withdraw(atm, checkingAknur.getType() + " (" + checkingAknur.getOwner() + ")");

        double a1 = 500.0, a2 = 200.0;
        InputValidator.requireNonNegative(a1);
        InputValidator.requireNonNegative(a2);

        depOnlineAknur.execute(a1);
        wdAtmAknur.execute(a2);

        System.out.println("\nTransactions for Alua ");
        Transaction trTellerAlua = new Transfer(teller, savingsAlua.getType() + " (" + savingsAlua.getOwner() + ")");
        Transaction depOnlineAlua = new Deposit(online, checkingAlua.getType() + " (" + checkingAlua.getOwner() + ")");

        double a3 = 1000.0, a4 = 300.0;
        InputValidator.requireNonNegative(a3);
        InputValidator.requireNonNegative(a4);

        trTellerAlua.execute(a3);
        depOnlineAlua.execute(a4);
    }
}
