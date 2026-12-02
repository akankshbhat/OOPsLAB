package report;

import transactions.Account;

public class transactionreport {
    //public void generateReport(Account a) {
   //      System.out.println("Transaction Report");
//         System.out.println("Account Number: "+ a.getAccountNumber());
//         System.out.println("Balance: "  + a.getBalance());




public class child extends Account
 {
public child(int accountNumber, double balance) {
super(accountNumber, balance);
}

    public void generateReport() {
        System.out.println("Transaction Report");
        System.out.println("Account Number: " + getAccountNumber());
        System.out.println("Balance: " + getBalance());
    }

    }
}

