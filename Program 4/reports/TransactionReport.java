package reports;

import transaction.Account;

public class TransactionReport {
    public void generateReport(Account a) {
        System.out.println("\nTRANSACTION REPORT");
        System.out.println("Account Number: " + a.accountNumber);
        System.out.println("Balance: " + a.balance);
    }
}