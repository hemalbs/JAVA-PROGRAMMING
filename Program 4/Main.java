import transaction.Account;
import reports.TransactionReport;

class Main {
    public static void main(String[] args) {
        Account a = new Account(12345, 10000);
        a.deposit(5000);
        a.withdraw(3000);

        TransactionReport r = new TransactionReport();
        r.generateReport(a);

        System.out.println("\nHEMAL");
        System.out.println("1WN25CS091");
    }
}